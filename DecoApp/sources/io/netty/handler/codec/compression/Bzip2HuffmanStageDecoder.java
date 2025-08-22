package io.netty.handler.codec.compression;

import java.lang.reflect.Array;

final class Bzip2HuffmanStageDecoder {
    final int alphabetSize;
    private final int[][] codeBases;
    private final int[][] codeLimits;
    private final int[][] codeSymbols;
    int currentAlpha;
    int currentGroup;
    int currentLength = -1;
    int currentSelector;
    private int currentTable;
    private int groupIndex = -1;
    private int groupPosition = -1;
    private final int[] minimumLengths;
    boolean modifyLength;
    private final Bzip2BitReader reader;
    byte[] selectors;
    final byte[][] tableCodeLengths;
    final Bzip2MoveToFrontTable tableMTF = new Bzip2MoveToFrontTable();
    final int totalTables;

    Bzip2HuffmanStageDecoder(Bzip2BitReader bzip2BitReader, int i10, int i11) {
        this.reader = bzip2BitReader;
        this.totalTables = i10;
        this.alphabetSize = i11;
        this.minimumLengths = new int[i10];
        int[] iArr = new int[2];
        iArr[1] = 25;
        iArr[0] = i10;
        Class cls = Integer.TYPE;
        this.codeBases = (int[][]) Array.newInstance(cls, iArr);
        int[] iArr2 = new int[2];
        iArr2[1] = 24;
        iArr2[0] = i10;
        this.codeLimits = (int[][]) Array.newInstance(cls, iArr2);
        int[] iArr3 = new int[2];
        iArr3[1] = 258;
        iArr3[0] = i10;
        this.codeSymbols = (int[][]) Array.newInstance(cls, iArr3);
        int[] iArr4 = new int[2];
        iArr4[1] = 258;
        iArr4[0] = i10;
        this.tableCodeLengths = (byte[][]) Array.newInstance(Byte.TYPE, iArr4);
    }

    /* access modifiers changed from: package-private */
    public void createHuffmanDecodingTables() {
        int i10 = this.alphabetSize;
        int i11 = 0;
        while (true) {
            byte[][] bArr = this.tableCodeLengths;
            if (i11 < bArr.length) {
                int[] iArr = this.codeBases[i11];
                int[] iArr2 = this.codeLimits[i11];
                int[] iArr3 = this.codeSymbols[i11];
                byte[] bArr2 = bArr[i11];
                int i12 = 23;
                int i13 = 0;
                for (int i14 = 0; i14 < i10; i14++) {
                    byte b10 = bArr2[i14];
                    i13 = Math.max(b10, i13);
                    i12 = Math.min(b10, i12);
                }
                this.minimumLengths[i11] = i12;
                for (int i15 = 0; i15 < i10; i15++) {
                    int i16 = bArr2[i15] + 1;
                    iArr[i16] = iArr[i16] + 1;
                }
                int i17 = iArr[0];
                for (int i18 = 1; i18 < 25; i18++) {
                    i17 += iArr[i18];
                    iArr[i18] = i17;
                }
                int i19 = 0;
                int i20 = i12;
                while (i20 <= i13) {
                    int i21 = i20 + 1;
                    int i22 = iArr[i21];
                    int i23 = iArr[i20];
                    int i24 = (i22 - i23) + i19;
                    iArr[i20] = i19 - i23;
                    iArr2[i20] = i24 - 1;
                    i19 = i24 << 1;
                    i20 = i21;
                }
                int i25 = 0;
                while (i12 <= i13) {
                    for (int i26 = 0; i26 < i10; i26++) {
                        if (bArr2[i26] == i12) {
                            iArr3[i25] = i26;
                            i25++;
                        }
                    }
                    i12++;
                }
                i11++;
            } else {
                this.currentTable = this.selectors[0];
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public int nextSymbol() {
        int i10 = this.groupPosition + 1;
        this.groupPosition = i10;
        if (i10 % 50 == 0) {
            int i11 = this.groupIndex + 1;
            this.groupIndex = i11;
            byte[] bArr = this.selectors;
            if (i11 != bArr.length) {
                this.currentTable = bArr[i11] & 255;
            } else {
                throw new DecompressionException("error decoding block");
            }
        }
        Bzip2BitReader bzip2BitReader = this.reader;
        int i12 = this.currentTable;
        int[] iArr = this.codeLimits[i12];
        int[] iArr2 = this.codeBases[i12];
        int[] iArr3 = this.codeSymbols[i12];
        int i13 = this.minimumLengths[i12];
        int readBits = bzip2BitReader.readBits(i13);
        while (i13 <= 23) {
            if (readBits <= iArr[i13]) {
                return iArr3[readBits - iArr2[i13]];
            }
            readBits = (readBits << 1) | bzip2BitReader.readBits(1);
            i13++;
        }
        throw new DecompressionException("a valid code was not recognised");
    }
}
