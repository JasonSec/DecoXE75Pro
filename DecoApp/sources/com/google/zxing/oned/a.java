package com.google.zxing.oned;

import com.google.zxing.NotFoundException;

public final class a extends q {

    /* renamed from: d  reason: collision with root package name */
    private static final float f27210d = 2.0f;

    /* renamed from: e  reason: collision with root package name */
    private static final float f27211e = 1.5f;

    /* renamed from: f  reason: collision with root package name */
    private static final String f27212f = "0123456789-$:/.+ABCD";

    /* renamed from: g  reason: collision with root package name */
    static final char[] f27213g = f27212f.toCharArray();

    /* renamed from: h  reason: collision with root package name */
    static final int[] f27214h = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* renamed from: i  reason: collision with root package name */
    private static final int f27215i = 3;

    /* renamed from: j  reason: collision with root package name */
    private static final char[] f27216j = {'A', 'B', 'C', 'D'};

    /* renamed from: a  reason: collision with root package name */
    private final StringBuilder f27217a = new StringBuilder(20);

    /* renamed from: b  reason: collision with root package name */
    private int[] f27218b = new int[80];

    /* renamed from: c  reason: collision with root package name */
    private int f27219c = 0;

    static boolean h(char[] cArr, char c10) {
        if (cArr != null) {
            for (char c11 : cArr) {
                if (c11 == c10) {
                    return true;
                }
            }
        }
        return false;
    }

    private void i(int i10) {
        int[] iArr = this.f27218b;
        int i11 = this.f27219c;
        iArr[i11] = i10;
        int i12 = i11 + 1;
        this.f27219c = i12;
        if (i12 >= iArr.length) {
            int[] iArr2 = new int[(i12 << 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i12);
            this.f27218b = iArr2;
        }
    }

    private int j() throws NotFoundException {
        for (int i10 = 1; i10 < this.f27219c; i10 += 2) {
            int l10 = l(i10);
            if (l10 != -1 && h(f27216j, f27213g[l10])) {
                int i11 = 0;
                for (int i12 = i10; i12 < i10 + 7; i12++) {
                    i11 += this.f27218b[i12];
                }
                if (i10 == 1 || this.f27218b[i10 - 1] >= i11 / 2) {
                    return i10;
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private void k(com.google.zxing.common.a aVar) throws NotFoundException {
        int i10 = 0;
        this.f27219c = 0;
        int l10 = aVar.l(0);
        int n10 = aVar.n();
        if (l10 < n10) {
            boolean z10 = true;
            while (l10 < n10) {
                if (aVar.i(l10) != z10) {
                    i10++;
                } else {
                    i(i10);
                    z10 = !z10;
                    i10 = 1;
                }
                l10++;
            }
            i(i10);
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private int l(int i10) {
        int i11 = i10 + 7;
        if (i11 >= this.f27219c) {
            return -1;
        }
        int[] iArr = this.f27218b;
        int i12 = Integer.MAX_VALUE;
        int i13 = 0;
        int i14 = Integer.MAX_VALUE;
        int i15 = 0;
        for (int i16 = i10; i16 < i11; i16 += 2) {
            int i17 = iArr[i16];
            if (i17 < i14) {
                i14 = i17;
            }
            if (i17 > i15) {
                i15 = i17;
            }
        }
        int i18 = (i14 + i15) / 2;
        int i19 = 0;
        for (int i20 = i10 + 1; i20 < i11; i20 += 2) {
            int i21 = iArr[i20];
            if (i21 < i12) {
                i12 = i21;
            }
            if (i21 > i19) {
                i19 = i21;
            }
        }
        int i22 = (i12 + i19) / 2;
        int i23 = 128;
        int i24 = 0;
        for (int i25 = 0; i25 < 7; i25++) {
            i23 >>= 1;
            if (iArr[i10 + i25] > ((i25 & 1) == 0 ? i18 : i22)) {
                i24 |= i23;
            }
        }
        while (true) {
            int[] iArr2 = f27214h;
            if (i13 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i13] == i24) {
                return i13;
            }
            i13++;
        }
    }

    private void m(int i10) throws NotFoundException {
        int[] iArr = {0, 0, 0, 0};
        int[] iArr2 = {0, 0, 0, 0};
        int length = this.f27217a.length() - 1;
        int i11 = 0;
        int i12 = i10;
        int i13 = 0;
        while (true) {
            int i14 = f27214h[this.f27217a.charAt(i13)];
            for (int i15 = 6; i15 >= 0; i15--) {
                int i16 = (i15 & 1) + ((i14 & 1) << 1);
                iArr[i16] = iArr[i16] + this.f27218b[i12 + i15];
                iArr2[i16] = iArr2[i16] + 1;
                i14 >>= 1;
            }
            if (i13 >= length) {
                break;
            }
            i12 += 8;
            i13++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i17 = 0; i17 < 2; i17++) {
            fArr2[i17] = 0.0f;
            int i18 = i17 + 2;
            float f10 = ((float) iArr[i17]) / ((float) iArr2[i17]);
            int i19 = iArr[i18];
            int i20 = iArr2[i18];
            float f11 = (f10 + (((float) i19) / ((float) i20))) / 2.0f;
            fArr2[i18] = f11;
            fArr[i17] = f11;
            fArr[i18] = ((((float) i19) * 2.0f) + 1.5f) / ((float) i20);
        }
        loop3:
        while (true) {
            int i21 = f27214h[this.f27217a.charAt(i11)];
            int i22 = 6;
            while (i22 >= 0) {
                int i23 = (i22 & 1) + ((i21 & 1) << 1);
                float f12 = (float) this.f27218b[i10 + i22];
                if (f12 >= fArr2[i23] && f12 <= fArr[i23]) {
                    i21 >>= 1;
                    i22--;
                }
            }
            if (i11 < length) {
                i10 += 8;
                i11++;
            } else {
                return;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x001a  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0101 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.zxing.k b(int r11, com.google.zxing.common.a r12, java.util.Map<com.google.zxing.DecodeHintType, ?> r13) throws com.google.zxing.NotFoundException {
        /*
            r10 = this;
            int[] r0 = r10.f27218b
            r1 = 0
            java.util.Arrays.fill(r0, r1)
            r10.k(r12)
            int r12 = r10.j()
            java.lang.StringBuilder r0 = r10.f27217a
            r0.setLength(r1)
            r0 = r12
        L_0x0013:
            int r2 = r10.l(r0)
            r3 = -1
            if (r2 == r3) goto L_0x0101
            java.lang.StringBuilder r4 = r10.f27217a
            char r5 = (char) r2
            r4.append(r5)
            int r0 = r0 + 8
            java.lang.StringBuilder r4 = r10.f27217a
            int r4 = r4.length()
            r5 = 1
            if (r4 <= r5) goto L_0x0037
            char[] r4 = f27216j
            char[] r6 = f27213g
            char r2 = r6[r2]
            boolean r2 = h(r4, r2)
            if (r2 != 0) goto L_0x003b
        L_0x0037:
            int r2 = r10.f27219c
            if (r0 < r2) goto L_0x0013
        L_0x003b:
            int[] r2 = r10.f27218b
            int r4 = r0 + -1
            r2 = r2[r4]
            r6 = -8
            r7 = r1
        L_0x0043:
            if (r6 >= r3) goto L_0x004f
            int[] r8 = r10.f27218b
            int r9 = r0 + r6
            r8 = r8[r9]
            int r7 = r7 + r8
            int r6 = r6 + 1
            goto L_0x0043
        L_0x004f:
            int r3 = r10.f27219c
            r6 = 2
            if (r0 >= r3) goto L_0x005d
            int r7 = r7 / r6
            if (r2 < r7) goto L_0x0058
            goto L_0x005d
        L_0x0058:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x005d:
            r10.m(r12)
            r0 = r1
        L_0x0061:
            java.lang.StringBuilder r2 = r10.f27217a
            int r2 = r2.length()
            if (r0 >= r2) goto L_0x0079
            java.lang.StringBuilder r2 = r10.f27217a
            char[] r3 = f27213g
            char r7 = r2.charAt(r0)
            char r3 = r3[r7]
            r2.setCharAt(r0, r3)
            int r0 = r0 + 1
            goto L_0x0061
        L_0x0079:
            java.lang.StringBuilder r0 = r10.f27217a
            char r0 = r0.charAt(r1)
            char[] r2 = f27216j
            boolean r0 = h(r2, r0)
            if (r0 == 0) goto L_0x00fc
            java.lang.StringBuilder r0 = r10.f27217a
            int r3 = r0.length()
            int r3 = r3 - r5
            char r0 = r0.charAt(r3)
            boolean r0 = h(r2, r0)
            if (r0 == 0) goto L_0x00f7
            java.lang.StringBuilder r0 = r10.f27217a
            int r0 = r0.length()
            r2 = 3
            if (r0 <= r2) goto L_0x00f2
            if (r13 == 0) goto L_0x00ab
            com.google.zxing.DecodeHintType r0 = com.google.zxing.DecodeHintType.RETURN_CODABAR_START_END
            boolean r13 = r13.containsKey(r0)
            if (r13 != 0) goto L_0x00ba
        L_0x00ab:
            java.lang.StringBuilder r13 = r10.f27217a
            int r0 = r13.length()
            int r0 = r0 - r5
            r13.deleteCharAt(r0)
            java.lang.StringBuilder r13 = r10.f27217a
            r13.deleteCharAt(r1)
        L_0x00ba:
            r13 = r1
            r0 = r13
        L_0x00bc:
            if (r13 >= r12) goto L_0x00c6
            int[] r2 = r10.f27218b
            r2 = r2[r13]
            int r0 = r0 + r2
            int r13 = r13 + 1
            goto L_0x00bc
        L_0x00c6:
            float r13 = (float) r0
        L_0x00c7:
            if (r12 >= r4) goto L_0x00d1
            int[] r2 = r10.f27218b
            r2 = r2[r12]
            int r0 = r0 + r2
            int r12 = r12 + 1
            goto L_0x00c7
        L_0x00d1:
            float r12 = (float) r0
            com.google.zxing.k r0 = new com.google.zxing.k
            java.lang.StringBuilder r2 = r10.f27217a
            java.lang.String r2 = r2.toString()
            com.google.zxing.l[] r3 = new com.google.zxing.l[r6]
            com.google.zxing.l r4 = new com.google.zxing.l
            float r11 = (float) r11
            r4.<init>(r13, r11)
            r3[r1] = r4
            com.google.zxing.l r13 = new com.google.zxing.l
            r13.<init>(r12, r11)
            r3[r5] = r13
            com.google.zxing.BarcodeFormat r11 = com.google.zxing.BarcodeFormat.CODABAR
            r12 = 0
            r0.<init>(r2, r12, r3, r11)
            return r0
        L_0x00f2:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x00f7:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x00fc:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x0101:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.a.b(int, com.google.zxing.common.a, java.util.Map):com.google.zxing.k");
    }
}
