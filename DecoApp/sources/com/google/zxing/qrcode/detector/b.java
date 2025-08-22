package com.google.zxing.qrcode.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.m;
import java.util.ArrayList;
import java.util.List;

final class b {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.zxing.common.b f27542a;

    /* renamed from: b  reason: collision with root package name */
    private final List<a> f27543b = new ArrayList(5);

    /* renamed from: c  reason: collision with root package name */
    private final int f27544c;

    /* renamed from: d  reason: collision with root package name */
    private final int f27545d;

    /* renamed from: e  reason: collision with root package name */
    private final int f27546e;

    /* renamed from: f  reason: collision with root package name */
    private final int f27547f;

    /* renamed from: g  reason: collision with root package name */
    private final float f27548g;

    /* renamed from: h  reason: collision with root package name */
    private final int[] f27549h;

    /* renamed from: i  reason: collision with root package name */
    private final m f27550i;

    b(com.google.zxing.common.b bVar, int i10, int i11, int i12, int i13, float f10, m mVar) {
        this.f27542a = bVar;
        this.f27544c = i10;
        this.f27545d = i11;
        this.f27546e = i12;
        this.f27547f = i13;
        this.f27548g = f10;
        this.f27549h = new int[3];
        this.f27550i = mVar;
    }

    private static float a(int[] iArr, int i10) {
        return ((float) (i10 - iArr[2])) - (((float) iArr[1]) / 2.0f);
    }

    private float b(int i10, int i11, int i12, int i13) {
        com.google.zxing.common.b bVar = this.f27542a;
        int i14 = bVar.i();
        int[] iArr = this.f27549h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i15 = i10;
        while (i15 >= 0 && bVar.f(i11, i15)) {
            int i16 = iArr[1];
            if (i16 > i12) {
                break;
            }
            iArr[1] = i16 + 1;
            i15--;
        }
        if (i15 >= 0 && iArr[1] <= i12) {
            while (i15 >= 0 && !bVar.f(i11, i15)) {
                int i17 = iArr[0];
                if (i17 > i12) {
                    break;
                }
                iArr[0] = i17 + 1;
                i15--;
            }
            if (iArr[0] > i12) {
                return Float.NaN;
            }
            int i18 = i10 + 1;
            while (i18 < i14 && bVar.f(i11, i18)) {
                int i19 = iArr[1];
                if (i19 > i12) {
                    break;
                }
                iArr[1] = i19 + 1;
                i18++;
            }
            if (i18 != i14 && iArr[1] <= i12) {
                while (i18 < i14 && !bVar.f(i11, i18)) {
                    int i20 = iArr[2];
                    if (i20 > i12) {
                        break;
                    }
                    iArr[2] = i20 + 1;
                    i18++;
                }
                int i21 = iArr[2];
                if (i21 <= i12 && Math.abs(((iArr[0] + iArr[1]) + i21) - i13) * 5 < i13 * 2 && d(iArr)) {
                    return a(iArr, i18);
                }
            }
        }
        return Float.NaN;
    }

    private boolean d(int[] iArr) {
        float f10 = this.f27548g;
        float f11 = f10 / 2.0f;
        for (int i10 = 0; i10 < 3; i10++) {
            if (Math.abs(f10 - ((float) iArr[i10])) >= f11) {
                return false;
            }
        }
        return true;
    }

    private a e(int[] iArr, int i10, int i11) {
        int i12 = iArr[0] + iArr[1] + iArr[2];
        float a10 = a(iArr, i11);
        float b10 = b(i10, (int) a10, iArr[1] * 2, i12);
        if (Float.isNaN(b10)) {
            return null;
        }
        float f10 = ((float) ((iArr[0] + iArr[1]) + iArr[2])) / 3.0f;
        for (a next : this.f27543b) {
            if (next.f(f10, b10, a10)) {
                return next.g(b10, a10, f10);
            }
        }
        a aVar = new a(a10, b10, f10);
        this.f27543b.add(aVar);
        m mVar = this.f27550i;
        if (mVar == null) {
            return null;
        }
        mVar.a(aVar);
        return null;
    }

    /* access modifiers changed from: package-private */
    public a c() throws NotFoundException {
        a e10;
        a e11;
        int i10 = this.f27544c;
        int i11 = this.f27547f;
        int i12 = this.f27546e + i10;
        int i13 = this.f27545d + (i11 / 2);
        int[] iArr = new int[3];
        for (int i14 = 0; i14 < i11; i14++) {
            int i15 = ((i14 & 1) == 0 ? (i14 + 1) / 2 : -((i14 + 1) / 2)) + i13;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i16 = i10;
            while (i16 < i12 && !this.f27542a.f(i16, i15)) {
                i16++;
            }
            int i17 = 0;
            while (i16 < i12) {
                if (!this.f27542a.f(i16, i15)) {
                    if (i17 == 1) {
                        i17++;
                    }
                    iArr[i17] = iArr[i17] + 1;
                } else if (i17 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i17 != 2) {
                    i17++;
                    iArr[i17] = iArr[i17] + 1;
                } else if (d(iArr) && (e11 = e(iArr, i15, i16)) != null) {
                    return e11;
                } else {
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i17 = 1;
                }
                i16++;
            }
            if (d(iArr) && (e10 = e(iArr, i15, i12)) != null) {
                return e10;
            }
        }
        if (!this.f27543b.isEmpty()) {
            return this.f27543b.get(0);
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
