package io.netty.handler.codec.compression;

final class Bzip2DivSufSort {
    private static final int BUCKET_A_SIZE = 256;
    private static final int BUCKET_B_SIZE = 65536;
    private static final int INSERTIONSORT_THRESHOLD = 8;
    private static final int[] LOG_2_TABLE = {-1, 0, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7};
    private static final int SS_BLOCKSIZE = 1024;
    private static final int STACK_SIZE = 64;
    private final int[] SA;
    private final byte[] T;

    /* renamed from: n  reason: collision with root package name */
    private final int f87874n;

    private static class PartitionResult {
        final int first;
        final int last;

        PartitionResult(int i10, int i11) {
            this.first = i10;
            this.last = i11;
        }
    }

    private static class StackEntry {

        /* renamed from: a  reason: collision with root package name */
        final int f87875a;

        /* renamed from: b  reason: collision with root package name */
        final int f87876b;

        /* renamed from: c  reason: collision with root package name */
        final int f87877c;

        /* renamed from: d  reason: collision with root package name */
        final int f87878d;

        StackEntry(int i10, int i11, int i12, int i13) {
            this.f87875a = i10;
            this.f87876b = i11;
            this.f87877c = i12;
            this.f87878d = i13;
        }
    }

    private static class TRBudget {
        int budget;
        int chance;

        TRBudget(int i10, int i11) {
            this.budget = i10;
            this.chance = i11;
        }

        /* access modifiers changed from: package-private */
        public boolean update(int i10, int i11) {
            int i12 = this.budget - i11;
            this.budget = i12;
            if (i12 <= 0) {
                int i13 = this.chance - 1;
                this.chance = i13;
                if (i13 == 0) {
                    return false;
                }
                this.budget = i12 + i10;
            }
            return true;
        }
    }

    Bzip2DivSufSort(byte[] bArr, int[] iArr, int i10) {
        this.T = bArr;
        this.SA = iArr;
        this.f87874n = i10;
    }

    private static int BUCKET_B(int i10, int i11) {
        return i10 | (i11 << 8);
    }

    private static int BUCKET_BSTAR(int i10, int i11) {
        return (i10 << 8) | i11;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [byte[]] */
    /* JADX WARNING: type inference failed for: r4v5, types: [byte] */
    /* JADX WARNING: type inference failed for: r14v5, types: [byte] */
    /* JADX WARNING: type inference failed for: r9v0, types: [byte] */
    /* JADX WARNING: type inference failed for: r10v1, types: [byte] */
    /* JADX WARNING: type inference failed for: r10v4, types: [byte] */
    /* JADX WARNING: type inference failed for: r11v0, types: [byte] */
    /* JADX WARNING: type inference failed for: r9v6, types: [byte] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int constructBWT(int[] r13, int[] r14) {
        /*
            r12 = this;
            byte[] r0 = r12.T
            int[] r1 = r12.SA
            int r2 = r12.f87874n
            r3 = 0
            r4 = 254(0xfe, float:3.56E-43)
            r5 = r3
            r6 = r5
        L_0x000b:
            r7 = -1
            if (r4 < 0) goto L_0x0060
            int r5 = r4 + 1
            int r6 = BUCKET_BSTAR(r4, r5)
            r6 = r14[r6]
            r5 = r13[r5]
            r8 = r7
            r7 = r3
        L_0x001a:
            if (r6 > r5) goto L_0x005b
            r9 = r1[r5]
            if (r9 < 0) goto L_0x0055
            int r10 = r9 + -1
            if (r10 >= 0) goto L_0x0026
            int r10 = r2 + -1
        L_0x0026:
            byte r11 = r0[r10]
            r11 = r11 & 255(0xff, float:3.57E-43)
            if (r11 > r4) goto L_0x0058
            int r9 = ~r9
            r1[r5] = r9
            if (r10 <= 0) goto L_0x003a
            int r9 = r10 + -1
            byte r9 = r0[r9]
            r9 = r9 & 255(0xff, float:3.57E-43)
            if (r9 <= r11) goto L_0x003a
            int r10 = ~r10
        L_0x003a:
            if (r8 != r11) goto L_0x0041
            int r7 = r7 + -1
            r1[r7] = r10
            goto L_0x0058
        L_0x0041:
            if (r8 < 0) goto L_0x0049
            int r8 = BUCKET_B(r8, r4)
            r14[r8] = r7
        L_0x0049:
            int r7 = BUCKET_B(r11, r4)
            r7 = r14[r7]
            int r7 = r7 + -1
            r1[r7] = r10
            r8 = r11
            goto L_0x0058
        L_0x0055:
            int r9 = ~r9
            r1[r5] = r9
        L_0x0058:
            int r5 = r5 + -1
            goto L_0x001a
        L_0x005b:
            int r4 = r4 + -1
            r5 = r7
            r6 = r8
            goto L_0x000b
        L_0x0060:
            r14 = r7
        L_0x0061:
            if (r3 >= r2) goto L_0x00ab
            r4 = r1[r3]
            if (r4 < 0) goto L_0x0097
            int r8 = r4 + -1
            if (r8 >= 0) goto L_0x006d
            int r8 = r2 + -1
        L_0x006d:
            byte r9 = r0[r8]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r10 = r8 + 1
            byte r10 = r0[r10]
            r10 = r10 & 255(0xff, float:3.57E-43)
            if (r9 < r10) goto L_0x0098
            if (r8 <= 0) goto L_0x0084
            int r10 = r8 + -1
            byte r10 = r0[r10]
            r10 = r10 & 255(0xff, float:3.57E-43)
            if (r10 >= r9) goto L_0x0084
            int r8 = ~r8
        L_0x0084:
            if (r9 != r6) goto L_0x008b
            int r5 = r5 + 1
            r1[r5] = r8
            goto L_0x0098
        L_0x008b:
            if (r6 == r7) goto L_0x008f
            r13[r6] = r5
        L_0x008f:
            r5 = r13[r9]
            int r5 = r5 + 1
            r1[r5] = r8
            r6 = r9
            goto L_0x0098
        L_0x0097:
            int r4 = ~r4
        L_0x0098:
            if (r4 != 0) goto L_0x00a2
            int r14 = r2 + -1
            byte r14 = r0[r14]
            r1[r3] = r14
            r14 = r3
            goto L_0x00a8
        L_0x00a2:
            int r4 = r4 + -1
            byte r4 = r0[r4]
            r1[r3] = r4
        L_0x00a8:
            int r3 = r3 + 1
            goto L_0x0061
        L_0x00ab:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.Bzip2DivSufSort.constructBWT(int[], int[]):int");
    }

    private static int getIDX(int i10) {
        return i10 >= 0 ? i10 : ~i10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:107:0x01b8  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x0113 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x012e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void lsIntroSort(int r21, int r22, int r23, int r24, int r25) {
        /*
            r20 = this;
            r6 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            int[] r10 = r6.SA
            r0 = 64
            io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry[] r11 = new io.netty.handler.codec.compression.Bzip2DivSufSort.StackEntry[r0]
            int r0 = r25 - r24
            int r0 = trLog(r0)
            r13 = r24
            r14 = r25
            r15 = 0
            r16 = 0
        L_0x001b:
            int r5 = r14 - r13
            r1 = 8
            r17 = -1
            r4 = 1
            if (r5 > r1) goto L_0x0049
            if (r4 >= r5) goto L_0x0037
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r13
            r5 = r14
            r0.trInsertionSort(r1, r2, r3, r4, r5)
            r6.lsUpdateGroup(r7, r13, r14)
            goto L_0x003b
        L_0x0037:
            if (r5 != r4) goto L_0x003b
            r10[r13] = r17
        L_0x003b:
            if (r15 != 0) goto L_0x003e
            return
        L_0x003e:
            int r15 = r15 + -1
            r0 = r11[r15]
        L_0x0042:
            int r13 = r0.f87875a
            int r14 = r0.f87876b
            int r0 = r0.f87877c
            goto L_0x001b
        L_0x0049:
            int r3 = r0 + -1
            if (r0 != 0) goto L_0x0085
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r13
            r0.trHeapSort(r1, r2, r3, r4, r5)
            int r0 = r14 + -1
        L_0x005b:
            if (r13 >= r0) goto L_0x007a
            r1 = r10[r0]
            int r1 = r6.trGetC(r7, r8, r9, r1)
            int r0 = r0 + -1
        L_0x0065:
            if (r13 > r0) goto L_0x0077
            r2 = r10[r0]
            int r2 = r6.trGetC(r7, r8, r9, r2)
            if (r2 != r1) goto L_0x0077
            r2 = r10[r0]
            int r2 = ~r2
            r10[r0] = r2
            int r0 = r0 + -1
            goto L_0x0065
        L_0x0077:
            r16 = r1
            goto L_0x005b
        L_0x007a:
            r6.lsUpdateGroup(r7, r13, r14)
            if (r15 != 0) goto L_0x0080
            return
        L_0x0080:
            int r15 = r15 + -1
            r0 = r11[r15]
            goto L_0x0042
        L_0x0085:
            r0 = r20
            r1 = r21
            r2 = r22
            r5 = r3
            r3 = r23
            r12 = r4
            r4 = r13
            r18 = r5
            r5 = r14
            int r0 = r0.trPivot(r1, r2, r3, r4, r5)
            swapElements(r10, r13, r10, r0)
            r0 = r10[r13]
            int r0 = r6.trGetC(r7, r8, r9, r0)
            int r1 = r13 + 1
        L_0x00a2:
            if (r1 >= r14) goto L_0x00b1
            r2 = r10[r1]
            int r2 = r6.trGetC(r7, r8, r9, r2)
            if (r2 != r0) goto L_0x00b3
            int r1 = r1 + 1
            r16 = r2
            goto L_0x00a2
        L_0x00b1:
            r2 = r16
        L_0x00b3:
            if (r1 >= r14) goto L_0x00cc
            if (r2 >= r0) goto L_0x00cc
            r3 = r2
            r2 = r1
        L_0x00b9:
            int r1 = r1 + r12
            if (r1 >= r14) goto L_0x00ce
            r3 = r10[r1]
            int r3 = r6.trGetC(r7, r8, r9, r3)
            if (r3 > r0) goto L_0x00ce
            if (r3 != r0) goto L_0x00b9
            swapElements(r10, r1, r10, r2)
            int r2 = r2 + 1
            goto L_0x00b9
        L_0x00cc:
            r3 = r2
            r2 = r1
        L_0x00ce:
            int r4 = r14 + -1
        L_0x00d0:
            if (r1 >= r4) goto L_0x00dd
            r3 = r10[r4]
            int r3 = r6.trGetC(r7, r8, r9, r3)
            if (r3 != r0) goto L_0x00dd
            int r4 = r4 + -1
            goto L_0x00d0
        L_0x00dd:
            if (r1 >= r4) goto L_0x00f9
            if (r3 <= r0) goto L_0x00f9
            r5 = r4
        L_0x00e2:
            int r4 = r4 + -1
            if (r1 >= r4) goto L_0x00f6
            r3 = r10[r4]
            int r3 = r6.trGetC(r7, r8, r9, r3)
            if (r3 < r0) goto L_0x00f6
            if (r3 != r0) goto L_0x00e2
            swapElements(r10, r4, r10, r5)
            int r5 = r5 + -1
            goto L_0x00e2
        L_0x00f6:
            r16 = r3
            goto L_0x00fc
        L_0x00f9:
            r16 = r3
            r5 = r4
        L_0x00fc:
            if (r1 >= r4) goto L_0x012c
            swapElements(r10, r1, r10, r4)
        L_0x0101:
            int r1 = r1 + r12
            if (r1 >= r4) goto L_0x0118
            r3 = r10[r1]
            int r3 = r6.trGetC(r7, r8, r9, r3)
            if (r3 > r0) goto L_0x0116
            if (r3 != r0) goto L_0x0113
            swapElements(r10, r1, r10, r2)
            int r2 = r2 + 1
        L_0x0113:
            r16 = r3
            goto L_0x0101
        L_0x0116:
            r16 = r3
        L_0x0118:
            int r4 = r4 + -1
            if (r1 >= r4) goto L_0x00fc
            r3 = r10[r4]
            int r3 = r6.trGetC(r7, r8, r9, r3)
            if (r3 < r0) goto L_0x00f6
            if (r3 != r0) goto L_0x0116
            swapElements(r10, r4, r10, r5)
            int r5 = r5 + -1
            goto L_0x0116
        L_0x012c:
            if (r2 > r5) goto L_0x01b8
            int r0 = r1 + -1
            int r3 = r2 - r13
            int r2 = r1 - r2
            if (r3 <= r2) goto L_0x0137
            r3 = r2
        L_0x0137:
            int r4 = r1 - r3
            r12 = r13
        L_0x013a:
            if (r3 <= 0) goto L_0x0148
            swapElements(r10, r12, r10, r4)
            int r3 = r3 + -1
            r19 = 1
            int r12 = r12 + 1
            int r4 = r4 + 1
            goto L_0x013a
        L_0x0148:
            r19 = 1
            int r0 = r5 - r0
            int r3 = r14 - r5
            int r3 = r3 + -1
            if (r0 <= r3) goto L_0x0153
            goto L_0x0154
        L_0x0153:
            r3 = r0
        L_0x0154:
            int r4 = r14 - r3
        L_0x0156:
            if (r3 <= 0) goto L_0x0162
            swapElements(r10, r1, r10, r4)
            int r3 = r3 + -1
            int r1 = r1 + 1
            int r4 = r4 + 1
            goto L_0x0156
        L_0x0162:
            int r1 = r13 + r2
            int r0 = r14 - r0
            int r2 = r1 + -1
            r3 = r13
        L_0x0169:
            if (r3 >= r1) goto L_0x0173
            r4 = r10[r3]
            int r4 = r4 + r7
            r10[r4] = r2
            int r3 = r3 + 1
            goto L_0x0169
        L_0x0173:
            if (r0 >= r14) goto L_0x0182
            int r2 = r0 + -1
            r3 = r1
        L_0x0178:
            if (r3 >= r0) goto L_0x0182
            r4 = r10[r3]
            int r4 = r4 + r7
            r10[r4] = r2
            int r3 = r3 + 1
            goto L_0x0178
        L_0x0182:
            int r2 = r0 - r1
            r3 = 1
            if (r2 != r3) goto L_0x0189
            r10[r1] = r17
        L_0x0189:
            int r2 = r1 - r13
            int r3 = r14 - r0
            if (r2 > r3) goto L_0x01a3
            if (r13 >= r1) goto L_0x019f
            int r2 = r15 + 1
            io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry r3 = new io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry
            r4 = r18
            r5 = 0
            r3.<init>(r0, r14, r4, r5)
            r11[r15] = r3
            r14 = r1
            goto L_0x01b2
        L_0x019f:
            r4 = r18
            r13 = r0
            goto L_0x01b5
        L_0x01a3:
            r4 = r18
            r5 = 0
            if (r0 >= r14) goto L_0x01b4
            int r2 = r15 + 1
            io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry r3 = new io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry
            r3.<init>(r13, r1, r4, r5)
            r11[r15] = r3
            r13 = r0
        L_0x01b2:
            r15 = r2
            goto L_0x01b5
        L_0x01b4:
            r14 = r1
        L_0x01b5:
            r0 = r4
            goto L_0x001b
        L_0x01b8:
            r5 = 0
            if (r15 != 0) goto L_0x01bc
            return
        L_0x01bc:
            int r15 = r15 + -1
            r0 = r11[r15]
            goto L_0x0042
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.Bzip2DivSufSort.lsIntroSort(int, int, int, int, int):void");
    }

    private void lsSort(int i10, int i11, int i12) {
        int i13;
        int[] iArr = this.SA;
        int i14 = i12 + i10;
        while (true) {
            int i15 = 0;
            if ((-i11) < iArr[0]) {
                int i16 = 0;
                int i17 = 0;
                do {
                    int i18 = iArr[i17];
                    if (i18 < 0) {
                        i17 -= i18;
                        i16 += i18;
                        continue;
                    } else {
                        if (i16 != 0) {
                            iArr[i17 + i16] = i16;
                            i13 = 0;
                        } else {
                            i13 = i16;
                        }
                        int i19 = iArr[i18 + i10] + 1;
                        lsIntroSort(i10, i14, i10 + i11, i17, i19);
                        i16 = i13;
                        i17 = i19;
                        continue;
                    }
                } while (i17 < i11);
                if (i16 != 0) {
                    iArr[i17 + i16] = i16;
                }
                int i20 = i14 - i10;
                if (i11 < i20) {
                    do {
                        int i21 = iArr[i15];
                        if (i21 < 0) {
                            i15 -= i21;
                            continue;
                        } else {
                            int i22 = iArr[i21 + i10] + 1;
                            while (i15 < i22) {
                                iArr[iArr[i15] + i10] = i15;
                                i15++;
                            }
                            i15 = i22;
                            continue;
                        }
                    } while (i15 < i11);
                    return;
                }
                i14 += i20;
            } else {
                return;
            }
        }
    }

    private void lsUpdateGroup(int i10, int i11, int i12) {
        int[] iArr = this.SA;
        while (i11 < i12) {
            if (iArr[i11] >= 0) {
                int i13 = i11;
                do {
                    iArr[iArr[i13] + i10] = i13;
                    i13++;
                    if (i13 >= i12 || iArr[i13] < 0) {
                        iArr[i11] = i11 - i13;
                    }
                    iArr[iArr[i13] + i10] = i13;
                    i13++;
                    break;
                } while (iArr[i13] < 0);
                iArr[i11] = i11 - i13;
                if (i12 > i13) {
                    i11 = i13;
                } else {
                    return;
                }
            }
            int i14 = i11;
            do {
                iArr[i14] = ~iArr[i14];
                i14++;
            } while (iArr[i14] < 0);
            do {
                iArr[iArr[i11] + i10] = i14;
                i11++;
            } while (i11 <= i14);
            i11 = i14 + 1;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0027, code lost:
        r16 = true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0221  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0072 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x020e A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int sortTypeBstar(int[] r30, int[] r31) {
        /*
            r29 = this;
            r10 = r29
            byte[] r11 = r10.T
            int[] r12 = r10.SA
            int r13 = r10.f87874n
            r0 = 256(0x100, float:3.59E-43)
            int[] r1 = new int[r0]
            r14 = 1
            r2 = r14
        L_0x000e:
            r15 = 0
            r9 = 255(0xff, float:3.57E-43)
            if (r2 >= r13) goto L_0x0027
            int r3 = r2 + -1
            byte r3 = r11[r3]
            byte r4 = r11[r2]
            if (r3 == r4) goto L_0x0024
            r2 = r3 & 255(0xff, float:3.57E-43)
            r3 = r4 & 255(0xff, float:3.57E-43)
            if (r2 <= r3) goto L_0x0027
            r16 = r15
            goto L_0x0029
        L_0x0024:
            int r2 = r2 + 1
            goto L_0x000e
        L_0x0027:
            r16 = r14
        L_0x0029:
            int r17 = r13 + -1
            byte r2 = r11[r17]
            r3 = r2 & 255(0xff, float:3.57E-43)
            byte r4 = r11[r15]
            r5 = r4 & 255(0xff, float:3.57E-43)
            if (r3 < r5) goto L_0x003e
            if (r2 != r4) goto L_0x003a
            if (r16 == 0) goto L_0x003a
            goto L_0x003e
        L_0x003a:
            r2 = r13
            r3 = r17
            goto L_0x0072
        L_0x003e:
            if (r16 != 0) goto L_0x004e
            int r2 = BUCKET_BSTAR(r3, r5)
            r3 = r31[r2]
            int r3 = r3 + r14
            r31[r2] = r3
            int r2 = r13 + -1
            r12[r2] = r17
            goto L_0x0058
        L_0x004e:
            int r2 = BUCKET_B(r3, r5)
            r3 = r31[r2]
            int r3 = r3 + r14
            r31[r2] = r3
            r2 = r13
        L_0x0058:
            int r3 = r17 + -1
        L_0x005a:
            if (r3 < 0) goto L_0x0072
            byte r4 = r11[r3]
            r4 = r4 & r9
            int r5 = r3 + 1
            byte r5 = r11[r5]
            r5 = r5 & r9
            if (r4 > r5) goto L_0x0072
            int r4 = BUCKET_B(r4, r5)
            r5 = r31[r4]
            int r5 = r5 + r14
            r31[r4] = r5
            int r3 = r3 + -1
            goto L_0x005a
        L_0x0072:
            r18 = -1
            if (r3 < 0) goto L_0x00bb
        L_0x0076:
            byte r4 = r11[r3]
            r4 = r4 & r9
            r5 = r30[r4]
            int r5 = r5 + r14
            r30[r4] = r5
            int r3 = r3 + -1
            if (r3 < 0) goto L_0x008c
            byte r4 = r11[r3]
            r4 = r4 & r9
            int r5 = r3 + 1
            byte r5 = r11[r5]
            r5 = r5 & r9
            if (r4 >= r5) goto L_0x0076
        L_0x008c:
            if (r3 < 0) goto L_0x0072
            byte r4 = r11[r3]
            r4 = r4 & r9
            int r5 = r3 + 1
            byte r5 = r11[r5]
            r5 = r5 & r9
            int r4 = BUCKET_BSTAR(r4, r5)
            r5 = r31[r4]
            int r5 = r5 + r14
            r31[r4] = r5
            int r2 = r2 + -1
            r12[r2] = r3
        L_0x00a3:
            int r3 = r3 + -1
            if (r3 < 0) goto L_0x0072
            byte r4 = r11[r3]
            r4 = r4 & r9
            int r5 = r3 + 1
            byte r5 = r11[r5]
            r5 = r5 & r9
            if (r4 > r5) goto L_0x0072
            int r4 = BUCKET_B(r4, r5)
            r5 = r31[r4]
            int r5 = r5 + r14
            r31[r4] = r5
            goto L_0x00a3
        L_0x00bb:
            int r8 = r13 - r2
            if (r8 != 0) goto L_0x00c8
            r0 = r15
        L_0x00c0:
            if (r0 >= r13) goto L_0x00c7
            r12[r0] = r0
            int r0 = r0 + 1
            goto L_0x00c0
        L_0x00c7:
            return r15
        L_0x00c8:
            r2 = r15
            r4 = r2
            r3 = r18
        L_0x00cc:
            if (r2 >= r0) goto L_0x00f9
            r5 = r30[r2]
            int r5 = r5 + r3
            int r3 = r3 + r4
            r30[r2] = r3
            int r3 = BUCKET_B(r2, r2)
            r3 = r31[r3]
            int r5 = r5 + r3
            int r3 = r2 + 1
            r6 = r3
        L_0x00de:
            if (r6 >= r0) goto L_0x00f6
            int r7 = BUCKET_BSTAR(r2, r6)
            r7 = r31[r7]
            int r4 = r4 + r7
            int r7 = r2 << 8
            r7 = r7 | r6
            r31[r7] = r4
            int r7 = BUCKET_B(r2, r6)
            r7 = r31[r7]
            int r5 = r5 + r7
            int r6 = r6 + 1
            goto L_0x00de
        L_0x00f6:
            r2 = r3
            r3 = r5
            goto L_0x00cc
        L_0x00f9:
            int r19 = r13 - r8
            int r2 = r8 + -2
        L_0x00fd:
            if (r2 < 0) goto L_0x0118
            int r3 = r19 + r2
            r3 = r12[r3]
            byte r4 = r11[r3]
            r4 = r4 & r9
            int r3 = r3 + r14
            byte r3 = r11[r3]
            r3 = r3 & r9
            int r3 = BUCKET_BSTAR(r4, r3)
            r4 = r31[r3]
            int r4 = r4 - r14
            r31[r3] = r4
            r12[r4] = r2
            int r2 = r2 + -1
            goto L_0x00fd
        L_0x0118:
            int r2 = r19 + r8
            int r2 = r2 - r14
            r2 = r12[r2]
            byte r3 = r11[r2]
            r3 = r3 & r9
            int r2 = r2 + r14
            byte r2 = r11[r2]
            r2 = r2 & r9
            int r2 = BUCKET_BSTAR(r3, r2)
            r3 = r31[r2]
            int r3 = r3 - r14
            r31[r2] = r3
            int r7 = r8 + -1
            r12[r3] = r7
            int r2 = r8 * 2
            int r2 = r13 - r2
            if (r2 > r0) goto L_0x013e
            r20 = r0
            r21 = r1
            r22 = r15
            goto L_0x0144
        L_0x013e:
            r20 = r2
            r22 = r8
            r21 = r12
        L_0x0144:
            r0 = r8
            r6 = r9
        L_0x0146:
            if (r0 <= 0) goto L_0x019d
            r3 = r0
            r5 = r9
        L_0x014a:
            if (r6 >= r5) goto L_0x0191
            int r0 = BUCKET_BSTAR(r6, r5)
            r23 = r31[r0]
            int r0 = r3 - r23
            if (r14 >= r0) goto L_0x017d
            r24 = 2
            r0 = r12[r23]
            if (r0 != r7) goto L_0x015f
            r25 = r14
            goto L_0x0161
        L_0x015f:
            r25 = r15
        L_0x0161:
            r0 = r29
            r1 = r19
            r2 = r23
            r4 = r21
            r26 = r5
            r5 = r22
            r27 = r6
            r6 = r20
            r28 = r7
            r7 = r24
            r15 = r8
            r8 = r25
            r9 = r13
            r0.subStringSort(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            goto L_0x0184
        L_0x017d:
            r26 = r5
            r27 = r6
            r28 = r7
            r15 = r8
        L_0x0184:
            int r5 = r26 + -1
            r8 = r15
            r3 = r23
            r6 = r27
            r7 = r28
            r9 = 255(0xff, float:3.57E-43)
            r15 = 0
            goto L_0x014a
        L_0x0191:
            r27 = r6
            r28 = r7
            r15 = r8
            int r6 = r27 + -1
            r0 = r3
            r9 = 255(0xff, float:3.57E-43)
            r15 = 0
            goto L_0x0146
        L_0x019d:
            r28 = r7
            r15 = r8
        L_0x01a0:
            if (r7 < 0) goto L_0x01d6
            r0 = r12[r7]
            if (r0 < 0) goto L_0x01bf
            r0 = r7
        L_0x01a7:
            r1 = r12[r0]
            int r8 = r15 + r1
            r12[r8] = r0
            int r0 = r0 + -1
            if (r0 < 0) goto L_0x01b5
            r1 = r12[r0]
            if (r1 >= 0) goto L_0x01a7
        L_0x01b5:
            int r1 = r0 + 1
            int r2 = r0 - r7
            r12[r1] = r2
            if (r0 > 0) goto L_0x01be
            goto L_0x01d6
        L_0x01be:
            r7 = r0
        L_0x01bf:
            r0 = r7
        L_0x01c0:
            r1 = r12[r0]
            int r1 = ~r1
            r12[r0] = r1
            int r8 = r15 + r1
            r12[r8] = r7
            int r0 = r0 + -1
            r1 = r12[r0]
            if (r1 < 0) goto L_0x01c0
            int r8 = r15 + r1
            r12[r8] = r7
            int r7 = r0 + -1
            goto L_0x01a0
        L_0x01d6:
            r10.trSort(r15, r15, r14)
            byte r0 = r11[r17]
            r1 = r0 & 255(0xff, float:3.57E-43)
            r2 = 0
            byte r2 = r11[r2]
            r3 = r2 & 255(0xff, float:3.57E-43)
            if (r1 < r3) goto L_0x01ef
            if (r0 != r2) goto L_0x01e9
            if (r16 == 0) goto L_0x01e9
            goto L_0x01ef
        L_0x01e9:
            r8 = r15
            r0 = r17
        L_0x01ec:
            r2 = 255(0xff, float:3.57E-43)
            goto L_0x020e
        L_0x01ef:
            if (r16 != 0) goto L_0x01fa
            int r8 = r15 + -1
            int r0 = r15 + r8
            r0 = r12[r0]
            r12[r0] = r17
            goto L_0x01fb
        L_0x01fa:
            r8 = r15
        L_0x01fb:
            int r0 = r17 + -1
        L_0x01fd:
            if (r0 < 0) goto L_0x01ec
            byte r1 = r11[r0]
            r2 = 255(0xff, float:3.57E-43)
            r1 = r1 & r2
            int r3 = r0 + 1
            byte r3 = r11[r3]
            r3 = r3 & r2
            if (r1 > r3) goto L_0x020e
            int r0 = r0 + -1
            goto L_0x01fd
        L_0x020e:
            if (r0 < 0) goto L_0x0238
        L_0x0210:
            int r0 = r0 + -1
            if (r0 < 0) goto L_0x021f
            byte r1 = r11[r0]
            r1 = r1 & r2
            int r3 = r0 + 1
            byte r3 = r11[r3]
            r3 = r3 & r2
            if (r1 < r3) goto L_0x021f
            goto L_0x0210
        L_0x021f:
            if (r0 < 0) goto L_0x020e
            int r8 = r8 + -1
            int r1 = r15 + r8
            r1 = r12[r1]
            r12[r1] = r0
        L_0x0229:
            int r0 = r0 + -1
            if (r0 < 0) goto L_0x020e
            byte r1 = r11[r0]
            r1 = r1 & r2
            int r3 = r0 + 1
            byte r3 = r11[r3]
            r3 = r3 & r2
            if (r1 > r3) goto L_0x020e
            goto L_0x0229
        L_0x0238:
            r9 = r2
            r7 = r28
        L_0x023b:
            if (r9 < 0) goto L_0x0286
            r0 = r2
        L_0x023e:
            if (r9 >= r0) goto L_0x0266
            int r1 = BUCKET_B(r9, r0)
            r1 = r31[r1]
            int r1 = r17 - r1
            int r3 = BUCKET_B(r9, r0)
            int r17 = r17 + 1
            r31[r3] = r17
            int r3 = BUCKET_BSTAR(r9, r0)
            r3 = r31[r3]
            r17 = r1
        L_0x0258:
            if (r3 > r7) goto L_0x0263
            r1 = r12[r7]
            r12[r17] = r1
            int r17 = r17 + -1
            int r7 = r7 + -1
            goto L_0x0258
        L_0x0263:
            int r0 = r0 + -1
            goto L_0x023e
        L_0x0266:
            int r0 = BUCKET_B(r9, r9)
            r0 = r31[r0]
            int r0 = r17 - r0
            int r1 = BUCKET_B(r9, r9)
            int r17 = r17 + 1
            r31[r1] = r17
            if (r9 >= r2) goto L_0x0281
            int r1 = r9 + 1
            int r1 = BUCKET_BSTAR(r9, r1)
            int r0 = r0 + r14
            r31[r1] = r0
        L_0x0281:
            r17 = r30[r9]
            int r9 = r9 + -1
            goto L_0x023b
        L_0x0286:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.Bzip2DivSufSort.sortTypeBstar(int[], int[]):int");
    }

    private static void ssBlockSwap(int[] iArr, int i10, int[] iArr2, int i11, int i12) {
        while (i12 > 0) {
            swapElements(iArr, i10, iArr2, i11);
            i12--;
            i10++;
            i11++;
        }
    }

    private int ssCompare(int i10, int i11, int i12) {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i13 = iArr[i10 + 1] + 2;
        int i14 = iArr[i11 + 1] + 2;
        int i15 = iArr[i10] + i12;
        int i16 = i12 + iArr[i11];
        while (i15 < i13 && i16 < i14 && bArr[i15] == bArr[i16]) {
            i15++;
            i16++;
        }
        if (i15 >= i13) {
            return i16 < i14 ? -1 : 0;
        }
        if (i16 < i14) {
            return (bArr[i15] & 255) - (bArr[i16] & 255);
        }
        return 1;
    }

    private int ssCompareLast(int i10, int i11, int i12, int i13, int i14) {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i15 = iArr[i11] + i13;
        int i16 = i13 + iArr[i12];
        int i17 = iArr[i12 + 1] + 2;
        while (i15 < i14 && i16 < i17 && bArr[i15] == bArr[i16]) {
            i15++;
            i16++;
        }
        if (i15 < i14) {
            if (i16 < i17) {
                return (bArr[i15] & 255) - (bArr[i16] & 255);
            }
            return 1;
        } else if (i16 == i17) {
            return 1;
        } else {
            int i18 = i15 % i14;
            int i19 = iArr[i10] + 2;
            while (i18 < i19 && i16 < i17 && bArr[i18] == bArr[i16]) {
                i18++;
                i16++;
            }
            if (i18 >= i19) {
                return i16 < i17 ? -1 : 0;
            }
            if (i16 < i17) {
                return (bArr[i18] & 255) - (bArr[i16] & 255);
            }
            return 1;
        }
    }

    private void ssFixdown(int i10, int i11, int i12, int i13, int i14) {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i15 = iArr[i12 + i13];
        byte b10 = bArr[iArr[i11 + i15] + i10] & 255;
        while (true) {
            int i16 = (i13 * 2) + 1;
            if (i16 >= i14) {
                break;
            }
            int i17 = i16 + 1;
            byte b11 = bArr[iArr[iArr[i12 + i16] + i11] + i10] & 255;
            byte b12 = bArr[iArr[iArr[i12 + i17] + i11] + i10] & 255;
            if (b11 < b12) {
                i16 = i17;
                b11 = b12;
            }
            if (b11 <= b10) {
                break;
            }
            iArr[i13 + i12] = iArr[i12 + i16];
            i13 = i16;
        }
        iArr[i12 + i13] = i15;
    }

    private void ssHeapSort(int i10, int i11, int i12, int i13) {
        int i14;
        int i15 = i12;
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i16 = i13 % 2;
        if (i16 == 0) {
            int i17 = i13 - 1;
            int i18 = (i17 / 2) + i15;
            int i19 = i15 + i17;
            if ((bArr[iArr[iArr[i18] + i11] + i10] & 255) < (bArr[iArr[iArr[i19] + i11] + i10] & 255)) {
                swapElements(iArr, i19, iArr, i18);
            }
            i14 = i17;
        } else {
            i14 = i13;
        }
        for (int i20 = (i14 / 2) - 1; i20 >= 0; i20--) {
            ssFixdown(i10, i11, i12, i20, i14);
        }
        if (i16 == 0) {
            swapElements(iArr, i12, iArr, i15 + i14);
            ssFixdown(i10, i11, i12, 0, i14);
        }
        for (int i21 = i14 - 1; i21 > 0; i21--) {
            int i22 = iArr[i15];
            int i23 = i15 + i21;
            iArr[i15] = iArr[i23];
            ssFixdown(i10, i11, i12, 0, i21);
            iArr[i23] = i22;
        }
    }

    private void ssInsertionSort(int i10, int i11, int i12, int i13) {
        int ssCompare;
        int[] iArr = this.SA;
        for (int i14 = i12 - 2; i11 <= i14; i14--) {
            int i15 = iArr[i14];
            int i16 = i14 + 1;
            do {
                ssCompare = ssCompare(i10 + i15, iArr[i16] + i10, i13);
                if (ssCompare <= 0) {
                    break;
                }
                do {
                    iArr[i16 - 1] = iArr[i16];
                    i16++;
                    if (i16 >= i12 || iArr[i16] >= 0) {
                    }
                    iArr[i16 - 1] = iArr[i16];
                    i16++;
                    break;
                } while (iArr[i16] >= 0);
                continue;
            } while (i12 > i16);
            if (ssCompare == 0) {
                iArr[i16] = ~iArr[i16];
            }
            iArr[i16 - 1] = i15;
        }
    }

    private static int ssLog(int i10) {
        return (65280 & i10) != 0 ? LOG_2_TABLE[(i10 >> 8) & 255] + 8 : LOG_2_TABLE[i10 & 255];
    }

    private int ssMedian3(int i10, int i11, int i12, int i13, int i14) {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        byte b10 = bArr[iArr[iArr[i12] + i11] + i10] & 255;
        byte b11 = bArr[iArr[iArr[i13] + i11] + i10] & 255;
        byte b12 = bArr[i10 + iArr[i11 + iArr[i14]]] & 255;
        if (b10 <= b11) {
            int i15 = i13;
            i13 = i12;
            i12 = i15;
            byte b13 = b11;
            b11 = b10;
            b10 = b13;
        }
        return b10 > b12 ? b11 > b12 ? i13 : i14 : i12;
    }

    private int ssMedian5(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        byte b10;
        int i17;
        int i18;
        byte b11;
        byte b12;
        int i19;
        int i20;
        byte b13;
        int i21;
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        byte b14 = bArr[iArr[iArr[i12] + i11] + i10] & 255;
        byte b15 = bArr[iArr[iArr[i13] + i11] + i10] & 255;
        byte b16 = bArr[iArr[iArr[i14] + i11] + i10] & 255;
        byte b17 = bArr[iArr[iArr[i15] + i11] + i10] & 255;
        byte b18 = bArr[iArr[iArr[i16] + i11] + i10] & 255;
        if (b15 > b16) {
            i18 = i14;
            b10 = b15;
            i17 = i13;
        } else {
            i18 = i13;
            b10 = b16;
            b16 = b15;
            i17 = i14;
        }
        if (b17 > b18) {
            b12 = b18;
            b11 = b17;
            i20 = i15;
            i19 = i16;
        } else {
            b11 = b18;
            b12 = b17;
            i19 = i15;
            i20 = i16;
        }
        if (b16 > b12) {
            int i22 = i17;
            i17 = i20;
            i20 = i22;
            byte b19 = b11;
            b11 = b10;
            b10 = b19;
        } else {
            i18 = i19;
            b16 = b12;
        }
        if (b14 > b10) {
            b13 = b14;
            i21 = i12;
        } else {
            b13 = b10;
            b10 = b14;
            i21 = i17;
            i17 = i12;
        }
        if (b10 > b16) {
            i18 = i17;
            b16 = b10;
        } else {
            i20 = i21;
            b11 = b13;
        }
        return b11 > b16 ? i18 : i20;
    }

    private void ssMerge(int i10, int i11, int i12, int i13, int[] iArr, int i14, int i15, int i16) {
        StackEntry stackEntry;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21 = i10;
        int i22 = i15;
        int i23 = i16;
        int[] iArr2 = this.SA;
        StackEntry[] stackEntryArr = new StackEntry[64];
        int i24 = i11;
        int i25 = i12;
        int i26 = i13;
        int i27 = 0;
        int i28 = 0;
        while (true) {
            int i29 = i26 - i25;
            if (i29 <= i22) {
                if (i24 >= i25 || i25 >= i26) {
                    i20 = i26;
                } else {
                    i20 = i26;
                    ssMergeBackward(i10, iArr, i14, i24, i25, i26, i16);
                }
                if ((i27 & 1) != 0) {
                    ssMergeCheckEqual(i21, i23, i24);
                }
                if ((i27 & 2) != 0) {
                    ssMergeCheckEqual(i21, i23, i20);
                }
                if (i28 != 0) {
                    i28--;
                    stackEntry = stackEntryArr[i28];
                } else {
                    return;
                }
            } else {
                int i30 = i26;
                int i31 = i25 - i24;
                if (i31 <= i22) {
                    if (i24 < i25) {
                        ssMergeForward(i10, iArr, i14, i24, i25, i30, i16);
                    }
                    if ((i27 & 1) != 0) {
                        ssMergeCheckEqual(i21, i23, i24);
                    }
                    if ((i27 & 2) != 0) {
                        ssMergeCheckEqual(i21, i23, i30);
                    }
                    if (i28 != 0) {
                        i28--;
                        stackEntry = stackEntryArr[i28];
                    } else {
                        return;
                    }
                } else {
                    int min = Math.min(i31, i29);
                    int i32 = min >> 1;
                    int i33 = 0;
                    while (min > 0) {
                        if (ssCompare(getIDX(iArr2[i25 + i33 + i32]) + i21, getIDX(iArr2[((i25 - i33) - i32) - 1]) + i21, i23) < 0) {
                            i33 += i32 + 1;
                            i32 -= (min & 1) ^ 1;
                        }
                        min = i32;
                        i32 = min >> 1;
                    }
                    if (i33 > 0) {
                        int i34 = i25 - i33;
                        ssBlockSwap(iArr2, i34, iArr2, i25, i33);
                        int i35 = i25 + i33;
                        if (i35 < i30) {
                            if (iArr2[i35] < 0) {
                                i19 = i25;
                                while (iArr2[i19 - 1] < 0) {
                                    i19--;
                                }
                                iArr2[i35] = ~iArr2[i35];
                            } else {
                                i19 = i25;
                            }
                            i17 = i25;
                            while (iArr2[i17] < 0) {
                                i17++;
                            }
                            i26 = i19;
                            i18 = 1;
                        } else {
                            i17 = i25;
                            i26 = i17;
                            i18 = 0;
                        }
                        if (i26 - i24 <= i30 - i17) {
                            stackEntryArr[i28] = new StackEntry(i17, i35, i30, (i18 & 1) | (i27 & 2));
                            i27 &= 1;
                            i25 = i34;
                            i28++;
                        } else {
                            if (i26 == i25 && i25 == i17) {
                                i18 <<= 1;
                            }
                            stackEntryArr[i28] = new StackEntry(i24, i34, i26, (i27 & 1) | (i18 & 2));
                            i27 = (i27 & 2) | (i18 & 1);
                            i25 = i35;
                            i28++;
                            i24 = i17;
                            i26 = i30;
                        }
                    } else {
                        if ((i27 & 1) != 0) {
                            ssMergeCheckEqual(i21, i23, i24);
                        }
                        ssMergeCheckEqual(i21, i23, i25);
                        if ((i27 & 2) != 0) {
                            ssMergeCheckEqual(i21, i23, i30);
                        }
                        if (i28 != 0) {
                            i28--;
                            stackEntry = stackEntryArr[i28];
                        } else {
                            return;
                        }
                    }
                }
            }
            i24 = stackEntry.f87875a;
            i25 = stackEntry.f87876b;
            i26 = stackEntry.f87877c;
            i27 = stackEntry.f87878d;
        }
    }

    private void ssMergeBackward(int i10, int[] iArr, int i11, int i12, int i13, int i14, int i15) {
        boolean z10;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int[] iArr2 = iArr;
        int i25 = i11;
        int i26 = i12;
        int i27 = i13;
        int[] iArr3 = this.SA;
        int i28 = i14 - i27;
        ssBlockSwap(iArr2, i25, iArr3, i27, i28);
        int i29 = (i25 + i28) - 1;
        int i30 = iArr2[i29];
        if (i30 < 0) {
            i16 = i10 + (~i30);
            z10 = true;
        } else {
            i16 = i10 + i30;
            z10 = false;
        }
        int i31 = i27 - 1;
        int i32 = iArr3[i31];
        if (i32 < 0) {
            z10 |= true;
            i32 = ~i32;
        }
        int i33 = i10 + i32;
        int i34 = i14 - 1;
        int i35 = iArr3[i34];
        int i36 = i15;
        while (true) {
            int ssCompare = ssCompare(i16, i33, i36);
            if (ssCompare > 0) {
                if (z10 && true) {
                    while (true) {
                        i23 = i34 - 1;
                        iArr3[i34] = iArr2[i29];
                        i24 = i29 - 1;
                        iArr2[i29] = iArr3[i23];
                        if (iArr2[i24] >= 0) {
                            break;
                        }
                        i29 = i24;
                        i34 = i23;
                    }
                    z10 = !z10;
                    i29 = i24;
                    i34 = i23;
                }
                int i37 = i34 - 1;
                iArr3[i34] = iArr2[i29];
                if (i29 <= i25) {
                    iArr2[i29] = i35;
                    return;
                }
                int i38 = i29 - 1;
                iArr2[i29] = iArr3[i37];
                int i39 = iArr2[i38];
                if (i39 < 0) {
                    z10 |= true;
                    i39 = ~i39;
                }
                int i40 = i10 + i39;
                i29 = i38;
                i34 = i37;
                i16 = i40;
            } else if (ssCompare < 0) {
                if (z10 && true) {
                    while (true) {
                        i21 = i34 - 1;
                        iArr3[i34] = iArr3[i31];
                        i22 = i31 - 1;
                        iArr3[i31] = iArr3[i21];
                        if (iArr3[i22] >= 0) {
                            break;
                        }
                        i31 = i22;
                        i34 = i21;
                    }
                    z10 ^= true;
                    i31 = i22;
                    i34 = i21;
                }
                int i41 = i34 - 1;
                iArr3[i34] = iArr3[i31];
                int i42 = i31 - 1;
                iArr3[i31] = iArr3[i41];
                if (i42 < i26) {
                    while (i25 < i29) {
                        int i43 = i41 - 1;
                        iArr3[i41] = iArr2[i29];
                        iArr2[i29] = iArr3[i43];
                        i41 = i43;
                        i29--;
                    }
                    iArr3[i41] = iArr2[i29];
                    iArr2[i29] = i35;
                    return;
                }
                int i44 = iArr3[i42];
                if (i44 < 0) {
                    z10 |= true;
                    i44 = ~i44;
                }
                int i45 = i41;
                i33 = i10 + i44;
                i31 = i42;
                i34 = i45;
            } else {
                if (z10 && true) {
                    while (true) {
                        i19 = i34 - 1;
                        iArr3[i34] = iArr2[i29];
                        i20 = i29 - 1;
                        iArr2[i29] = iArr3[i19];
                        if (iArr2[i20] >= 0) {
                            break;
                        }
                        i29 = i20;
                        i34 = i19;
                    }
                    z10 = !z10;
                    i29 = i20;
                    i34 = i19;
                }
                int i46 = i34 - 1;
                iArr3[i34] = ~iArr2[i29];
                if (i29 <= i25) {
                    iArr2[i29] = i35;
                    return;
                }
                int i47 = i29 - 1;
                iArr2[i29] = iArr3[i46];
                if (z10 && true) {
                    while (true) {
                        i17 = i46 - 1;
                        iArr3[i46] = iArr3[i31];
                        i18 = i31 - 1;
                        iArr3[i31] = iArr3[i17];
                        if (iArr3[i18] >= 0) {
                            break;
                        }
                        i31 = i18;
                        i46 = i17;
                    }
                    z10 ^= true;
                    i31 = i18;
                    i46 = i17;
                }
                int i48 = i46 - 1;
                iArr3[i46] = iArr3[i31];
                int i49 = i31 - 1;
                iArr3[i31] = iArr3[i48];
                if (i49 < i26) {
                    while (i25 < i47) {
                        int i50 = i48 - 1;
                        iArr3[i48] = iArr2[i47];
                        iArr2[i47] = iArr3[i50];
                        i48 = i50;
                        i47--;
                    }
                    iArr3[i48] = iArr2[i47];
                    iArr2[i47] = i35;
                    return;
                }
                int i51 = iArr2[i47];
                if (i51 < 0) {
                    z10 |= true;
                    i51 = ~i51;
                }
                int i52 = i10 + i51;
                int i53 = iArr3[i49];
                if (i53 < 0) {
                    z10 |= true;
                    i53 = ~i53;
                }
                i33 = i10 + i53;
                int i54 = i49;
                i16 = i52;
                i31 = i54;
                int i55 = i48;
                i29 = i47;
                i34 = i55;
            }
        }
    }

    private void ssMergeCheckEqual(int i10, int i11, int i12) {
        int[] iArr = this.SA;
        if (iArr[i12] >= 0 && ssCompare(getIDX(iArr[i12 - 1]) + i10, i10 + iArr[i12], i11) == 0) {
            iArr[i12] = ~iArr[i12];
        }
    }

    private void ssMergeForward(int i10, int[] iArr, int i11, int i12, int i13, int i14, int i15) {
        int i16;
        int[] iArr2 = this.SA;
        int i17 = i13 - i12;
        int i18 = (i11 + i17) - 1;
        ssBlockSwap(iArr, i11, iArr2, i12, i17);
        int i19 = iArr2[i12];
        while (true) {
            int ssCompare = ssCompare(iArr[i11] + i10, iArr2[i13] + i10, i15);
            if (ssCompare < 0) {
                while (true) {
                    i16 = i12 + 1;
                    iArr2[i12] = iArr[i11];
                    if (i18 <= i11) {
                        iArr[i11] = i19;
                        return;
                    }
                    int i20 = i11 + 1;
                    iArr[i11] = iArr2[i16];
                    if (iArr[i20] >= 0) {
                        i11 = i20;
                        break;
                    } else {
                        i11 = i20;
                        i12 = i16;
                    }
                }
            } else if (ssCompare > 0) {
                while (true) {
                    i16 = i12 + 1;
                    iArr2[i12] = iArr2[i13];
                    int i21 = i13 + 1;
                    iArr2[i13] = iArr2[i16];
                    if (i14 <= i21) {
                        while (i11 < i18) {
                            int i22 = i16 + 1;
                            iArr2[i16] = iArr[i11];
                            iArr[i11] = iArr2[i22];
                            i16 = i22;
                            i11++;
                        }
                        iArr2[i16] = iArr[i11];
                        iArr[i11] = i19;
                        return;
                    } else if (iArr2[i21] >= 0) {
                        i13 = i21;
                        break;
                    } else {
                        i13 = i21;
                        i12 = i16;
                    }
                }
            } else {
                iArr2[i13] = ~iArr2[i13];
                while (true) {
                    int i23 = i12 + 1;
                    iArr2[i12] = iArr[i11];
                    if (i18 <= i11) {
                        iArr[i11] = i19;
                        return;
                    }
                    int i24 = i11 + 1;
                    iArr[i11] = iArr2[i23];
                    if (iArr[i24] >= 0) {
                        while (true) {
                            int i25 = i23 + 1;
                            iArr2[i23] = iArr2[i13];
                            int i26 = i13 + 1;
                            iArr2[i13] = iArr2[i25];
                            if (i14 <= i26) {
                                while (i24 < i18) {
                                    int i27 = i25 + 1;
                                    iArr2[i25] = iArr[i24];
                                    iArr[i24] = iArr2[i27];
                                    i24++;
                                    i25 = i27;
                                }
                                iArr2[i25] = iArr[i24];
                                iArr[i24] = i19;
                                return;
                            } else if (iArr2[i26] >= 0) {
                                i13 = i26;
                                int i28 = i24;
                                i12 = i25;
                                i11 = i28;
                                break;
                            } else {
                                i13 = i26;
                                i23 = i25;
                            }
                        }
                    } else {
                        i11 = i24;
                        i12 = i23;
                    }
                }
            }
            i12 = i16;
        }
    }

    private void ssMultiKeyIntroSort(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        byte b10;
        int i16;
        StackEntry stackEntry;
        int i17;
        int i18;
        int i19;
        int i20;
        Bzip2DivSufSort bzip2DivSufSort = this;
        int i21 = i10;
        int[] iArr = bzip2DivSufSort.SA;
        byte[] bArr = bzip2DivSufSort.T;
        StackEntry[] stackEntryArr = new StackEntry[64];
        int i22 = i13;
        int ssLog = ssLog(i12 - i11);
        int i23 = 0;
        byte b11 = 0;
        int i24 = i11;
        int i25 = i12;
        while (true) {
            int i26 = i25 - i24;
            if (i26 <= 8) {
                if (1 < i26) {
                    bzip2DivSufSort.ssInsertionSort(i21, i24, i25, i22);
                }
                if (i23 != 0) {
                    i23--;
                    StackEntry stackEntry2 = stackEntryArr[i23];
                    int i27 = stackEntry2.f87875a;
                    int i28 = stackEntry2.f87876b;
                    int i29 = stackEntry2.f87877c;
                    ssLog = stackEntry2.f87878d;
                    i24 = i27;
                    i25 = i28;
                    i22 = i29;
                } else {
                    return;
                }
            } else {
                int i30 = ssLog - 1;
                if (ssLog == 0) {
                    bzip2DivSufSort.ssHeapSort(i22, i21, i24, i26);
                }
                int i31 = -1;
                if (i30 < 0) {
                    byte b12 = bArr[iArr[iArr[i24] + i21] + i22] & 255;
                    byte b13 = b11;
                    int i32 = i24;
                    i24++;
                    byte b14 = b13;
                    while (i24 < i25) {
                        b14 = bArr[iArr[iArr[i24] + i21] + i22] & 255;
                        if (b14 != b12) {
                            if (1 < i24 - i32) {
                                break;
                            }
                            i32 = i24;
                            b12 = b14;
                        }
                        i24++;
                    }
                    if ((bArr[(iArr[iArr[i32] + i21] + i22) - 1] & 255) < b12) {
                        i32 = bzip2DivSufSort.ssSubstringPartition(i21, i32, i24, i22);
                    }
                    int i33 = i24 - i32;
                    int i34 = i25 - i24;
                    if (i33 <= i34) {
                        if (1 < i33) {
                            i20 = i23 + 1;
                            stackEntryArr[i23] = new StackEntry(i24, i25, i22, -1);
                            i22++;
                            i31 = ssLog(i33);
                            i25 = i24;
                            i24 = i32;
                        }
                        b11 = b14;
                    } else if (1 < i34) {
                        i20 = i23 + 1;
                        stackEntryArr[i23] = new StackEntry(i32, i24, i22 + 1, ssLog(i33));
                    } else {
                        i22++;
                        i31 = ssLog(i33);
                        i25 = i24;
                        i24 = i32;
                        b11 = b14;
                    }
                    b11 = b14;
                    i23 = i20;
                } else {
                    int ssPivot = bzip2DivSufSort.ssPivot(i22, i21, i24, i25);
                    byte b15 = bArr[iArr[iArr[ssPivot] + i21] + i22] & 255;
                    swapElements(iArr, i24, iArr, ssPivot);
                    int i35 = i24 + 1;
                    while (i35 < i25) {
                        b11 = bArr[iArr[iArr[i35] + i21] + i22] & 255;
                        if (b11 != b15) {
                            break;
                        }
                        i35++;
                    }
                    if (i35 < i25 && b11 < b15) {
                        i14 = i35;
                        while (true) {
                            i35++;
                            if (i35 >= i25 || (b11 = bArr[iArr[iArr[i35] + i21] + i22] & 255) > b15) {
                                break;
                            } else if (b11 == b15) {
                                swapElements(iArr, i35, iArr, i14);
                                i14++;
                            }
                        }
                    } else {
                        i14 = i35;
                    }
                    int i36 = i25 - 1;
                    while (i35 < i36) {
                        b11 = bArr[iArr[iArr[i36] + i21] + i22] & 255;
                        if (b11 != b15) {
                            break;
                        }
                        i36--;
                    }
                    if (i35 < i36 && b11 > b15) {
                        byte b16 = b11;
                        int i37 = i36;
                        while (true) {
                            i36 += i31;
                            if (i35 >= i36) {
                                i15 = i37;
                                b11 = b16;
                                break;
                            }
                            byte b17 = bArr[i22 + iArr[i21 + iArr[i36]]] & 255;
                            if (b17 < b15) {
                                int i38 = i37;
                                b11 = b17;
                                i15 = i38;
                                break;
                            }
                            if (b17 == b15) {
                                swapElements(iArr, i36, iArr, i37);
                                i37--;
                            }
                            b16 = b17;
                            i31 = -1;
                        }
                    } else {
                        i15 = i36;
                    }
                    while (i35 < i36) {
                        swapElements(iArr, i35, iArr, i36);
                        while (true) {
                            i35++;
                            if (i35 < i36 && (b11 = bArr[iArr[iArr[i35] + i21] + i22] & 255) <= b15) {
                                if (b11 == b15) {
                                    swapElements(iArr, i35, iArr, i14);
                                    i14++;
                                }
                            }
                        }
                        while (true) {
                            i36--;
                            if (i35 < i36 && (b11 = bArr[iArr[iArr[i36] + i21] + i22] & 255) >= b15) {
                                if (b11 == b15) {
                                    swapElements(iArr, i36, iArr, i15);
                                    i15--;
                                }
                            }
                        }
                    }
                    if (i14 <= i15) {
                        int i39 = i35 - 1;
                        b10 = b11;
                        int i40 = i14 - i24;
                        int i41 = i35 - i14;
                        if (i40 > i41) {
                            i40 = i41;
                        }
                        int i42 = i30;
                        int i43 = i24;
                        int i44 = i35;
                        int i45 = i35 - i40;
                        while (i40 > 0) {
                            swapElements(iArr, i43, iArr, i45);
                            i40--;
                            i43++;
                            i45++;
                        }
                        int i46 = i15 - i39;
                        int i47 = (i25 - i15) - 1;
                        if (i46 <= i47) {
                            i47 = i46;
                        }
                        int i48 = i25 - i47;
                        int i49 = i44;
                        while (i47 > 0) {
                            swapElements(iArr, i49, iArr, i48);
                            i47--;
                            i49++;
                            i48++;
                        }
                        int i50 = i24 + i41;
                        int i51 = i25 - i46;
                        int ssSubstringPartition = b15 <= (bArr[(iArr[iArr[i50] + i21] + i22) + -1] & 255) ? i50 : bzip2DivSufSort.ssSubstringPartition(i21, i50, i51, i22);
                        int i52 = i50 - i24;
                        int i53 = i25 - i51;
                        if (i52 <= i53) {
                            int i54 = i51 - ssSubstringPartition;
                            if (i53 <= i54) {
                                int i55 = i23 + 1;
                                stackEntryArr[i23] = new StackEntry(ssSubstringPartition, i51, i22 + 1, ssLog(i54));
                                i23 = i55 + 1;
                                i19 = i42;
                                stackEntryArr[i55] = new StackEntry(i51, i25, i22, i19);
                            } else {
                                i19 = i42;
                                if (i52 <= i54) {
                                    int i56 = i23 + 1;
                                    stackEntryArr[i23] = new StackEntry(i51, i25, i22, i19);
                                    i23 = i56 + 1;
                                    stackEntryArr[i56] = new StackEntry(ssSubstringPartition, i51, i22 + 1, ssLog(i54));
                                } else {
                                    int i57 = i23 + 1;
                                    stackEntryArr[i23] = new StackEntry(i51, i25, i22, i19);
                                    i17 = i57 + 1;
                                    stackEntryArr[i57] = new StackEntry(i24, i50, i22, i19);
                                    i22++;
                                    ssLog = ssLog(i54);
                                }
                            }
                            b11 = b10;
                            i25 = i50;
                            ssLog = i19;
                        } else {
                            int i58 = i42;
                            int i59 = i51 - ssSubstringPartition;
                            if (i52 <= i59) {
                                int i60 = i23 + 1;
                                stackEntryArr[i23] = new StackEntry(ssSubstringPartition, i51, i22 + 1, ssLog(i59));
                                i18 = i60 + 1;
                                stackEntryArr[i60] = new StackEntry(i24, i50, i22, i58);
                            } else {
                                int i61 = i23 + 1;
                                if (i53 <= i59) {
                                    stackEntryArr[i23] = stackEntry;
                                    i18 = i61 + 1;
                                    stackEntryArr[i61] = new StackEntry(ssSubstringPartition, i51, i22 + 1, ssLog(i59));
                                } else {
                                    stackEntry = new StackEntry(i24, i50, i22, i58);
                                    stackEntryArr[i23] = stackEntry;
                                    i17 = i61 + 1;
                                    stackEntryArr[i61] = new StackEntry(i51, i25, i22, i58);
                                    i22++;
                                    ssLog = ssLog(i59);
                                    bzip2DivSufSort = this;
                                }
                            }
                            bzip2DivSufSort = this;
                            i24 = i51;
                            ssLog = i58;
                        }
                        i25 = i51;
                        i24 = ssSubstringPartition;
                    } else {
                        b10 = b11;
                        int i62 = i30 + 1;
                        if ((bArr[(iArr[iArr[i24] + i21] + i22) - 1] & 255) < b15) {
                            bzip2DivSufSort = this;
                            i24 = bzip2DivSufSort.ssSubstringPartition(i21, i24, i25, i22);
                            i16 = ssLog(i25 - i24);
                        } else {
                            bzip2DivSufSort = this;
                            i16 = i62;
                        }
                        i22++;
                    }
                    b11 = b10;
                }
            }
        }
    }

    private int ssPivot(int i10, int i11, int i12, int i13) {
        int i14 = i13 - i12;
        int i15 = i12 + (i14 / 2);
        if (i14 > 512) {
            int i16 = i14 >> 3;
            int i17 = i16 << 1;
            int i18 = i10;
            int i19 = i13 - 1;
            return ssMedian3(i10, i11, ssMedian3(i18, i11, i12, i12 + i16, i12 + i17), ssMedian3(i10, i11, i15 - i16, i15, i15 + i16), ssMedian3(i18, i11, i19 - i17, i19 - i16, i19));
        } else if (i14 <= 32) {
            return ssMedian3(i10, i11, i12, i15, i13 - 1);
        } else {
            int i20 = i14 >> 2;
            int i21 = i13 - 1;
            return ssMedian5(i10, i11, i12, i12 + i20, i15, i21 - i20, i21);
        }
    }

    private int ssSubstringPartition(int i10, int i11, int i12, int i13) {
        int i14;
        int[] iArr = this.SA;
        int i15 = i11 - 1;
        while (true) {
            i15++;
            if (i15 < i12) {
                int i16 = iArr[i15];
                if (iArr[i10 + i16] + i13 >= iArr[i10 + i16 + 1] + 1) {
                    iArr[i15] = ~i16;
                }
            }
            do {
                i12--;
                if (i15 >= i12) {
                    break;
                }
                i14 = iArr[i12];
            } while (iArr[i10 + i14] + i13 < iArr[i14 + i10 + 1] + 1);
            if (i12 <= i15) {
                break;
            }
            int i17 = ~iArr[i12];
            iArr[i12] = iArr[i15];
            iArr[i15] = i17;
        }
        if (i11 < i15) {
            iArr[i11] = ~iArr[i11];
        }
        return i15;
    }

    private void subStringSort(int i10, int i11, int i12, int[] iArr, int i13, int i14, int i15, boolean z10, int i16) {
        int i17;
        int[] iArr2;
        int i18;
        int i19 = i10;
        int i20 = i12;
        int i21 = i15;
        int[] iArr3 = this.SA;
        int i22 = z10 ? i11 + 1 : i11;
        int i23 = 0;
        int i24 = i22;
        while (true) {
            int i25 = i24 + 1024;
            if (i25 >= i20) {
                break;
            }
            ssMultiKeyIntroSort(i19, i24, i25, i21);
            int i26 = i20 - i25;
            int i27 = i14;
            if (i26 <= i27) {
                iArr2 = iArr;
                i17 = i13;
                i18 = i27;
            } else {
                i18 = i26;
                i17 = i25;
                iArr2 = iArr3;
            }
            int i28 = i24;
            int i29 = 1024;
            int i30 = i23;
            while ((i30 & 1) != 0) {
                int i31 = i28 - i29;
                ssMerge(i10, i31, i28, i28 + i29, iArr2, i17, i18, i15);
                i29 <<= 1;
                i30 >>>= 1;
                int i32 = i14;
                i28 = i31;
                i25 = i25;
            }
            i23++;
            i24 = i25;
        }
        ssMultiKeyIntroSort(i19, i24, i20, i21);
        int i33 = i24;
        int i34 = 1024;
        for (int i35 = i23; i35 != 0; i35 >>= 1) {
            if ((i35 & 1) != 0) {
                int i36 = i33 - i34;
                ssMerge(i10, i36, i33, i12, iArr, i13, i14, i15);
                i33 = i36;
            }
            i34 <<= 1;
        }
        if (z10) {
            int i37 = iArr3[i22 - 1];
            int i38 = 1;
            while (i22 < i20) {
                int i39 = iArr3[i22];
                if (i39 >= 0 && (i38 = ssCompareLast(i10, i19 + i37, i19 + i39, i15, i16)) <= 0) {
                    break;
                }
                iArr3[i22 - 1] = iArr3[i22];
                i22++;
            }
            if (i38 == 0) {
                iArr3[i22] = ~iArr3[i22];
            }
            iArr3[i22 - 1] = i37;
        }
    }

    private static void swapElements(int[] iArr, int i10, int[] iArr2, int i11) {
        int i12 = iArr[i10];
        iArr[i10] = iArr2[i11];
        iArr2[i11] = i12;
    }

    private void trCopy(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        int[] iArr = this.SA;
        int i17 = i14 - 1;
        int i18 = i13 - 1;
        while (i12 <= i18) {
            int i19 = iArr[i12] - i16;
            if (i19 < 0) {
                i19 += i11 - i10;
            }
            int i20 = i10 + i19;
            if (iArr[i20] == i17) {
                i18++;
                iArr[i18] = i19;
                iArr[i20] = i18;
            }
            i12++;
        }
        int i21 = i15 - 1;
        int i22 = i18 + 1;
        while (i22 < i14) {
            int i23 = iArr[i21] - i16;
            if (i23 < 0) {
                i23 += i11 - i10;
            }
            int i24 = i10 + i23;
            if (iArr[i24] == i17) {
                i14--;
                iArr[i14] = i23;
                iArr[i24] = i14;
            }
            i21--;
        }
    }

    private void trFixdown(int i10, int i11, int i12, int i13, int i14, int i15) {
        int[] iArr = this.SA;
        int i16 = iArr[i13 + i14];
        int trGetC = trGetC(i10, i11, i12, i16);
        while (true) {
            int i17 = (i14 * 2) + 1;
            if (i17 >= i15) {
                break;
            }
            int i18 = i17 + 1;
            int trGetC2 = trGetC(i10, i11, i12, iArr[i13 + i17]);
            int trGetC3 = trGetC(i10, i11, i12, iArr[i13 + i18]);
            if (trGetC2 < trGetC3) {
                i17 = i18;
                trGetC2 = trGetC3;
            }
            if (trGetC2 <= trGetC) {
                break;
            }
            iArr[i14 + i13] = iArr[i13 + i17];
            i14 = i17;
        }
        iArr[i13 + i14] = i16;
    }

    private int trGetC(int i10, int i11, int i12, int i13) {
        int i14 = i11 + i13;
        return i14 < i12 ? this.SA[i14] : this.SA[i10 + (((i11 - i10) + i13) % (i12 - i10))];
    }

    private void trHeapSort(int i10, int i11, int i12, int i13, int i14) {
        int i15;
        int i16 = i10;
        int i17 = i11;
        int i18 = i12;
        int i19 = i13;
        int[] iArr = this.SA;
        int i20 = i14 % 2;
        if (i20 == 0) {
            int i21 = i14 - 1;
            int i22 = (i21 / 2) + i19;
            int i23 = i19 + i21;
            if (trGetC(i16, i17, i18, iArr[i22]) < trGetC(i16, i17, i18, iArr[i23])) {
                swapElements(iArr, i23, iArr, i22);
            }
            i15 = i21;
        } else {
            i15 = i14;
        }
        for (int i24 = (i15 / 2) - 1; i24 >= 0; i24--) {
            trFixdown(i10, i11, i12, i13, i24, i15);
        }
        if (i20 == 0) {
            swapElements(iArr, i19, iArr, i19 + i15);
            trFixdown(i10, i11, i12, i13, 0, i15);
        }
        for (int i25 = i15 - 1; i25 > 0; i25--) {
            int i26 = iArr[i19];
            int i27 = i19 + i25;
            iArr[i19] = iArr[i27];
            trFixdown(i10, i11, i12, i13, 0, i25);
            iArr[i27] = i26;
        }
    }

    private void trInsertionSort(int i10, int i11, int i12, int i13, int i14) {
        int trGetC;
        int[] iArr = this.SA;
        for (int i15 = i13 + 1; i15 < i14; i15++) {
            int i16 = iArr[i15];
            int i17 = i15 - 1;
            do {
                trGetC = trGetC(i10, i11, i12, i16) - trGetC(i10, i11, i12, iArr[i17]);
                if (trGetC >= 0) {
                    break;
                }
                do {
                    iArr[i17 + 1] = iArr[i17];
                    i17--;
                    if (i13 > i17 || iArr[i17] >= 0) {
                    }
                    iArr[i17 + 1] = iArr[i17];
                    i17--;
                    break;
                } while (iArr[i17] >= 0);
                continue;
            } while (i17 >= i13);
            if (trGetC == 0) {
                iArr[i17] = ~iArr[i17];
            }
            iArr[i17 + 1] = i16;
        }
    }

    private void trIntroSort(int i10, int i11, int i12, int i13, int i14, TRBudget tRBudget, int i15) {
        int i16;
        int i17;
        Bzip2DivSufSort bzip2DivSufSort;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int[] iArr;
        Bzip2DivSufSort bzip2DivSufSort2;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        Bzip2DivSufSort bzip2DivSufSort3;
        int i32;
        int i33;
        int i34;
        Bzip2DivSufSort bzip2DivSufSort4;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        StackEntry stackEntry;
        int i40;
        int i41;
        StackEntry stackEntry2;
        int i42;
        int i43;
        Bzip2DivSufSort bzip2DivSufSort5 = this;
        int i44 = i10;
        int i45 = i12;
        TRBudget tRBudget2 = tRBudget;
        int i46 = i15;
        int[] iArr2 = bzip2DivSufSort5.SA;
        StackEntry[] stackEntryArr = new StackEntry[64];
        int trLog = trLog(i14 - i13);
        int i47 = i11;
        int i48 = i13;
        int i49 = i14;
        int i50 = 0;
        int i51 = 0;
        while (true) {
            if (trLog >= 0) {
                i17 = i50;
                int i52 = i48;
                i16 = 0;
                int i53 = i49;
                int i54 = i53 - i52;
                if (i54 > 8) {
                    int i55 = trLog - 1;
                    if (trLog != 0) {
                        int i56 = i52;
                        bzip2DivSufSort = this;
                        int i57 = i56;
                        int i58 = i55;
                        int i59 = i12;
                        int i60 = i54;
                        i21 = i57;
                        swapElements(iArr2, i21, iArr2, trPivot(i10, i47, i12, i57, i53));
                        int trGetC = bzip2DivSufSort.trGetC(i44, i47, i59, iArr2[i21]);
                        int i61 = i21 + 1;
                        while (true) {
                            if (i61 < i53) {
                                i22 = bzip2DivSufSort.trGetC(i44, i47, i59, iArr2[i61]);
                                if (i22 != trGetC) {
                                    break;
                                }
                                i61++;
                                i51 = i22;
                            } else {
                                i22 = i51;
                                break;
                            }
                        }
                        if (i61 < i53 && i22 < trGetC) {
                            i23 = i22;
                            int i62 = 1;
                            i24 = i61;
                            while (true) {
                                i61 += i62;
                                if (i61 >= i53 || (i23 = bzip2DivSufSort.trGetC(i44, i47, i59, iArr2[i61])) > trGetC) {
                                    break;
                                }
                                if (i23 == trGetC) {
                                    swapElements(iArr2, i61, iArr2, i24);
                                    i24++;
                                }
                                i62 = 1;
                            }
                        } else {
                            i23 = i22;
                            i24 = i61;
                        }
                        int i63 = i53 - 1;
                        while (i61 < i63) {
                            i23 = bzip2DivSufSort.trGetC(i44, i47, i59, iArr2[i63]);
                            if (i23 != trGetC) {
                                break;
                            }
                            i63--;
                        }
                        if (i61 >= i63 || i23 <= trGetC) {
                            i26 = i24;
                            i51 = i23;
                            i25 = i63;
                        } else {
                            int i64 = i24;
                            int i65 = i63;
                            while (true) {
                                i63--;
                                if (i61 >= i63 || (i23 = bzip2DivSufSort.trGetC(i44, i47, i59, iArr2[i63])) < trGetC) {
                                    i51 = i23;
                                    i25 = i65;
                                    i26 = i64;
                                } else if (i23 == trGetC) {
                                    swapElements(iArr2, i63, iArr2, i65);
                                    i65--;
                                }
                            }
                            i51 = i23;
                            i25 = i65;
                            i26 = i64;
                        }
                        while (i61 < i63) {
                            swapElements(iArr2, i61, iArr2, i63);
                            while (true) {
                                i61++;
                                int i66 = i63;
                                if (i61 < i63) {
                                    int trGetC2 = bzip2DivSufSort.trGetC(i44, i47, i59, iArr2[i61]);
                                    if (trGetC2 > trGetC) {
                                        i51 = trGetC2;
                                        i63 = i66;
                                        break;
                                    }
                                    if (trGetC2 == trGetC) {
                                        swapElements(iArr2, i61, iArr2, i26);
                                        i26++;
                                    }
                                    i51 = trGetC2;
                                    i63 = i66;
                                } else {
                                    break;
                                }
                            }
                            while (true) {
                                i63--;
                                int i67 = i61;
                                if (i61 < i63) {
                                    int trGetC3 = bzip2DivSufSort.trGetC(i44, i47, i59, iArr2[i63]);
                                    if (trGetC3 < trGetC) {
                                        i51 = trGetC3;
                                        i61 = i67;
                                        break;
                                    }
                                    if (trGetC3 == trGetC) {
                                        swapElements(iArr2, i63, iArr2, i25);
                                        i25--;
                                    }
                                    i51 = trGetC3;
                                    i61 = i67;
                                } else {
                                    break;
                                }
                            }
                        }
                        if (i26 <= i25) {
                            int i68 = i61 - 1;
                            int i69 = i26 - i21;
                            int i70 = i61 - i26;
                            if (i69 > i70) {
                                i69 = i70;
                            }
                            int i71 = i61;
                            int i72 = i61 - i69;
                            int i73 = i69;
                            int i74 = i21;
                            while (i73 > 0) {
                                swapElements(iArr2, i74, iArr2, i72);
                                i73--;
                                i74++;
                                i72++;
                            }
                            int i75 = i25 - i68;
                            int i76 = (i53 - i25) - 1;
                            if (i75 <= i76) {
                                i76 = i75;
                            }
                            int i77 = i76;
                            int i78 = i53 - i76;
                            int i79 = i71;
                            while (i77 > 0) {
                                swapElements(iArr2, i79, iArr2, i78);
                                i77--;
                                i79++;
                                i78++;
                            }
                            int i80 = i21 + i70;
                            int i81 = i53 - i75;
                            trLog = iArr2[iArr2[i80] + i44] != trGetC ? trLog(i81 - i80) : -1;
                            int i82 = i80 - 1;
                            for (int i83 = i21; i83 < i80; i83++) {
                                iArr2[iArr2[i83] + i44] = i82;
                            }
                            if (i81 < i53) {
                                int i84 = i81 - 1;
                                for (int i85 = i80; i85 < i81; i85++) {
                                    iArr2[iArr2[i85] + i44] = i84;
                                }
                            }
                            int i86 = i80 - i21;
                            int i87 = i53 - i81;
                            if (i86 <= i87) {
                                int i88 = i81 - i80;
                                iArr = iArr2;
                                if (i87 > i88) {
                                    i32 = i58;
                                    if (i86 > i88) {
                                        i39 = i17 + 1;
                                        if (1 < i88) {
                                            stackEntryArr[i17] = new StackEntry(i47, i81, i53, i32);
                                            stackEntryArr[i39] = new StackEntry(i47, i21, i80, i32);
                                            i36 = i47 + 1;
                                            i30 = i39 + 1;
                                        } else {
                                            stackEntryArr[i17] = new StackEntry(i47, i81, i53, i32);
                                        }
                                    } else if (1 < i86) {
                                        int i89 = i17 + 1;
                                        stackEntryArr[i17] = new StackEntry(i47, i81, i53, i32);
                                        stackEntryArr[i89] = new StackEntry(i47 + 1, i80, i81, trLog);
                                        i37 = i21;
                                        i39 = i89 + 1;
                                        bzip2DivSufSort5 = bzip2DivSufSort;
                                        i38 = i32;
                                        iArr2 = iArr;
                                        int i90 = i12;
                                    } else if (1 < i88) {
                                        i30 = i17 + 1;
                                        stackEntryArr[i17] = new StackEntry(i47, i81, i53, i32);
                                        i36 = i47 + 1;
                                    } else {
                                        i34 = i53;
                                        bzip2DivSufSort4 = bzip2DivSufSort;
                                        i35 = i32;
                                        i33 = i17;
                                        iArr2 = iArr;
                                        int i91 = i12;
                                        i48 = i81;
                                    }
                                    i31 = i80;
                                    bzip2DivSufSort3 = bzip2DivSufSort;
                                    iArr2 = iArr;
                                    int i92 = i12;
                                    i49 = i81;
                                } else if (1 < i86) {
                                    int i93 = i17 + 1;
                                    stackEntryArr[i17] = new StackEntry(i47 + 1, i80, i81, trLog);
                                    i32 = i58;
                                    stackEntryArr[i93] = new StackEntry(i47, i81, i53, i32);
                                    i39 = i93 + 1;
                                } else {
                                    i32 = i58;
                                    if (1 < i87) {
                                        i33 = i17 + 1;
                                        stackEntryArr[i17] = new StackEntry(i47 + 1, i80, i81, trLog);
                                        i34 = i53;
                                        bzip2DivSufSort4 = bzip2DivSufSort;
                                        i35 = i32;
                                        iArr2 = iArr;
                                        int i912 = i12;
                                        i48 = i81;
                                    } else if (1 < i88) {
                                        i47++;
                                        i31 = i80;
                                        bzip2DivSufSort3 = bzip2DivSufSort;
                                        i30 = i17;
                                        iArr2 = iArr;
                                        int i922 = i12;
                                        i49 = i81;
                                    } else if (i17 != 0) {
                                        i39 = i17 - 1;
                                        StackEntry stackEntry3 = stackEntryArr[i39];
                                        i47 = stackEntry3.f87875a;
                                        i37 = stackEntry3.f87876b;
                                        i80 = stackEntry3.f87877c;
                                        i38 = stackEntry3.f87878d;
                                        bzip2DivSufSort5 = bzip2DivSufSort;
                                        iArr2 = iArr;
                                        int i902 = i12;
                                    } else {
                                        return;
                                    }
                                }
                            } else {
                                iArr = iArr2;
                                i32 = i58;
                                int i94 = i81 - i80;
                                if (i86 <= i94) {
                                    if (1 < i87) {
                                        int i95 = i17 + 1;
                                        stackEntryArr[i17] = new StackEntry(i47 + 1, i80, i81, trLog);
                                        stackEntryArr[i95] = new StackEntry(i47, i21, i80, i32);
                                        i44 = i10;
                                        i33 = i95 + 1;
                                    } else if (1 < i86) {
                                        i39 = i17 + 1;
                                        stackEntryArr[i17] = new StackEntry(i47 + 1, i80, i81, trLog);
                                        i44 = i10;
                                    } else if (1 < i94) {
                                        i47++;
                                        i44 = i10;
                                        i31 = i80;
                                        bzip2DivSufSort3 = bzip2DivSufSort;
                                        i30 = i17;
                                        iArr2 = iArr;
                                        int i9222 = i12;
                                        i49 = i81;
                                    } else {
                                        i28 = i17 + 1;
                                        stackEntryArr[i17] = new StackEntry(i47, i21, i53, i32);
                                        i44 = i10;
                                        i27 = i53;
                                        bzip2DivSufSort2 = bzip2DivSufSort;
                                        i29 = i32;
                                    }
                                } else if (i87 > i94) {
                                    i33 = i17 + 1;
                                    if (1 < i94) {
                                        stackEntryArr[i17] = new StackEntry(i47, i21, i80, i32);
                                        stackEntryArr[i33] = new StackEntry(i47, i81, i53, i32);
                                        i36 = i47 + 1;
                                        i44 = i10;
                                        i30 = i33 + 1;
                                        i31 = i80;
                                        bzip2DivSufSort3 = bzip2DivSufSort;
                                        iArr2 = iArr;
                                        int i92222 = i12;
                                        i49 = i81;
                                    } else {
                                        stackEntryArr[i17] = new StackEntry(i47, i21, i80, i32);
                                        i44 = i10;
                                    }
                                } else if (1 < i87) {
                                    int i96 = i17 + 1;
                                    stackEntryArr[i17] = new StackEntry(i47, i21, i80, i32);
                                    stackEntryArr[i96] = new StackEntry(i47 + 1, i80, i81, trLog);
                                    i44 = i10;
                                    i33 = i96 + 1;
                                } else if (1 < i94) {
                                    i30 = i17 + 1;
                                    stackEntryArr[i17] = new StackEntry(i47, i21, i80, i32);
                                    i36 = i47 + 1;
                                    i44 = i10;
                                    i31 = i80;
                                    bzip2DivSufSort3 = bzip2DivSufSort;
                                    iArr2 = iArr;
                                    int i922222 = i12;
                                    i49 = i81;
                                } else {
                                    i44 = i10;
                                    i37 = i21;
                                    bzip2DivSufSort5 = bzip2DivSufSort;
                                    i38 = i32;
                                    i39 = i17;
                                    iArr2 = iArr;
                                    int i9022 = i12;
                                }
                                i34 = i53;
                                bzip2DivSufSort4 = bzip2DivSufSort;
                                i35 = i32;
                                iArr2 = iArr;
                                int i9122 = i12;
                                i48 = i81;
                            }
                            i37 = i21;
                            bzip2DivSufSort5 = bzip2DivSufSort;
                            i38 = i32;
                            iArr2 = iArr;
                            int i90222 = i12;
                        } else {
                            iArr = iArr2;
                            int i97 = i58;
                            if (!tRBudget2.update(i46, i60)) {
                                break;
                            }
                            i29 = i97 + 1;
                            i47++;
                            i44 = i10;
                            i27 = i53;
                            bzip2DivSufSort2 = bzip2DivSufSort;
                            i28 = i17;
                        }
                        iArr2 = iArr;
                        int i98 = i12;
                    } else if (!tRBudget2.update(i46, i54)) {
                        break;
                    } else {
                        trHeapSort(i10, i47, i12, i52, i54);
                        int i99 = i53 - 1;
                        while (i52 < i99) {
                            int i100 = i12;
                            int i101 = i52;
                            int trGetC4 = trGetC(i44, i47, i100, iArr2[i99]);
                            i99--;
                            while (i101 <= i99 && trGetC(i44, i47, i100, iArr2[i99]) == trGetC4) {
                                iArr2[i99] = ~iArr2[i99];
                                i99--;
                            }
                            i51 = trGetC4;
                            i52 = i101;
                        }
                        i21 = i52;
                        int i102 = i12;
                        i27 = i53;
                        i29 = -3;
                        i28 = i17;
                        bzip2DivSufSort2 = this;
                    }
                    i48 = i21;
                } else if (!tRBudget2.update(i46, i54)) {
                    break;
                } else {
                    i49 = i53;
                    trInsertionSort(i10, i47, i12, i52, i49);
                    i20 = -3;
                    i18 = i52;
                    i19 = i17;
                }
            } else if (trLog != -1) {
                int i103 = i50;
                int i104 = i48;
                int i105 = i49;
                if (trLog == -2) {
                    int i106 = i103 - 1;
                    StackEntry stackEntry4 = stackEntryArr[i106];
                    trCopy(i10, i12, i104, stackEntry4.f87876b, stackEntry4.f87877c, i105, i47 - i44);
                    if (i106 != 0) {
                        i19 = i106 - 1;
                        stackEntry = stackEntryArr[i19];
                    } else {
                        return;
                    }
                } else {
                    if (iArr2[i104] >= 0) {
                        do {
                            iArr2[iArr2[i104] + i44] = i104;
                            i104++;
                            if (i104 >= i105) {
                                break;
                            }
                        } while (iArr2[i104] < 0);
                    }
                    if (i104 < i105) {
                        int i107 = i104;
                        do {
                            iArr2[i107] = ~iArr2[i107];
                            i107++;
                            i40 = iArr2[i107];
                        } while (i40 < 0);
                        int trLog2 = iArr2[i44 + i40] != iArr2[i40 + i47] ? trLog((i107 - i104) + 1) : -1;
                        i49 = i107 + 1;
                        if (i49 < i105) {
                            int i108 = i49 - 1;
                            for (int i109 = i104; i109 < i49; i109++) {
                                iArr2[iArr2[i109] + i44] = i108;
                            }
                        }
                        int i110 = i105 - i49;
                        if (i49 - i104 <= i110) {
                            i19 = i103 + 1;
                            stackEntryArr[i103] = new StackEntry(i47, i49, i105, -3);
                            i47++;
                            bzip2DivSufSort5 = this;
                            i20 = trLog2;
                            i18 = i104;
                        } else if (1 < i110) {
                            i50 = i103 + 1;
                            stackEntryArr[i103] = new StackEntry(i47 + 1, i104, i49, trLog2);
                            bzip2DivSufSort5 = this;
                            int i111 = i12;
                            trLog = -3;
                            int i112 = i105;
                            i48 = i49;
                            i49 = i112;
                        } else {
                            i47++;
                            bzip2DivSufSort5 = this;
                            i20 = trLog2;
                            i18 = i104;
                            i19 = i103;
                        }
                        int i902222 = i12;
                    } else if (i103 != 0) {
                        i19 = i103 - 1;
                        stackEntry = stackEntryArr[i19];
                    } else {
                        return;
                    }
                }
                i47 = stackEntry.f87875a;
                i18 = stackEntry.f87876b;
                i49 = stackEntry.f87877c;
                i20 = stackEntry.f87878d;
            } else if (!tRBudget2.update(i46, i49 - i48)) {
                i17 = i50;
                bzip2DivSufSort = bzip2DivSufSort5;
                i16 = 0;
                break;
            } else {
                int i113 = i47 - 1;
                int i114 = i113;
                int i115 = i50;
                int i116 = i48;
                PartitionResult trPartition = trPartition(i10, i113, i12, i48, i49, i49 - 1);
                int i117 = trPartition.first;
                int i118 = trPartition.last;
                int i119 = i49;
                if (i116 < i117 || i118 < i119) {
                    if (i117 < i119) {
                        int i120 = i117 - 1;
                        for (int i121 = i116; i121 < i117; i121++) {
                            iArr2[iArr2[i121] + i44] = i120;
                        }
                    }
                    if (i118 < i119) {
                        int i122 = i118 - 1;
                        for (int i123 = i117; i123 < i118; i123++) {
                            iArr2[iArr2[i123] + i44] = i122;
                        }
                    }
                    int i124 = i115 + 1;
                    stackEntryArr[i115] = new StackEntry(0, i117, i118, 0);
                    int i125 = i124 + 1;
                    stackEntryArr[i124] = new StackEntry(i114, i116, i119, -2);
                    int i126 = i117 - i116;
                    int i127 = i119 - i118;
                    if (i126 <= i127) {
                        if (1 < i126) {
                            stackEntryArr[i125] = new StackEntry(i47, i118, i119, trLog(i127));
                            trLog = trLog(i126);
                            i43 = i125 + 1;
                        } else if (1 < i127) {
                            i42 = trLog(i127);
                            i50 = i125;
                            int i128 = i119;
                            i48 = i118;
                            trLog = i42;
                            i117 = i128;
                        } else if (i125 != 0) {
                            i41 = i125 - 1;
                            stackEntry2 = stackEntryArr[i41];
                            int i129 = stackEntry2.f87875a;
                            int i130 = stackEntry2.f87876b;
                            int i131 = stackEntry2.f87877c;
                            trLog = stackEntry2.f87878d;
                            i47 = i129;
                            i48 = i130;
                            i117 = i131;
                            i50 = i41;
                        } else {
                            return;
                        }
                    } else if (1 < i127) {
                        stackEntryArr[i125] = new StackEntry(i47, i116, i117, trLog(i126));
                        i42 = trLog(i127);
                        i50 = i125 + 1;
                        int i1282 = i119;
                        i48 = i118;
                        trLog = i42;
                        i117 = i1282;
                    } else if (1 < i126) {
                        trLog = trLog(i126);
                        i43 = i125;
                    } else if (i125 != 0) {
                        i41 = i125 - 1;
                        stackEntry2 = stackEntryArr[i41];
                        int i1292 = stackEntry2.f87875a;
                        int i1302 = stackEntry2.f87876b;
                        int i1312 = stackEntry2.f87877c;
                        trLog = stackEntry2.f87878d;
                        i47 = i1292;
                        i48 = i1302;
                        i117 = i1312;
                        i50 = i41;
                    } else {
                        return;
                    }
                    i48 = i116;
                } else {
                    while (i116 < i119) {
                        iArr2[iArr2[i116] + i44] = i116;
                        i116++;
                    }
                    if (i115 != 0) {
                        i50 = i115 - 1;
                        StackEntry stackEntry5 = stackEntryArr[i50];
                        int i132 = stackEntry5.f87875a;
                        int i133 = stackEntry5.f87876b;
                        int i134 = stackEntry5.f87877c;
                        trLog = stackEntry5.f87878d;
                        i47 = i132;
                        i48 = i133;
                        i117 = i134;
                    } else {
                        return;
                    }
                }
                bzip2DivSufSort5 = this;
                int i135 = i12;
                i49 = i117;
            }
            bzip2DivSufSort5 = this;
            int i9022222 = i12;
        }
        bzip2DivSufSort = this;
        for (int i136 = i16; i136 < i17; i136++) {
            StackEntry stackEntry6 = stackEntryArr[i136];
            if (stackEntry6.f87878d == -3) {
                bzip2DivSufSort.lsUpdateGroup(i10, stackEntry6.f87876b, stackEntry6.f87877c);
            } else {
                int i137 = i10;
            }
        }
    }

    private static int trLog(int i10) {
        return (-65536 & i10) != 0 ? (-16777216 & i10) != 0 ? LOG_2_TABLE[(i10 >> 24) & 255] + 24 : LOG_2_TABLE[(i10 >> 16) & 271] : (65280 & i10) != 0 ? LOG_2_TABLE[(i10 >> 8) & 255] + 8 : LOG_2_TABLE[i10 & 255];
    }

    private int trMedian3(int i10, int i11, int i12, int i13, int i14, int i15) {
        int[] iArr = this.SA;
        int trGetC = trGetC(i10, i11, i12, iArr[i13]);
        int trGetC2 = trGetC(i10, i11, i12, iArr[i14]);
        int trGetC3 = trGetC(i10, i11, i12, iArr[i15]);
        if (trGetC <= trGetC2) {
            int i16 = i14;
            i14 = i13;
            i13 = i16;
            int i17 = trGetC2;
            trGetC2 = trGetC;
            trGetC = i17;
        }
        return trGetC > trGetC3 ? trGetC2 > trGetC3 ? i14 : i15 : i13;
    }

    private int trMedian5(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int[] iArr = this.SA;
        int trGetC = trGetC(i10, i11, i12, iArr[i13]);
        int trGetC2 = trGetC(i10, i11, i12, iArr[i14]);
        int trGetC3 = trGetC(i10, i11, i12, iArr[i15]);
        int trGetC4 = trGetC(i10, i11, i12, iArr[i16]);
        int trGetC5 = trGetC(i10, i11, i12, iArr[i17]);
        if (trGetC2 > trGetC3) {
            int i18 = i15;
            i15 = i14;
            i14 = i18;
            int i19 = trGetC3;
            trGetC3 = trGetC2;
            trGetC2 = i19;
        }
        if (trGetC4 > trGetC5) {
            int i20 = trGetC4;
            trGetC4 = trGetC5;
            trGetC5 = i20;
        } else {
            int i21 = i17;
            i17 = i16;
            i16 = i21;
        }
        if (trGetC2 > trGetC4) {
            int i22 = trGetC3;
            trGetC3 = trGetC5;
            trGetC5 = i22;
            int i23 = i16;
            i16 = i15;
            i15 = i23;
        } else {
            i14 = i17;
            trGetC2 = trGetC4;
        }
        if (trGetC > trGetC3) {
            int i24 = i15;
            i15 = i13;
            i13 = i24;
            int i25 = trGetC3;
            trGetC3 = trGetC;
            trGetC = i25;
        }
        if (trGetC > trGetC2) {
            i14 = i13;
            trGetC2 = trGetC;
        } else {
            i16 = i15;
            trGetC5 = trGetC3;
        }
        return trGetC5 > trGetC2 ? i14 : i16;
    }

    private PartitionResult trPartition(int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16;
        int i17;
        int trGetC;
        int trGetC2;
        int trGetC3;
        int[] iArr = this.SA;
        int i18 = 0;
        int i19 = i13;
        while (i19 < i14) {
            i18 = trGetC(i10, i11, i12, iArr[i19]);
            if (i18 != i15) {
                break;
            }
            i19++;
        }
        if (i19 < i14 && i18 < i15) {
            i16 = i19;
            while (true) {
                i19++;
                if (i19 >= i14 || (i18 = trGetC(i10, i11, i12, iArr[i19])) > i15) {
                    break;
                } else if (i18 == i15) {
                    swapElements(iArr, i19, iArr, i16);
                    i16++;
                }
            }
        } else {
            i16 = i19;
        }
        int i20 = i14 - 1;
        while (i19 < i20) {
            i18 = trGetC(i10, i11, i12, iArr[i20]);
            if (i18 != i15) {
                break;
            }
            i20--;
        }
        if (i19 < i20 && i18 > i15) {
            i17 = i20;
            while (true) {
                i20--;
                if (i19 >= i20 || (trGetC3 = trGetC(i10, i11, i12, iArr[i20])) < i15) {
                    break;
                } else if (trGetC3 == i15) {
                    swapElements(iArr, i20, iArr, i17);
                    i17--;
                }
            }
        } else {
            i17 = i20;
        }
        while (i19 < i20) {
            swapElements(iArr, i19, iArr, i20);
            while (true) {
                i19++;
                if (i19 < i20 && (trGetC2 = trGetC(i10, i11, i12, iArr[i19])) <= i15) {
                    if (trGetC2 == i15) {
                        swapElements(iArr, i19, iArr, i16);
                        i16++;
                    }
                }
            }
            while (true) {
                i20--;
                if (i19 < i20 && (trGetC = trGetC(i10, i11, i12, iArr[i20])) >= i15) {
                    if (trGetC == i15) {
                        swapElements(iArr, i20, iArr, i17);
                        i17--;
                    }
                }
            }
        }
        if (i16 <= i17) {
            int i21 = i19 - 1;
            int i22 = i16 - i13;
            int i23 = i19 - i16;
            if (i22 > i23) {
                i22 = i23;
            }
            int i24 = i19 - i22;
            int i25 = i13;
            while (i22 > 0) {
                swapElements(iArr, i25, iArr, i24);
                i22--;
                i25++;
                i24++;
            }
            int i26 = i17 - i21;
            int i27 = (i14 - i17) - 1;
            if (i26 <= i27) {
                i27 = i26;
            }
            int i28 = i14 - i27;
            while (i27 > 0) {
                swapElements(iArr, i19, iArr, i28);
                i27--;
                i19++;
                i28++;
            }
            i13 += i23;
            i14 -= i26;
        }
        return new PartitionResult(i13, i14);
    }

    private int trPivot(int i10, int i11, int i12, int i13, int i14) {
        int i15 = i14 - i13;
        int i16 = i13 + (i15 / 2);
        if (i15 > 512) {
            int i17 = i15 >> 3;
            int i18 = i17 << 1;
            int i19 = i10;
            int i20 = i14 - 1;
            return trMedian3(i10, i11, i12, trMedian3(i19, i11, i12, i13, i13 + i17, i13 + i18), trMedian3(i10, i11, i12, i16 - i17, i16, i16 + i17), trMedian3(i19, i11, i12, i20 - i18, i20 - i17, i20));
        } else if (i15 <= 32) {
            return trMedian3(i10, i11, i12, i13, i16, i14 - 1);
        } else {
            int i21 = i15 >> 2;
            int i22 = i14 - 1;
            return trMedian5(i10, i11, i12, i13, i13 + i21, i16, i22 - i21, i22);
        }
    }

    private void trSort(int i10, int i11, int i12) {
        int i13 = i11;
        int[] iArr = this.SA;
        if ((-i13) < iArr[0]) {
            TRBudget tRBudget = new TRBudget(i13, ((trLog(i11) * 2) / 3) + 1);
            int i14 = 0;
            do {
                int i15 = iArr[i14];
                if (i15 < 0) {
                    i14 -= i15;
                    continue;
                } else {
                    int i16 = iArr[i10 + i15] + 1;
                    if (1 < i16 - i14) {
                        trIntroSort(i10, i10 + i12, i10 + i13, i14, i16, tRBudget, i11);
                        if (tRBudget.chance == 0) {
                            if (i14 > 0) {
                                iArr[0] = -i14;
                            }
                            lsSort(i10, i11, i12);
                            return;
                        }
                    }
                    i14 = i16;
                    continue;
                }
            } while (i14 < i13);
        }
    }

    public int bwt() {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i10 = this.f87874n;
        int[] iArr2 = new int[256];
        int[] iArr3 = new int[65536];
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            iArr[0] = bArr[0];
            return 0;
        } else if (sortTypeBstar(iArr2, iArr3) > 0) {
            return constructBWT(iArr2, iArr3);
        } else {
            return 0;
        }
    }
}
