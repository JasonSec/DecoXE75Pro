package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;

final class FastLz {
    static final byte BLOCK_TYPE_COMPRESSED = 1;
    static final byte BLOCK_TYPE_NON_COMPRESSED = 0;
    static final byte BLOCK_WITHOUT_CHECKSUM = 0;
    static final byte BLOCK_WITH_CHECKSUM = 16;
    static final int CHECKSUM_OFFSET = 4;
    private static final int HASH_LOG = 13;
    private static final int HASH_MASK = 8191;
    private static final int HASH_SIZE = 8192;
    static final int LEVEL_1 = 1;
    static final int LEVEL_2 = 2;
    static final int LEVEL_AUTO = 0;
    static final int MAGIC_NUMBER = 4607066;
    static final int MAX_CHUNK_LENGTH = 65535;
    private static final int MAX_COPY = 32;
    private static final int MAX_DISTANCE = 8191;
    private static final int MAX_FARDISTANCE = 73725;
    private static final int MAX_LEN = 264;
    static final int MIN_LENGTH_TO_COMPRESSION = 32;
    private static final int MIN_RECOMENDED_LENGTH_FOR_LEVEL_2 = 65536;
    static final int OPTIONS_OFFSET = 3;

    private FastLz() {
    }

    static int calculateOutputBufferLength(int i10) {
        return Math.max((int) (((double) i10) * 1.06d), 66);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:55:0x013d, code lost:
        if (r14 == 32) goto L_0x015b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0159, code lost:
        if (r14 == 32) goto L_0x015b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x015b, code lost:
        r13 = r1 + 1;
        r2.setByte(r1 + r3, 31);
        r11 = r6;
        r5 = 1;
        r14 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0169, code lost:
        r13 = r1;
        r11 = r6;
        r5 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x016f, code lost:
        r6 = r4;
        r4 = 2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x027c  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0173  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x017e  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0197  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01d3  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01df  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01eb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static int compress(io.netty.buffer.ByteBuf r25, int r26, int r27, io.netty.buffer.ByteBuf r28, int r29, int r30) {
        /*
            r0 = r25
            r1 = r27
            r2 = r28
            r3 = r29
            r4 = 2
            r5 = 1
            if (r30 != 0) goto L_0x0014
            r6 = 65536(0x10000, float:9.18355E-41)
            if (r1 >= r6) goto L_0x0012
            r6 = r5
            goto L_0x0016
        L_0x0012:
            r6 = r4
            goto L_0x0016
        L_0x0014:
            r6 = r30
        L_0x0016:
            int r7 = r1 + 0
            int r8 = r7 + -2
            int r7 = r7 + -12
            r9 = 8192(0x2000, float:1.14794E-41)
            int[] r10 = new int[r9]
            r11 = 4
            r12 = 0
            if (r1 >= r11) goto L_0x0047
            if (r1 == 0) goto L_0x0046
            int r4 = r3 + 0
            int r6 = r1 + -1
            byte r6 = (byte) r6
            r2.setByte(r4, r6)
            int r8 = r8 + r5
            r4 = r5
        L_0x0030:
            if (r12 > r8) goto L_0x0043
            int r6 = r4 + 1
            int r4 = r4 + r3
            int r7 = r12 + 1
            int r9 = r26 + r12
            byte r9 = r0.getByte(r9)
            r2.setByte(r4, r9)
            r4 = r6
            r12 = r7
            goto L_0x0030
        L_0x0043:
            int r0 = r1 + 1
            return r0
        L_0x0046:
            return r12
        L_0x0047:
            r1 = r12
        L_0x0048:
            if (r1 >= r9) goto L_0x004f
            r10[r1] = r12
            int r1 = r1 + 1
            goto L_0x0048
        L_0x004f:
            int r1 = r3 + 0
            r9 = 31
            r2.setByte(r1, r9)
            int r1 = r3 + 1
            int r11 = r26 + 0
            byte r11 = r0.getByte(r11)
            r2.setByte(r1, r11)
            int r1 = r3 + 2
            int r11 = r26 + 1
            byte r11 = r0.getByte(r11)
            r2.setByte(r1, r11)
            r11 = r4
            r14 = r11
            r13 = 3
        L_0x006f:
            if (r11 >= r7) goto L_0x030d
            r16 = 1
            r18 = 0
            if (r6 != r4) goto L_0x0099
            int r1 = r26 + r11
            byte r12 = r0.getByte(r1)
            int r9 = r1 + -1
            byte r15 = r0.getByte(r9)
            if (r12 != r15) goto L_0x0099
            int r9 = readU16(r0, r9)
            int r1 = r1 + 1
            int r1 = readU16(r0, r1)
            if (r9 != r1) goto L_0x0099
            int r1 = r11 + 3
            int r9 = r11 + 2
            r12 = r5
            r20 = r16
            goto L_0x009e
        L_0x0099:
            r1 = r11
            r20 = r18
            r9 = 0
            r12 = 0
        L_0x009e:
            r22 = 8191(0x1fff, double:4.047E-320)
            if (r12 != 0) goto L_0x0173
            int r9 = r26 + r1
            int r12 = hashFunction(r0, r9)
            r15 = r10[r12]
            int r4 = r11 - r15
            r24 = r6
            long r5 = (long) r4
            r10[r12] = r11
            int r4 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r4 == 0) goto L_0x0144
            r4 = r24
            r12 = 1
            if (r4 != r12) goto L_0x00c0
            int r12 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r12 < 0) goto L_0x00c7
            goto L_0x0146
        L_0x00c0:
            r20 = 73725(0x11ffd, double:3.6425E-319)
            int r12 = (r5 > r20 ? 1 : (r5 == r20 ? 0 : -1))
            if (r12 >= 0) goto L_0x0146
        L_0x00c7:
            int r12 = r15 + 1
            int r15 = r26 + r15
            byte r15 = r0.getByte(r15)
            int r1 = r1 + 1
            byte r9 = r0.getByte(r9)
            if (r15 != r9) goto L_0x0146
            int r9 = r12 + 1
            int r12 = r26 + r12
            byte r12 = r0.getByte(r12)
            int r15 = r1 + 1
            int r1 = r26 + r1
            byte r1 = r0.getByte(r1)
            if (r12 != r1) goto L_0x0146
            int r1 = r9 + 1
            int r9 = r26 + r9
            byte r9 = r0.getByte(r9)
            int r12 = r15 + 1
            int r15 = r26 + r15
            byte r15 = r0.getByte(r15)
            if (r9 == r15) goto L_0x00fc
            goto L_0x0146
        L_0x00fc:
            r9 = 2
            if (r4 != r9) goto L_0x0140
            int r9 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r9 < 0) goto L_0x0140
            int r9 = r12 + 1
            int r12 = r26 + r12
            byte r12 = r0.getByte(r12)
            int r15 = r1 + 1
            int r1 = r26 + r1
            byte r1 = r0.getByte(r1)
            if (r12 != r1) goto L_0x012a
            int r1 = r26 + r9
            byte r1 = r0.getByte(r1)
            int r9 = r15 + 1
            int r12 = r26 + r15
            byte r12 = r0.getByte(r12)
            if (r1 == r12) goto L_0x0126
            goto L_0x012a
        L_0x0126:
            r1 = 5
            r20 = r5
            goto L_0x0175
        L_0x012a:
            int r1 = r13 + 1
            int r5 = r3 + r13
            int r6 = r11 + 1
            int r9 = r26 + r11
            byte r9 = r0.getByte(r9)
            r2.setByte(r5, r9)
            int r14 = r14 + 1
            r5 = 32
            if (r14 != r5) goto L_0x0169
            goto L_0x015b
        L_0x0140:
            r9 = r1
            r20 = r5
            goto L_0x0174
        L_0x0144:
            r4 = r24
        L_0x0146:
            int r1 = r13 + 1
            int r5 = r3 + r13
            int r6 = r11 + 1
            int r9 = r26 + r11
            byte r9 = r0.getByte(r9)
            r2.setByte(r5, r9)
            int r14 = r14 + 1
            r5 = 32
            if (r14 != r5) goto L_0x0169
        L_0x015b:
            int r13 = r1 + 1
            int r1 = r1 + r3
            r5 = 31
            r2.setByte(r1, r5)
            r9 = r5
            r11 = r6
            r5 = 1
            r12 = 0
            r14 = 0
            goto L_0x016f
        L_0x0169:
            r13 = r1
            r11 = r6
            r5 = 1
            r9 = 31
            r12 = 0
        L_0x016f:
            r6 = r4
            r4 = 2
            goto L_0x006f
        L_0x0173:
            r4 = r6
        L_0x0174:
            r1 = 3
        L_0x0175:
            int r1 = r1 + r11
            long r20 = r20 - r16
            int r5 = (r20 > r18 ? 1 : (r20 == r18 ? 0 : -1))
            r6 = 8
            if (r5 != 0) goto L_0x0197
            int r5 = r26 + r1
            r12 = 1
            int r5 = r5 - r12
            byte r5 = r0.getByte(r5)
        L_0x0186:
            if (r1 >= r8) goto L_0x01d1
            int r12 = r9 + 1
            int r9 = r26 + r9
            byte r9 = r0.getByte(r9)
            if (r9 == r5) goto L_0x0193
            goto L_0x01d1
        L_0x0193:
            int r1 = r1 + 1
            r9 = r12
            goto L_0x0186
        L_0x0197:
            r5 = 0
        L_0x0198:
            if (r5 >= r6) goto L_0x01b5
            int r12 = r9 + 1
            int r9 = r26 + r9
            byte r9 = r0.getByte(r9)
            int r15 = r1 + 1
            int r1 = r26 + r1
            byte r1 = r0.getByte(r1)
            if (r9 == r1) goto L_0x01b0
            r9 = r12
            r1 = r15
            r5 = 1
            goto L_0x01b6
        L_0x01b0:
            int r5 = r5 + 1
            r9 = r12
            r1 = r15
            goto L_0x0198
        L_0x01b5:
            r5 = 0
        L_0x01b6:
            if (r5 != 0) goto L_0x01d1
        L_0x01b8:
            if (r1 >= r8) goto L_0x01d1
            int r5 = r9 + 1
            int r9 = r26 + r9
            byte r9 = r0.getByte(r9)
            int r12 = r1 + 1
            int r1 = r26 + r1
            byte r1 = r0.getByte(r1)
            if (r9 == r1) goto L_0x01ce
            r1 = r12
            goto L_0x01d1
        L_0x01ce:
            r9 = r5
            r1 = r12
            goto L_0x01b8
        L_0x01d1:
            if (r14 == 0) goto L_0x01df
            int r5 = r3 + r13
            int r5 = r5 - r14
            r9 = 1
            int r5 = r5 - r9
            int r14 = r14 + -1
            byte r9 = (byte) r14
            r2.setByte(r5, r9)
            goto L_0x01e1
        L_0x01df:
            int r13 = r13 + -1
        L_0x01e1:
            r5 = -3
            int r1 = r1 + r5
            int r9 = r1 - r11
            r14 = 7
            r15 = 255(0xff, double:1.26E-321)
            r5 = 2
            if (r4 != r5) goto L_0x027c
            int r5 = (r20 > r22 ? 1 : (r20 == r22 ? 0 : -1))
            if (r5 >= 0) goto L_0x0225
            int r5 = r13 + 1
            if (r9 >= r14) goto L_0x0203
            int r11 = r3 + r13
            int r9 = r9 << 5
            long r12 = (long) r9
            long r17 = r20 >>> r6
            long r12 = r12 + r17
            int r6 = (int) r12
            byte r6 = (byte) r6
            r2.setByte(r11, r6)
            goto L_0x02bd
        L_0x0203:
            int r13 = r13 + r3
            long r22 = r20 >>> r6
            r17 = 224(0xe0, double:1.107E-321)
            long r11 = r22 + r17
            int r6 = (int) r11
            byte r6 = (byte) r6
            r2.setByte(r13, r6)
            int r9 = r9 + -7
        L_0x0211:
            r6 = 255(0xff, float:3.57E-43)
            if (r9 < r6) goto L_0x0220
            int r6 = r5 + 1
            int r5 = r5 + r3
            r11 = -1
            r2.setByte(r5, r11)
            int r9 = r9 + -255
            r5 = r6
            goto L_0x0211
        L_0x0220:
            int r6 = r5 + 1
            int r5 = r5 + r3
            goto L_0x02d9
        L_0x0225:
            long r20 = r20 - r22
            int r5 = r13 + 1
            int r11 = r3 + r13
            if (r9 >= r14) goto L_0x0249
            int r9 = r9 << 5
            r12 = 31
            int r9 = r9 + r12
            byte r9 = (byte) r9
            r2.setByte(r11, r9)
            int r9 = r5 + 1
            int r5 = r5 + r3
            r11 = -1
            r2.setByte(r5, r11)
            int r5 = r9 + 1
            int r9 = r9 + r3
            long r11 = r20 >>> r6
            int r6 = (int) r11
            byte r6 = (byte) r6
            r2.setByte(r9, r6)
            goto L_0x02bd
        L_0x0249:
            r12 = -1
            r2.setByte(r11, r12)
            int r9 = r9 + -7
            r11 = 255(0xff, float:3.57E-43)
        L_0x0251:
            if (r9 < r11) goto L_0x025e
            int r13 = r5 + 1
            int r5 = r5 + r3
            r2.setByte(r5, r12)
            int r9 = r9 + -255
            r5 = r13
            r12 = -1
            goto L_0x0251
        L_0x025e:
            int r11 = r5 + 1
            int r5 = r5 + r3
            byte r9 = (byte) r9
            r2.setByte(r5, r9)
            int r5 = r11 + 1
            int r9 = r3 + r11
            r11 = -1
            r2.setByte(r9, r11)
            int r9 = r5 + 1
            int r5 = r5 + r3
            long r11 = r20 >>> r6
            int r6 = (int) r11
            byte r6 = (byte) r6
            r2.setByte(r5, r6)
            int r6 = r9 + 1
            int r5 = r3 + r9
            goto L_0x02c0
        L_0x027c:
            r5 = 262(0x106, float:3.67E-43)
            if (r9 <= r5) goto L_0x02aa
        L_0x0280:
            if (r9 <= r5) goto L_0x02aa
            int r11 = r13 + 1
            int r12 = r3 + r13
            long r22 = r20 >>> r6
            r18 = 224(0xe0, double:1.107E-321)
            long r5 = r22 + r18
            int r5 = (int) r5
            byte r5 = (byte) r5
            r2.setByte(r12, r5)
            int r5 = r11 + 1
            int r6 = r3 + r11
            r11 = -3
            r2.setByte(r6, r11)
            int r13 = r5 + 1
            int r5 = r5 + r3
            long r11 = r20 & r15
            int r6 = (int) r11
            byte r6 = (byte) r6
            r2.setByte(r5, r6)
            int r9 = r9 + -262
            r5 = 262(0x106, float:3.67E-43)
            r6 = 8
            goto L_0x0280
        L_0x02aa:
            int r5 = r13 + 1
            int r6 = r3 + r13
            if (r9 >= r14) goto L_0x02c8
            int r9 = r9 << 5
            long r11 = (long) r9
            r9 = 8
            long r13 = r20 >>> r9
            long r11 = r11 + r13
            int r9 = (int) r11
            byte r9 = (byte) r9
            r2.setByte(r6, r9)
        L_0x02bd:
            int r6 = r5 + 1
            int r5 = r5 + r3
        L_0x02c0:
            long r11 = r20 & r15
            int r9 = (int) r11
            byte r9 = (byte) r9
            r2.setByte(r5, r9)
            goto L_0x02e8
        L_0x02c8:
            r11 = 8
            long r11 = r20 >>> r11
            r13 = 224(0xe0, double:1.107E-321)
            long r11 = r11 + r13
            int r11 = (int) r11
            byte r11 = (byte) r11
            r2.setByte(r6, r11)
            int r6 = r5 + 1
            int r5 = r5 + r3
            int r9 = r9 + -7
        L_0x02d9:
            byte r9 = (byte) r9
            r2.setByte(r5, r9)
            int r5 = r6 + 1
            int r6 = r6 + r3
            long r11 = r20 & r15
            int r9 = (int) r11
            byte r9 = (byte) r9
            r2.setByte(r6, r9)
            r6 = r5
        L_0x02e8:
            int r5 = r26 + r1
            int r5 = hashFunction(r0, r5)
            int r9 = r1 + 1
            r10[r5] = r1
            int r1 = r26 + r9
            int r1 = hashFunction(r0, r1)
            int r11 = r9 + 1
            r10[r1] = r9
            int r13 = r6 + 1
            int r1 = r3 + r6
            r5 = 31
            r2.setByte(r1, r5)
            r6 = r4
            r9 = r5
            r4 = 2
            r5 = 1
            r12 = 0
            r14 = 0
            goto L_0x006f
        L_0x030d:
            r1 = r5
            r4 = r6
            int r8 = r8 + r1
        L_0x0310:
            if (r11 > r8) goto L_0x0335
            int r1 = r13 + 1
            int r5 = r3 + r13
            int r6 = r11 + 1
            int r7 = r26 + r11
            byte r7 = r0.getByte(r7)
            r2.setByte(r5, r7)
            int r14 = r14 + 1
            r5 = 32
            if (r14 != r5) goto L_0x0332
            int r13 = r1 + 1
            int r1 = r1 + r3
            r5 = 31
            r2.setByte(r1, r5)
            r11 = r6
            r14 = 0
            goto L_0x0310
        L_0x0332:
            r13 = r1
            r11 = r6
            goto L_0x0310
        L_0x0335:
            if (r14 == 0) goto L_0x0342
            int r0 = r3 + r13
            int r0 = r0 - r14
            r1 = 1
            int r0 = r0 - r1
            int r14 = r14 - r1
            byte r1 = (byte) r14
            r2.setByte(r0, r1)
            goto L_0x0344
        L_0x0342:
            int r13 = r13 + -1
        L_0x0344:
            r0 = 2
            if (r4 != r0) goto L_0x0351
            byte r0 = r28.getByte(r29)
            r1 = 32
            r0 = r0 | r1
            r2.setByte(r3, r0)
        L_0x0351:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.FastLz.compress(io.netty.buffer.ByteBuf, int, int, io.netty.buffer.ByteBuf, int, int):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00d7 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00d8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static int decompress(io.netty.buffer.ByteBuf r29, int r30, int r31, io.netty.buffer.ByteBuf r32, int r33, int r34) {
        /*
            r0 = r29
            r1 = r31
            r2 = r32
            r3 = r34
            byte r4 = r29.getByte(r30)
            r5 = 5
            int r4 = r4 >> r5
            r6 = 1
            int r4 = r4 + r6
            r7 = 0
            if (r4 == r6) goto L_0x0038
            r8 = 2
            if (r4 != r8) goto L_0x0017
            goto L_0x0038
        L_0x0017:
            io.netty.handler.codec.compression.DecompressionException r0 = new io.netty.handler.codec.compression.DecompressionException
            r1 = 3
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r1[r7] = r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            r1[r6] = r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            r1[r8] = r2
            java.lang.String r2 = "invalid level: %d (expected: %d or %d)"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x0038:
            int r8 = r30 + 0
            byte r8 = r0.getByte(r8)
            r8 = r8 & 31
            long r8 = (long) r8
            r11 = r6
            r12 = r11
            r10 = r7
        L_0x0044:
            long r13 = r8 >> r5
            r15 = 31
            long r15 = r15 & r8
            r17 = 8
            long r15 = r15 << r17
            r18 = 32
            int r18 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            r19 = 0
            r21 = 1
            if (r18 < 0) goto L_0x0168
            long r13 = r13 - r21
            r23 = r8
            long r7 = (long) r10
            long r5 = r7 - r15
            int r5 = (int) r5
            r25 = 6
            int r6 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
            if (r6 != 0) goto L_0x0088
            r6 = 1
            if (r4 != r6) goto L_0x0076
            int r6 = r11 + 1
            int r11 = r30 + r11
            short r11 = r0.getUnsignedByte(r11)
            r26 = r10
            long r9 = (long) r11
            long r13 = r13 + r9
            r11 = r6
            goto L_0x008a
        L_0x0076:
            r26 = r10
        L_0x0078:
            int r6 = r11 + 1
            int r9 = r30 + r11
            short r9 = r0.getUnsignedByte(r9)
            long r10 = (long) r9
            long r13 = r13 + r10
            r10 = 255(0xff, float:3.57E-43)
            r11 = r6
            if (r9 == r10) goto L_0x0078
            goto L_0x008a
        L_0x0088:
            r26 = r10
        L_0x008a:
            r6 = 1
            if (r4 != r6) goto L_0x0098
            int r6 = r11 + 1
            int r9 = r30 + r11
            short r9 = r0.getUnsignedByte(r9)
            int r5 = r5 - r9
        L_0x0096:
            r15 = r4
            goto L_0x00c7
        L_0x0098:
            int r6 = r11 + 1
            int r9 = r30 + r11
            short r9 = r0.getUnsignedByte(r9)
            int r5 = r5 - r9
            r10 = 255(0xff, float:3.57E-43)
            if (r9 != r10) goto L_0x0096
            r9 = 7936(0x1f00, double:3.921E-320)
            int r9 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r9 != 0) goto L_0x0096
            int r5 = r6 + 1
            int r6 = r30 + r6
            short r6 = r0.getUnsignedByte(r6)
            int r6 = r6 << 8
            long r9 = (long) r6
            int r6 = r5 + 1
            int r5 = r30 + r5
            short r5 = r0.getUnsignedByte(r5)
            r15 = r4
            long r4 = (long) r5
            long r9 = r9 + r4
            long r4 = r7 - r9
            r9 = 8191(0x1fff, double:4.047E-320)
            long r4 = r4 - r9
            int r5 = (int) r4
        L_0x00c7:
            long r7 = r7 + r13
            r9 = 3
            long r7 = r7 + r9
            long r9 = (long) r3
            int r4 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r4 <= 0) goto L_0x00d2
            r4 = 0
            return r4
        L_0x00d2:
            r4 = 0
            int r7 = r5 + -1
            if (r7 >= 0) goto L_0x00d8
            return r4
        L_0x00d8:
            if (r6 >= r1) goto L_0x00e7
            int r4 = r6 + 1
            int r6 = r30 + r6
            short r6 = r0.getUnsignedByte(r6)
            long r8 = (long) r6
            r6 = r4
            r7 = r26
            goto L_0x00ec
        L_0x00e7:
            r8 = r23
            r7 = r26
            r12 = 0
        L_0x00ec:
            if (r5 != r7) goto L_0x011c
            int r4 = r33 + r5
            r10 = 1
            int r4 = r4 - r10
            byte r4 = r2.getByte(r4)
            int r5 = r7 + 1
            int r7 = r33 + r7
            r2.setByte(r7, r4)
            int r7 = r5 + 1
            int r5 = r33 + r5
            r2.setByte(r5, r4)
            int r5 = r7 + 1
            int r7 = r33 + r7
            r2.setByte(r7, r4)
        L_0x010b:
            int r7 = (r13 > r19 ? 1 : (r13 == r19 ? 0 : -1))
            if (r7 == 0) goto L_0x011a
            int r7 = r5 + 1
            int r5 = r33 + r5
            r2.setByte(r5, r4)
            long r13 = r13 - r21
            r5 = r7
            goto L_0x010b
        L_0x011a:
            r4 = r5
            goto L_0x0164
        L_0x011c:
            r10 = 1
            int r5 = r5 + -1
            int r4 = r7 + 1
            int r7 = r33 + r7
            int r11 = r5 + 1
            int r5 = r33 + r5
            byte r5 = r2.getByte(r5)
            r2.setByte(r7, r5)
            int r5 = r4 + 1
            int r4 = r33 + r4
            int r7 = r11 + 1
            int r11 = r33 + r11
            byte r11 = r2.getByte(r11)
            r2.setByte(r4, r11)
            int r4 = r5 + 1
            int r5 = r33 + r5
            int r11 = r7 + 1
            int r7 = r33 + r7
            byte r7 = r2.getByte(r7)
            r2.setByte(r5, r7)
        L_0x014c:
            int r5 = (r13 > r19 ? 1 : (r13 == r19 ? 0 : -1))
            if (r5 == 0) goto L_0x0164
            int r5 = r4 + 1
            int r4 = r33 + r4
            int r7 = r11 + 1
            int r11 = r33 + r11
            byte r11 = r2.getByte(r11)
            r2.setByte(r4, r11)
            long r13 = r13 - r21
            r4 = r5
            r11 = r7
            goto L_0x014c
        L_0x0164:
            r11 = r6
            r6 = 0
            goto L_0x01c2
        L_0x0168:
            r15 = r4
            r23 = r8
            r7 = r10
            r10 = r6
            long r8 = r23 + r21
            long r4 = (long) r7
            long r4 = r4 + r8
            long r12 = (long) r3
            int r4 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            r6 = 0
            if (r4 <= 0) goto L_0x0178
            return r6
        L_0x0178:
            long r4 = (long) r11
            long r4 = r4 + r8
            long r12 = (long) r1
            int r4 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r4 <= 0) goto L_0x0180
            return r6
        L_0x0180:
            int r4 = r7 + 1
            int r5 = r33 + r7
            int r7 = r11 + 1
            int r11 = r30 + r11
            byte r11 = r0.getByte(r11)
            r2.setByte(r5, r11)
            long r8 = r8 - r21
        L_0x0191:
            int r5 = (r8 > r19 ? 1 : (r8 == r19 ? 0 : -1))
            if (r5 == 0) goto L_0x01a9
            int r5 = r4 + 1
            int r4 = r33 + r4
            int r11 = r7 + 1
            int r7 = r30 + r7
            byte r7 = r0.getByte(r7)
            r2.setByte(r4, r7)
            long r8 = r8 - r21
            r4 = r5
            r7 = r11
            goto L_0x0191
        L_0x01a9:
            if (r7 >= r1) goto L_0x01ad
            r5 = r10
            goto L_0x01ae
        L_0x01ad:
            r5 = r6
        L_0x01ae:
            if (r5 == 0) goto L_0x01c0
            int r8 = r7 + 1
            int r7 = r30 + r7
            short r7 = r0.getUnsignedByte(r7)
            long r11 = (long) r7
            r27 = r11
            r12 = r5
            r11 = r8
            r8 = r27
            goto L_0x01c2
        L_0x01c0:
            r12 = r5
            r11 = r7
        L_0x01c2:
            if (r12 != 0) goto L_0x01c5
            return r4
        L_0x01c5:
            r7 = r6
            r6 = r10
            r5 = 5
            r10 = r4
            r4 = r15
            goto L_0x0044
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.FastLz.decompress(io.netty.buffer.ByteBuf, int, int, io.netty.buffer.ByteBuf, int, int):int");
    }

    private static int hashFunction(ByteBuf byteBuf, int i10) {
        int readU16 = readU16(byteBuf, i10);
        return ((readU16(byteBuf, i10 + 1) ^ (readU16 >> 3)) ^ readU16) & 8191;
    }

    private static int readU16(ByteBuf byteBuf, int i10) {
        int i11 = i10 + 1;
        if (i11 >= byteBuf.readableBytes()) {
            return byteBuf.getUnsignedByte(i10);
        }
        return byteBuf.getUnsignedByte(i10) | (byteBuf.getUnsignedByte(i11) << 8);
    }
}
