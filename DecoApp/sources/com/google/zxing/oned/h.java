package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;

public final class h extends x {

    /* renamed from: l  reason: collision with root package name */
    static final int[] f27254l = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* renamed from: k  reason: collision with root package name */
    private final int[] f27255k = new int[4];

    private static void s(StringBuilder sb2, int i10) throws NotFoundException {
        for (int i11 = 0; i11 < 10; i11++) {
            if (i10 == f27254l[i11]) {
                sb2.insert(0, (char) (i11 + 48));
                return;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* access modifiers changed from: protected */
    public int l(a aVar, int[] iArr, StringBuilder sb2) throws NotFoundException {
        int[] iArr2 = this.f27255k;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int n10 = aVar.n();
        int i10 = iArr[1];
        int i11 = 0;
        for (int i12 = 0; i12 < 6 && i10 < n10; i12++) {
            int j10 = x.j(aVar, iArr2, i10, x.f27381j);
            sb2.append((char) ((j10 % 10) + 48));
            for (int i13 : iArr2) {
                i10 += i13;
            }
            if (j10 >= 10) {
                i11 |= 1 << (5 - i12);
            }
        }
        s(sb2, i11);
        int i14 = x.n(aVar, i10, true, x.f27378g)[1];
        for (int i15 = 0; i15 < 6 && i14 < n10; i15++) {
            sb2.append((char) (x.j(aVar, iArr2, i14, x.f27380i) + 48));
            for (int i16 : iArr2) {
                i14 += i16;
            }
        }
        return i14;
    }

    /* access modifiers changed from: package-private */
    public BarcodeFormat q() {
        return BarcodeFormat.EAN_13;
    }
}
