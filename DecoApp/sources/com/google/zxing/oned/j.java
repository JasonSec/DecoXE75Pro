package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;

public final class j extends x {

    /* renamed from: k  reason: collision with root package name */
    private final int[] f27257k = new int[4];

    /* access modifiers changed from: protected */
    public int l(a aVar, int[] iArr, StringBuilder sb2) throws NotFoundException {
        int[] iArr2 = this.f27257k;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int n10 = aVar.n();
        int i10 = iArr[1];
        for (int i11 = 0; i11 < 4 && i10 < n10; i11++) {
            sb2.append((char) (x.j(aVar, iArr2, i10, x.f27380i) + 48));
            for (int i12 : iArr2) {
                i10 += i12;
            }
        }
        int i13 = x.n(aVar, i10, true, x.f27378g)[1];
        for (int i14 = 0; i14 < 4 && i13 < n10; i14++) {
            sb2.append((char) (x.j(aVar, iArr2, i13, x.f27380i) + 48));
            for (int i15 : iArr2) {
                i13 += i15;
            }
        }
        return i13;
    }

    /* access modifiers changed from: package-private */
    public BarcodeFormat q() {
        return BarcodeFormat.EAN_8;
    }
}
