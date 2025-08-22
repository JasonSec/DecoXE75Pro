package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.SystemPropertyUtil;
import java.util.Arrays;

public final class Snappy {
    private static final int COPY_1_BYTE_OFFSET = 1;
    private static final int COPY_2_BYTE_OFFSET = 2;
    private static final int COPY_4_BYTE_OFFSET = 3;
    private static final boolean DEFAULT_REUSE_HASHTABLE = SystemPropertyUtil.getBoolean("io.netty.handler.codec.compression.snappy.reuseHashTable", false);
    private static final FastThreadLocal<short[]> HASH_TABLE = new FastThreadLocal<>();
    private static final int LITERAL = 0;
    private static final int MAX_HT_SIZE = 16384;
    private static final int MIN_COMPRESSIBLE_BYTES = 15;
    private static final int NOT_ENOUGH_INPUT = -1;
    private static final int PREAMBLE_NOT_FULL = -1;
    private final boolean reuseHashtable;
    private State state;
    private byte tag;
    private int written;

    /* renamed from: io.netty.handler.codec.compression.Snappy$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$Snappy$State;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                io.netty.handler.codec.compression.Snappy$State[] r0 = io.netty.handler.codec.compression.Snappy.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$compression$Snappy$State = r0
                io.netty.handler.codec.compression.Snappy$State r1 = io.netty.handler.codec.compression.Snappy.State.READING_PREAMBLE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$handler$codec$compression$Snappy$State     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.codec.compression.Snappy$State r1 = io.netty.handler.codec.compression.Snappy.State.READING_TAG     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$io$netty$handler$codec$compression$Snappy$State     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.netty.handler.codec.compression.Snappy$State r1 = io.netty.handler.codec.compression.Snappy.State.READING_LITERAL     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$io$netty$handler$codec$compression$Snappy$State     // Catch:{ NoSuchFieldError -> 0x0033 }
                io.netty.handler.codec.compression.Snappy$State r1 = io.netty.handler.codec.compression.Snappy.State.READING_COPY     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.Snappy.AnonymousClass1.<clinit>():void");
        }
    }

    private enum State {
        READING_PREAMBLE,
        READING_TAG,
        READING_LITERAL,
        READING_COPY
    }

    public Snappy() {
        this(DEFAULT_REUSE_HASHTABLE);
    }

    Snappy(boolean z10) {
        this.state = State.READING_PREAMBLE;
        this.reuseHashtable = z10;
    }

    private static int bitsToEncode(int i10) {
        int highestOneBit = Integer.highestOneBit(i10);
        int i11 = 0;
        while (true) {
            highestOneBit >>= 1;
            if (highestOneBit == 0) {
                return i11;
            }
            i11++;
        }
    }

    static int calculateChecksum(ByteBuf byteBuf) {
        return calculateChecksum(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    static int calculateChecksum(ByteBuf byteBuf, int i10, int i11) {
        Crc32c crc32c = new Crc32c();
        try {
            crc32c.update(byteBuf, i10, i11);
            return maskChecksum(crc32c.getValue());
        } finally {
            crc32c.reset();
        }
    }

    private static int decodeCopyWith1ByteOffset(byte b10, ByteBuf byteBuf, ByteBuf byteBuf2, int i10) {
        if (!byteBuf.isReadable()) {
            return -1;
        }
        int writerIndex = byteBuf2.writerIndex();
        int i11 = ((b10 & BinaryMemcacheOpcodes.TOUCH) >> 2) + 4;
        short readUnsignedByte = (((b10 & 224) << 8) >> 5) | byteBuf.readUnsignedByte();
        validateOffset(readUnsignedByte, i10);
        byteBuf2.markReaderIndex();
        if (readUnsignedByte < i11) {
            for (int i12 = i11 / readUnsignedByte; i12 > 0; i12--) {
                byteBuf2.readerIndex(writerIndex - readUnsignedByte);
                byteBuf2.readBytes(byteBuf2, (int) readUnsignedByte);
            }
            int i13 = i11 % readUnsignedByte;
            if (i13 != 0) {
                byteBuf2.readerIndex(writerIndex - readUnsignedByte);
                byteBuf2.readBytes(byteBuf2, i13);
            }
        } else {
            byteBuf2.readerIndex(writerIndex - readUnsignedByte);
            byteBuf2.readBytes(byteBuf2, i11);
        }
        byteBuf2.resetReaderIndex();
        return i11;
    }

    private static int decodeCopyWith2ByteOffset(byte b10, ByteBuf byteBuf, ByteBuf byteBuf2, int i10) {
        if (byteBuf.readableBytes() < 2) {
            return -1;
        }
        int writerIndex = byteBuf2.writerIndex();
        int i11 = ((b10 >> 2) & 63) + 1;
        int readUnsignedShortLE = byteBuf.readUnsignedShortLE();
        validateOffset(readUnsignedShortLE, i10);
        byteBuf2.markReaderIndex();
        if (readUnsignedShortLE < i11) {
            for (int i12 = i11 / readUnsignedShortLE; i12 > 0; i12--) {
                byteBuf2.readerIndex(writerIndex - readUnsignedShortLE);
                byteBuf2.readBytes(byteBuf2, readUnsignedShortLE);
            }
            int i13 = i11 % readUnsignedShortLE;
            if (i13 != 0) {
                byteBuf2.readerIndex(writerIndex - readUnsignedShortLE);
                byteBuf2.readBytes(byteBuf2, i13);
            }
        } else {
            byteBuf2.readerIndex(writerIndex - readUnsignedShortLE);
            byteBuf2.readBytes(byteBuf2, i11);
        }
        byteBuf2.resetReaderIndex();
        return i11;
    }

    private static int decodeCopyWith4ByteOffset(byte b10, ByteBuf byteBuf, ByteBuf byteBuf2, int i10) {
        if (byteBuf.readableBytes() < 4) {
            return -1;
        }
        int writerIndex = byteBuf2.writerIndex();
        int i11 = ((b10 >> 2) & 63) + 1;
        int readIntLE = byteBuf.readIntLE();
        validateOffset(readIntLE, i10);
        byteBuf2.markReaderIndex();
        if (readIntLE < i11) {
            for (int i12 = i11 / readIntLE; i12 > 0; i12--) {
                byteBuf2.readerIndex(writerIndex - readIntLE);
                byteBuf2.readBytes(byteBuf2, readIntLE);
            }
            int i13 = i11 % readIntLE;
            if (i13 != 0) {
                byteBuf2.readerIndex(writerIndex - readIntLE);
                byteBuf2.readBytes(byteBuf2, i13);
            }
        } else {
            byteBuf2.readerIndex(writerIndex - readIntLE);
            byteBuf2.readBytes(byteBuf2, i11);
        }
        byteBuf2.resetReaderIndex();
        return i11;
    }

    static int decodeLiteral(byte b10, ByteBuf byteBuf, ByteBuf byteBuf2) {
        byteBuf.markReaderIndex();
        int i10 = (b10 >> 2) & 63;
        switch (i10) {
            case 60:
                if (byteBuf.isReadable()) {
                    i10 = byteBuf.readUnsignedByte();
                    break;
                } else {
                    return -1;
                }
            case 61:
                if (byteBuf.readableBytes() >= 2) {
                    i10 = byteBuf.readUnsignedShortLE();
                    break;
                } else {
                    return -1;
                }
            case 62:
                if (byteBuf.readableBytes() >= 3) {
                    i10 = byteBuf.readUnsignedMediumLE();
                    break;
                } else {
                    return -1;
                }
            case 63:
                if (byteBuf.readableBytes() >= 4) {
                    i10 = byteBuf.readIntLE();
                    break;
                } else {
                    return -1;
                }
        }
        int i11 = i10 + 1;
        if (byteBuf.readableBytes() < i11) {
            byteBuf.resetReaderIndex();
            return -1;
        }
        byteBuf2.writeBytes(byteBuf, i11);
        return i11;
    }

    private static void encodeCopy(ByteBuf byteBuf, int i10, int i11) {
        while (i11 >= 68) {
            encodeCopyWithOffset(byteBuf, i10, 64);
            i11 -= 64;
        }
        if (i11 > 64) {
            encodeCopyWithOffset(byteBuf, i10, 60);
            i11 -= 60;
        }
        encodeCopyWithOffset(byteBuf, i10, i11);
    }

    private static void encodeCopyWithOffset(ByteBuf byteBuf, int i10, int i11) {
        if (i11 >= 12 || i10 >= 2048) {
            byteBuf.writeByte(((i11 - 1) << 2) | 2);
            byteBuf.writeByte(i10 & 255);
            i10 >>= 8;
        } else {
            byteBuf.writeByte(((i11 - 4) << 2) | 1 | ((i10 >> 8) << 5));
        }
        byteBuf.writeByte(i10 & 255);
    }

    static void encodeLiteral(ByteBuf byteBuf, ByteBuf byteBuf2, int i10) {
        if (i10 < 61) {
            byteBuf2.writeByte((i10 - 1) << 2);
        } else {
            int i11 = i10 - 1;
            int bitsToEncode = (bitsToEncode(i11) / 8) + 1;
            byteBuf2.writeByte((bitsToEncode + 59) << 2);
            for (int i12 = 0; i12 < bitsToEncode; i12++) {
                byteBuf2.writeByte((i11 >> (i12 * 8)) & 255);
            }
        }
        byteBuf2.writeBytes(byteBuf, i10);
    }

    private static int findMatchingLength(ByteBuf byteBuf, int i10, int i11, int i12) {
        int i13 = 0;
        while (i11 <= i12 - 4 && byteBuf.getInt(i11) == byteBuf.getInt(i10 + i13)) {
            i11 += 4;
            i13 += 4;
        }
        while (i11 < i12 && byteBuf.getByte(i10 + i13) == byteBuf.getByte(i11)) {
            i11++;
            i13++;
        }
        return i13;
    }

    private short[] getHashTable(int i10) {
        return this.reuseHashtable ? getHashTableFastThreadLocalArrayFill(i10) : new short[i10];
    }

    public static short[] getHashTableFastThreadLocalArrayFill(int i10) {
        FastThreadLocal<short[]> fastThreadLocal = HASH_TABLE;
        short[] sArr = fastThreadLocal.get();
        if (sArr == null || sArr.length < i10) {
            short[] sArr2 = new short[i10];
            fastThreadLocal.set(sArr2);
            return sArr2;
        }
        Arrays.fill(sArr, 0, i10, 0);
        return sArr;
    }

    private static int hash(ByteBuf byteBuf, int i10, int i11) {
        return (byteBuf.getInt(i10) * 506832829) >>> i11;
    }

    static int maskChecksum(long j10) {
        return (int) (((j10 << 17) | (j10 >> 15)) - 1568478504);
    }

    private static int readPreamble(ByteBuf byteBuf) {
        int i10 = 0;
        int i11 = 0;
        while (byteBuf.isReadable()) {
            short readUnsignedByte = byteBuf.readUnsignedByte();
            int i12 = i11 + 1;
            i10 |= (readUnsignedByte & 127) << (i11 * 7);
            if ((readUnsignedByte & 128) == 0) {
                return i10;
            }
            if (i12 < 4) {
                i11 = i12;
            } else {
                throw new DecompressionException("Preamble is greater than 4 bytes");
            }
        }
        return 0;
    }

    static void validateChecksum(int i10, ByteBuf byteBuf) {
        validateChecksum(i10, byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    static void validateChecksum(int i10, ByteBuf byteBuf, int i11, int i12) {
        int calculateChecksum = calculateChecksum(byteBuf, i11, i12);
        if (calculateChecksum != i10) {
            throw new DecompressionException("mismatching checksum: " + Integer.toHexString(calculateChecksum) + " (expected: " + Integer.toHexString(i10) + ')');
        }
    }

    private static void validateOffset(int i10, int i11) {
        if (i10 == 0) {
            throw new DecompressionException("Offset is less than minimum permissible value");
        } else if (i10 < 0) {
            throw new DecompressionException("Offset is greater than maximum value supported by this implementation");
        } else if (i10 > i11) {
            throw new DecompressionException("Offset exceeds size of chunk");
        }
    }

    public static Snappy withHashTableReuse() {
        return new Snappy(true);
    }

    public void decode(ByteBuf byteBuf, ByteBuf byteBuf2) {
        State state2;
        int i10;
        while (byteBuf.isReadable()) {
            int i11 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$Snappy$State[this.state.ordinal()];
            if (i11 == 1) {
                int readPreamble = readPreamble(byteBuf);
                if (readPreamble != -1 && readPreamble != 0) {
                    byteBuf2.ensureWritable(readPreamble);
                    this.state = State.READING_TAG;
                } else {
                    return;
                }
            } else if (i11 != 2) {
                if (i11 == 3) {
                    i10 = decodeLiteral(this.tag, byteBuf, byteBuf2);
                    if (i10 == -1) {
                        return;
                    }
                } else if (i11 == 4) {
                    byte b10 = this.tag;
                    byte b11 = b10 & 3;
                    if (b11 == 1) {
                        i10 = decodeCopyWith1ByteOffset(b10, byteBuf, byteBuf2, this.written);
                        if (i10 == -1) {
                            return;
                        }
                    } else if (b11 == 2) {
                        i10 = decodeCopyWith2ByteOffset(b10, byteBuf, byteBuf2, this.written);
                        if (i10 == -1) {
                            return;
                        }
                    } else if (b11 == 3) {
                        i10 = decodeCopyWith4ByteOffset(b10, byteBuf, byteBuf2, this.written);
                        if (i10 == -1) {
                            return;
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
                this.state = State.READING_TAG;
                this.written += i10;
            }
            if (byteBuf.isReadable()) {
                byte readByte = byteBuf.readByte();
                this.tag = readByte;
                byte b12 = readByte & 3;
                if (b12 == 0) {
                    state2 = State.READING_LITERAL;
                } else if (b12 == 1 || b12 == 2 || b12 == 3) {
                    state2 = State.READING_COPY;
                }
                this.state = state2;
            } else {
                return;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0063, code lost:
        encodeLiteral(r13, r14, r3 - r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0068, code lost:
        r4 = findMatchingLength(r13, r10 + 4, r3 + 4, r15) + 4;
        r5 = r3 + r4;
        encodeCopy(r14, r3 - r10, r4);
        r13.readerIndex(r13.readerIndex() + r4);
        r3 = r5 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0082, code lost:
        if (r5 < r8) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0085, code lost:
        r6 = r5 - r0;
        r2[hash(r13, r3, r1)] = (short) (r6 - 1);
        r4 = r3 + 1;
        r7 = hash(r13, r4, r1);
        r10 = r0 + r2[r7];
        r2[r7] = (short) r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00a5, code lost:
        if (r13.getInt(r4) == r13.getInt(r10)) goto L_0x00b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00b0, code lost:
        r3 = r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void encode(io.netty.buffer.ByteBuf r13, io.netty.buffer.ByteBuf r14, int r15) {
        /*
            r12 = this;
            r0 = 0
        L_0x0001:
            int r1 = r0 * 7
            int r1 = r15 >>> r1
            r2 = r1 & -128(0xffffffffffffff80, float:NaN)
            if (r2 == 0) goto L_0x0013
            r1 = r1 & 127(0x7f, float:1.78E-43)
            r1 = r1 | 128(0x80, float:1.794E-43)
            r14.writeByte(r1)
            int r0 = r0 + 1
            goto L_0x0001
        L_0x0013:
            r14.writeByte(r1)
            int r0 = r13.readerIndex()
            int r1 = io.netty.util.internal.MathUtil.findNextPositivePowerOfTwo(r15)
            r2 = 16384(0x4000, float:2.2959E-41)
            int r1 = java.lang.Math.min(r1, r2)
            short[] r2 = r12.getHashTable(r1)
            int r1 = java.lang.Integer.numberOfLeadingZeros(r1)
            int r1 = r1 + 1
            int r3 = r15 - r0
            r4 = 15
            if (r3 < r4) goto L_0x00b6
            int r3 = r0 + 1
            int r4 = hash(r13, r3, r1)
            r5 = r0
        L_0x003b:
            r6 = 32
        L_0x003d:
            int r7 = r6 + 1
            int r6 = r6 >> 5
            int r6 = r6 + r3
            int r8 = r15 + -4
            if (r6 <= r8) goto L_0x0049
        L_0x0046:
            r0 = r5
            goto L_0x00b6
        L_0x0049:
            int r9 = hash(r13, r6, r1)
            short r10 = r2[r4]
            int r10 = r10 + r0
            r11 = 65535(0xffff, float:9.1834E-41)
            r10 = r10 & r11
            int r11 = r3 - r0
            short r11 = (short) r11
            r2[r4] = r11
            int r4 = r13.getInt(r3)
            int r11 = r13.getInt(r10)
            if (r4 != r11) goto L_0x00b2
            int r4 = r3 - r5
            encodeLiteral(r13, r14, r4)
        L_0x0068:
            int r4 = r10 + 4
            int r5 = r3 + 4
            int r4 = findMatchingLength(r13, r4, r5, r15)
            int r4 = r4 + 4
            int r5 = r3 + r4
            int r3 = r3 - r10
            encodeCopy(r14, r3, r4)
            int r3 = r13.readerIndex()
            int r3 = r3 + r4
            r13.readerIndex(r3)
            int r3 = r5 + -1
            if (r5 < r8) goto L_0x0085
            goto L_0x0046
        L_0x0085:
            int r4 = hash(r13, r3, r1)
            int r6 = r5 - r0
            int r7 = r6 + -1
            short r7 = (short) r7
            r2[r4] = r7
            int r4 = r3 + 1
            int r7 = hash(r13, r4, r1)
            short r9 = r2[r7]
            int r10 = r0 + r9
            short r6 = (short) r6
            r2[r7] = r6
            int r4 = r13.getInt(r4)
            int r6 = r13.getInt(r10)
            if (r4 == r6) goto L_0x00b0
            int r3 = r3 + 2
            int r4 = hash(r13, r3, r1)
            int r3 = r5 + 1
            goto L_0x003b
        L_0x00b0:
            r3 = r5
            goto L_0x0068
        L_0x00b2:
            r3 = r6
            r6 = r7
            r4 = r9
            goto L_0x003d
        L_0x00b6:
            if (r0 >= r15) goto L_0x00bc
            int r15 = r15 - r0
            encodeLiteral(r13, r14, r15)
        L_0x00bc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.Snappy.encode(io.netty.buffer.ByteBuf, io.netty.buffer.ByteBuf, int):void");
    }

    /* access modifiers changed from: package-private */
    public int getPreamble(ByteBuf byteBuf) {
        if (this.state != State.READING_PREAMBLE) {
            return 0;
        }
        int readerIndex = byteBuf.readerIndex();
        try {
            return readPreamble(byteBuf);
        } finally {
            byteBuf.readerIndex(readerIndex);
        }
    }

    public void reset() {
        this.state = State.READING_PREAMBLE;
        this.tag = 0;
        this.written = 0;
    }
}
