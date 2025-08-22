package io.netty.handler.codec.compression;

final class Bzip2BlockDecompressor {
    private final int blockCRC;
    private final boolean blockRandomised;
    private final byte[] bwtBlock;
    private int bwtBlockLength;
    private final int[] bwtByteCounts = new int[256];
    private int bwtBytesDecoded;
    private int bwtCurrentMergedPointer;
    private int[] bwtMergedPointers;
    private final int bwtStartPointer;
    private final Crc32 crc = new Crc32();
    int huffmanEndOfBlockSymbol;
    int huffmanInUse16;
    final byte[] huffmanSymbolMap = new byte[256];
    private int mtfValue;
    private int randomCount = (Bzip2Rand.rNums(0) - 1);
    private int randomIndex;
    private final Bzip2BitReader reader;
    private int repeatCount;
    private int repeatIncrement = 1;
    private int rleAccumulator;
    private int rleLastDecodedByte = -1;
    private int rleRepeat;
    private final Bzip2MoveToFrontTable symbolMTF = new Bzip2MoveToFrontTable();

    Bzip2BlockDecompressor(int i10, int i11, boolean z10, int i12, Bzip2BitReader bzip2BitReader) {
        this.bwtBlock = new byte[i10];
        this.blockCRC = i11;
        this.blockRandomised = z10;
        this.bwtStartPointer = i12;
        this.reader = bzip2BitReader;
    }

    private int decodeNextBWTByte() {
        int i10 = this.bwtCurrentMergedPointer;
        int i11 = i10 & 255;
        this.bwtCurrentMergedPointer = this.bwtMergedPointers[i10 >>> 8];
        if (this.blockRandomised) {
            int i12 = this.randomCount - 1;
            this.randomCount = i12;
            if (i12 == 0) {
                i11 ^= 1;
                int i13 = (this.randomIndex + 1) % 512;
                this.randomIndex = i13;
                this.randomCount = Bzip2Rand.rNums(i13);
            }
        }
        this.bwtBytesDecoded++;
        return i11;
    }

    private void initialiseInverseBWT() {
        int i10 = this.bwtStartPointer;
        byte[] bArr = this.bwtBlock;
        int i11 = this.bwtBlockLength;
        int[] iArr = new int[i11];
        int[] iArr2 = new int[256];
        if (i10 < 0 || i10 >= i11) {
            throw new DecompressionException("start pointer invalid");
        }
        System.arraycopy(this.bwtByteCounts, 0, iArr2, 1, 255);
        for (int i12 = 2; i12 <= 255; i12++) {
            iArr2[i12] = iArr2[i12] + iArr2[i12 - 1];
        }
        for (int i13 = 0; i13 < this.bwtBlockLength; i13++) {
            byte b10 = bArr[i13] & 255;
            int i14 = iArr2[b10];
            iArr2[b10] = i14 + 1;
            iArr[i14] = (i13 << 8) + b10;
        }
        this.bwtMergedPointers = iArr;
        this.bwtCurrentMergedPointer = iArr[i10];
    }

    public int blockLength() {
        return this.bwtBlockLength;
    }

    /* access modifiers changed from: package-private */
    public int checkCRC() {
        int crc2 = this.crc.getCRC();
        if (this.blockCRC == crc2) {
            return crc2;
        }
        throw new DecompressionException("block CRC error");
    }

    /* access modifiers changed from: package-private */
    public boolean decodeHuffmanData(Bzip2HuffmanStageDecoder bzip2HuffmanStageDecoder) {
        Bzip2BitReader bzip2BitReader = this.reader;
        byte[] bArr = this.bwtBlock;
        byte[] bArr2 = this.huffmanSymbolMap;
        int length = bArr.length;
        int i10 = this.huffmanEndOfBlockSymbol;
        int[] iArr = this.bwtByteCounts;
        Bzip2MoveToFrontTable bzip2MoveToFrontTable = this.symbolMTF;
        int i11 = this.bwtBlockLength;
        int i12 = this.repeatCount;
        int i13 = this.repeatIncrement;
        int i14 = this.mtfValue;
        while (bzip2BitReader.hasReadableBits(23)) {
            int nextSymbol = bzip2HuffmanStageDecoder.nextSymbol();
            if (nextSymbol == 0) {
                i12 += i13;
                i13 <<= 1;
            } else if (nextSymbol == 1) {
                i13 <<= 1;
                i12 += i13;
            } else {
                if (i12 > 0) {
                    if (i11 + i12 <= length) {
                        byte b10 = bArr2[i14];
                        byte b11 = b10 & 255;
                        iArr[b11] = iArr[b11] + i12;
                        while (true) {
                            i12--;
                            if (i12 < 0) {
                                break;
                            }
                            bArr[i11] = b10;
                            i11++;
                        }
                        i12 = 0;
                        i13 = 1;
                    } else {
                        throw new DecompressionException("block exceeds declared block size");
                    }
                }
                if (nextSymbol == i10) {
                    if (i11 <= 900000) {
                        this.bwtBlockLength = i11;
                        initialiseInverseBWT();
                        return true;
                    }
                    throw new DecompressionException("block length exceeds max block length: " + i11 + " > " + 900000);
                } else if (i11 < length) {
                    i14 = bzip2MoveToFrontTable.indexToFront(nextSymbol - 1) & 255;
                    byte b12 = bArr2[i14];
                    byte b13 = b12 & 255;
                    iArr[b13] = iArr[b13] + 1;
                    bArr[i11] = b12;
                    i11++;
                } else {
                    throw new DecompressionException("block exceeds declared block size");
                }
            }
        }
        this.bwtBlockLength = i11;
        this.repeatCount = i12;
        this.repeatIncrement = i13;
        this.mtfValue = i14;
        return false;
    }

    public int read() {
        while (true) {
            int i10 = this.rleRepeat;
            if (i10 >= 1) {
                this.rleRepeat = i10 - 1;
                return this.rleLastDecodedByte;
            } else if (this.bwtBytesDecoded == this.bwtBlockLength) {
                return -1;
            } else {
                int decodeNextBWTByte = decodeNextBWTByte();
                if (decodeNextBWTByte != this.rleLastDecodedByte) {
                    this.rleLastDecodedByte = decodeNextBWTByte;
                    this.rleRepeat = 1;
                    this.rleAccumulator = 1;
                } else {
                    int i11 = this.rleAccumulator + 1;
                    this.rleAccumulator = i11;
                    if (i11 == 4) {
                        int decodeNextBWTByte2 = decodeNextBWTByte() + 1;
                        this.rleRepeat = decodeNextBWTByte2;
                        this.rleAccumulator = 0;
                        this.crc.updateCRC(decodeNextBWTByte, decodeNextBWTByte2);
                    } else {
                        this.rleRepeat = 1;
                    }
                }
                this.crc.updateCRC(decodeNextBWTByte);
            }
        }
    }
}
