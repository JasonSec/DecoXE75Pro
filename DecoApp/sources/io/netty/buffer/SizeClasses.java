package io.netty.buffer;

import java.lang.reflect.Array;

final class SizeClasses implements SizeClassesMetric {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int LOG2DELTA_IDX = 2;
    private static final int LOG2GROUP_IDX = 1;
    private static final int LOG2_DELTA_LOOKUP_IDX = 6;
    private static final int LOG2_MAX_LOOKUP_SIZE = 12;
    static final int LOG2_QUANTUM = 4;
    private static final int LOG2_SIZE_CLASS_GROUP = 2;
    private static final int NDELTA_IDX = 3;
    private static final int PAGESIZE_IDX = 4;
    private static final int SUBPAGE_IDX = 5;

    /* renamed from: no  reason: collision with root package name */
    private static final byte f21689no = 0;
    private static final byte yes = 1;
    final int chunkSize;
    final int directMemoryCacheAlignment;
    final int lookupMaxSize;
    final int nPSizes;
    final int nSizes;
    final int nSubpages;
    private final int[] pageIdx2sizeTab;
    final int pageShifts;
    final int pageSize;
    private final int[] size2idxTab;
    private final int[] sizeIdx2sizeTab;
    final int smallMaxSizeIdx;

    SizeClasses(int i10, int i11, int i12, int i13) {
        int i14 = i11;
        int i15 = i12;
        int i16 = i13;
        int[] iArr = new int[2];
        iArr[1] = 7;
        iArr[0] = (((PoolThreadCache.log2(i12) - 4) - 2) + 1) << 2;
        short[][] sArr = (short[][]) Array.newInstance(Short.TYPE, iArr);
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i17 < 4) {
            short[] newSizeClass = newSizeClass(i18, 4, 4, i17, i14);
            sArr[i18] = newSizeClass;
            i19 = sizeOf(newSizeClass, i16);
            i17++;
            i18++;
        }
        int i20 = 4;
        int i21 = 6;
        while (i19 < i15) {
            int i22 = 1;
            while (i22 <= 4 && i19 < i15) {
                short[] newSizeClass2 = newSizeClass(i18, i21, i20, i22, i14);
                sArr[i18] = newSizeClass2;
                i19 = sizeOf(newSizeClass2, i16);
                i22++;
                i18++;
            }
            i21++;
            i20++;
        }
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        for (int i27 = 0; i27 < i18; i27++) {
            short[] sArr2 = sArr[i27];
            i25 = sArr2[4] == 1 ? i25 + 1 : i25;
            if (sArr2[5] == 1) {
                i26++;
                i23 = i27;
            }
            if (sArr2[6] != 0) {
                i24 = sizeOf(sArr2, i16);
            }
        }
        this.smallMaxSizeIdx = i23;
        this.lookupMaxSize = i24;
        this.nPSizes = i25;
        this.nSubpages = i26;
        this.nSizes = i18;
        this.pageSize = i10;
        this.pageShifts = i14;
        this.chunkSize = i15;
        this.directMemoryCacheAlignment = i16;
        this.sizeIdx2sizeTab = newIdx2SizeTab(sArr, i18, i16);
        this.pageIdx2sizeTab = newPageIdx2sizeTab(sArr, i18, i25, i16);
        this.size2idxTab = newSize2idxTab(i24, sArr);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r0 = (r2 - 1) & r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int alignSizeIfNeeded(int r1, int r2) {
        /*
            if (r2 > 0) goto L_0x0003
            return r1
        L_0x0003:
            int r0 = r2 + -1
            r0 = r0 & r1
            if (r0 != 0) goto L_0x0009
            goto L_0x000b
        L_0x0009:
            int r1 = r1 + r2
            int r1 = r1 - r0
        L_0x000b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.SizeClasses.alignSizeIfNeeded(int, int):int");
    }

    private static int calculateSize(int i10, int i11, int i12) {
        return (1 << i10) + (i11 << i12);
    }

    private static int[] newIdx2SizeTab(short[][] sArr, int i10, int i11) {
        int[] iArr = new int[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            iArr[i12] = sizeOf(sArr[i12], i11);
        }
        return iArr;
    }

    private static int[] newPageIdx2sizeTab(short[][] sArr, int i10, int i11, int i12) {
        int[] iArr = new int[i11];
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            short[] sArr2 = sArr[i14];
            if (sArr2[4] == 1) {
                iArr[i13] = sizeOf(sArr2, i12);
                i13++;
            }
        }
        return iArr;
    }

    private static int[] newSize2idxTab(int i10, short[][] sArr) {
        int[] iArr = new int[(i10 >> 4)];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 <= i10) {
            int i14 = 1 << (sArr[i12][2] - 4);
            while (i11 <= i10) {
                int i15 = i14 - 1;
                if (i14 <= 0) {
                    break;
                }
                int i16 = i13 + 1;
                iArr[i13] = i12;
                i14 = i15;
                i13 = i16;
                i11 = (i16 + 1) << 4;
            }
            i12++;
        }
        return iArr;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0021  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0030  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0017  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static short[] newSizeClass(int r7, int r8, int r9, int r10, int r11) {
        /*
            r0 = 0
            r1 = 1
            if (r9 < r11) goto L_0x0006
        L_0x0004:
            r2 = r1
            goto L_0x0013
        L_0x0006:
            int r2 = r1 << r11
            int r3 = calculateSize(r8, r10, r9)
            int r4 = r3 / r2
            int r4 = r4 * r2
            if (r3 != r4) goto L_0x0012
            goto L_0x0004
        L_0x0012:
            r2 = r0
        L_0x0013:
            if (r10 != 0) goto L_0x0017
            r3 = r0
            goto L_0x001b
        L_0x0017:
            int r3 = io.netty.buffer.PoolThreadCache.log2(r10)
        L_0x001b:
            int r4 = r1 << r3
            if (r4 >= r10) goto L_0x0021
            r4 = r1
            goto L_0x0022
        L_0x0021:
            r4 = r0
        L_0x0022:
            int r3 = r3 + r9
            if (r3 != r8) goto L_0x0028
            int r3 = r8 + 1
            goto L_0x0029
        L_0x0028:
            r3 = r8
        L_0x0029:
            if (r3 != r8) goto L_0x002c
            r4 = r1
        L_0x002c:
            r5 = 2
            int r11 = r11 + r5
            if (r3 >= r11) goto L_0x0032
            r11 = r1
            goto L_0x0033
        L_0x0032:
            r11 = r0
        L_0x0033:
            r6 = 12
            if (r3 < r6) goto L_0x003e
            if (r3 != r6) goto L_0x003c
            if (r4 != 0) goto L_0x003c
            goto L_0x003e
        L_0x003c:
            r3 = r0
            goto L_0x003f
        L_0x003e:
            r3 = r9
        L_0x003f:
            r4 = 7
            short[] r4 = new short[r4]
            short r7 = (short) r7
            r4[r0] = r7
            short r7 = (short) r8
            r4[r1] = r7
            short r7 = (short) r9
            r4[r5] = r7
            r7 = 3
            short r8 = (short) r10
            r4[r7] = r8
            r7 = 4
            r4[r7] = r2
            r7 = 5
            r4[r7] = r11
            r7 = 6
            short r8 = (short) r3
            r4[r7] = r8
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.SizeClasses.newSizeClass(int, int, int, int, int):short[]");
    }

    private static int normalizeSizeCompute(int i10) {
        int log2 = PoolThreadCache.log2((i10 << 1) - 1);
        int i11 = (1 << (log2 < 7 ? 4 : (log2 - 2) - 1)) - 1;
        return (i10 + i11) & (~i11);
    }

    private int pages2pageIdxCompute(int i10, boolean z10) {
        int i11 = i10 << this.pageShifts;
        if (i11 > this.chunkSize) {
            return this.nPSizes;
        }
        int log2 = PoolThreadCache.log2((i11 << 1) - 1);
        int i12 = this.pageShifts;
        int i13 = ((log2 < i12 + 2 ? 0 : log2 - (i12 + 2)) << 2) + (((i11 - 1) >> (log2 < (i12 + 2) + 1 ? i12 : (log2 - 2) - 1)) & 3);
        return (!z10 || this.pageIdx2sizeTab[i13] <= (i10 << i12)) ? i13 : i13 - 1;
    }

    private static int sizeOf(short[] sArr, int i10) {
        return alignSizeIfNeeded(calculateSize(sArr[1], sArr[3], sArr[2]), i10);
    }

    public int normalizeSize(int i10) {
        if (i10 == 0) {
            return this.sizeIdx2sizeTab[0];
        }
        int alignSizeIfNeeded = alignSizeIfNeeded(i10, this.directMemoryCacheAlignment);
        return alignSizeIfNeeded <= this.lookupMaxSize ? this.sizeIdx2sizeTab[this.size2idxTab[(alignSizeIfNeeded - 1) >> 4]] : normalizeSizeCompute(alignSizeIfNeeded);
    }

    public long pageIdx2size(int i10) {
        return (long) this.pageIdx2sizeTab[i10];
    }

    public long pageIdx2sizeCompute(int i10) {
        int i11 = i10 >> 2;
        int i12 = i10 & 3;
        long j10 = i11 == 0 ? 0 : (1 << ((this.pageShifts + 2) - 1)) << i11;
        if (i11 == 0) {
            i11 = 1;
        }
        return j10 + ((long) ((i12 + 1) << ((i11 + this.pageShifts) - 1)));
    }

    public int pages2pageIdx(int i10) {
        return pages2pageIdxCompute(i10, false);
    }

    public int pages2pageIdxFloor(int i10) {
        return pages2pageIdxCompute(i10, true);
    }

    public int size2SizeIdx(int i10) {
        int i11 = 0;
        if (i10 == 0) {
            return 0;
        }
        if (i10 > this.chunkSize) {
            return this.nSizes;
        }
        int alignSizeIfNeeded = alignSizeIfNeeded(i10, this.directMemoryCacheAlignment);
        int i12 = 4;
        if (alignSizeIfNeeded <= this.lookupMaxSize) {
            return this.size2idxTab[(alignSizeIfNeeded - 1) >> 4];
        }
        int log2 = PoolThreadCache.log2((alignSizeIfNeeded << 1) - 1);
        if (log2 >= 7) {
            i11 = log2 - 6;
        }
        int i13 = i11 << 2;
        if (log2 >= 7) {
            i12 = (log2 - 2) - 1;
        }
        return i13 + (((alignSizeIfNeeded - 1) >> i12) & 3);
    }

    public int sizeIdx2size(int i10) {
        return this.sizeIdx2sizeTab[i10];
    }

    public int sizeIdx2sizeCompute(int i10) {
        int i11 = i10 >> 2;
        int i12 = i10 & 3;
        int i13 = i11 == 0 ? 0 : 32 << i11;
        if (i11 == 0) {
            i11 = 1;
        }
        return i13 + ((i12 + 1) << ((i11 + 4) - 1));
    }
}
