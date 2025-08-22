package com.google.zxing.aztec.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.b;
import com.google.zxing.common.h;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.common.reedsolomon.c;
import com.google.zxing.l;
import kotlin.text.y;

public final class a {

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f26834g = {3808, 476, 2107, 1799};

    /* renamed from: a  reason: collision with root package name */
    private final b f26835a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f26836b;

    /* renamed from: c  reason: collision with root package name */
    private int f26837c;

    /* renamed from: d  reason: collision with root package name */
    private int f26838d;

    /* renamed from: e  reason: collision with root package name */
    private int f26839e;

    /* renamed from: f  reason: collision with root package name */
    private int f26840f;

    /* renamed from: com.google.zxing.aztec.detector.a$a  reason: collision with other inner class name */
    static final class C0279a {

        /* renamed from: a  reason: collision with root package name */
        private final int f26841a;

        /* renamed from: b  reason: collision with root package name */
        private final int f26842b;

        C0279a(int i10, int i11) {
            this.f26841a = i10;
            this.f26842b = i11;
        }

        /* access modifiers changed from: package-private */
        public int a() {
            return this.f26841a;
        }

        /* access modifiers changed from: package-private */
        public int b() {
            return this.f26842b;
        }

        /* access modifiers changed from: package-private */
        public l c() {
            return new l((float) a(), (float) b());
        }

        public String toString() {
            return "<" + this.f26841a + ' ' + this.f26842b + y.f92899f;
        }
    }

    public a(b bVar) {
        this.f26835a = bVar;
    }

    private static float c(l lVar, l lVar2) {
        return q3.a.a(lVar.c(), lVar.d(), lVar2.c(), lVar2.d());
    }

    private static float d(C0279a aVar, C0279a aVar2) {
        return q3.a.b(aVar.a(), aVar.b(), aVar2.a(), aVar2.b());
    }

    private static l[] e(l[] lVarArr, int i10, int i11) {
        float f10 = ((float) i11) / (((float) i10) * 2.0f);
        float c10 = lVarArr[0].c() - lVarArr[2].c();
        float d10 = lVarArr[0].d() - lVarArr[2].d();
        float c11 = (lVarArr[0].c() + lVarArr[2].c()) / 2.0f;
        float d11 = (lVarArr[0].d() + lVarArr[2].d()) / 2.0f;
        float f11 = c10 * f10;
        float f12 = d10 * f10;
        l lVar = new l(c11 + f11, d11 + f12);
        l lVar2 = new l(c11 - f11, d11 - f12);
        float c12 = lVarArr[1].c() - lVarArr[3].c();
        float d12 = lVarArr[1].d() - lVarArr[3].d();
        float c13 = (lVarArr[1].c() + lVarArr[3].c()) / 2.0f;
        float d13 = (lVarArr[1].d() + lVarArr[3].d()) / 2.0f;
        float f13 = c12 * f10;
        float f14 = f10 * d12;
        return new l[]{lVar, new l(c13 + f13, d13 + f14), lVar2, new l(c13 - f13, d13 - f14)};
    }

    private void f(l[] lVarArr) throws NotFoundException {
        int i10;
        long j10;
        long j11;
        if (!p(lVarArr[0]) || !p(lVarArr[1]) || !p(lVarArr[2]) || !p(lVarArr[3])) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i11 = this.f26839e * 2;
        int[] iArr = {s(lVarArr[0], lVarArr[1], i11), s(lVarArr[1], lVarArr[2], i11), s(lVarArr[2], lVarArr[3], i11), s(lVarArr[3], lVarArr[0], i11)};
        this.f26840f = n(iArr, i11);
        long j12 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            int i13 = iArr[(this.f26840f + i12) % 4];
            if (this.f26836b) {
                j11 = j12 << 7;
                j10 = (long) ((i13 >> 1) & 127);
            } else {
                j11 = j12 << 10;
                j10 = (long) (((i13 >> 2) & 992) + ((i13 >> 1) & 31));
            }
            j12 = j11 + j10;
        }
        int i14 = i(j12, this.f26836b);
        if (this.f26836b) {
            this.f26837c = (i14 >> 6) + 1;
            i10 = i14 & 63;
        } else {
            this.f26837c = (i14 >> 11) + 1;
            i10 = i14 & 2047;
        }
        this.f26838d = i10 + 1;
    }

    private l[] g(C0279a aVar) throws NotFoundException {
        this.f26839e = 1;
        C0279a aVar2 = aVar;
        C0279a aVar3 = aVar2;
        C0279a aVar4 = aVar3;
        boolean z10 = true;
        while (this.f26839e < 9) {
            C0279a k10 = k(aVar, z10, 1, -1);
            C0279a k11 = k(aVar2, z10, 1, 1);
            C0279a k12 = k(aVar3, z10, -1, 1);
            C0279a k13 = k(aVar4, z10, -1, -1);
            if (this.f26839e > 2) {
                double d10 = (double) ((d(k13, k10) * ((float) this.f26839e)) / (d(aVar4, aVar) * ((float) (this.f26839e + 2))));
                if (d10 < 0.75d || d10 > 1.25d || !q(k10, k11, k12, k13)) {
                    break;
                }
            }
            z10 = !z10;
            this.f26839e++;
            aVar4 = k13;
            aVar = k10;
            aVar2 = k11;
            aVar3 = k12;
        }
        int i10 = this.f26839e;
        if (i10 == 5 || i10 == 7) {
            this.f26836b = i10 == 5;
            l[] lVarArr = {new l(((float) aVar.a()) + 0.5f, ((float) aVar.b()) - 0.5f), new l(((float) aVar2.a()) + 0.5f, ((float) aVar2.b()) + 0.5f), new l(((float) aVar3.a()) - 0.5f, ((float) aVar3.b()) + 0.5f), new l(((float) aVar4.a()) - 0.5f, ((float) aVar4.b()) - 0.5f)};
            int i11 = this.f26839e;
            return e(lVarArr, (i11 * 2) - 3, i11 * 2);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private int h(C0279a aVar, C0279a aVar2) {
        float d10 = d(aVar, aVar2);
        float a10 = ((float) (aVar2.a() - aVar.a())) / d10;
        float b10 = ((float) (aVar2.b() - aVar.b())) / d10;
        float a11 = (float) aVar.a();
        float b11 = (float) aVar.b();
        boolean f10 = this.f26835a.f(aVar.a(), aVar.b());
        int ceil = (int) Math.ceil((double) d10);
        boolean z10 = false;
        int i10 = 0;
        for (int i11 = 0; i11 < ceil; i11++) {
            a11 += a10;
            b11 += b10;
            if (this.f26835a.f(q3.a.c(a11), q3.a.c(b11)) != f10) {
                i10++;
            }
        }
        float f11 = ((float) i10) / d10;
        if (f11 > 0.1f && f11 < 0.9f) {
            return 0;
        }
        if (f11 <= 0.1f) {
            z10 = true;
        }
        return z10 == f10 ? 1 : -1;
    }

    private static int i(long j10, boolean z10) throws NotFoundException {
        int i10;
        int i11;
        if (z10) {
            i10 = 7;
            i11 = 2;
        } else {
            i10 = 10;
            i11 = 4;
        }
        int i12 = i10 - i11;
        int[] iArr = new int[i10];
        for (int i13 = i10 - 1; i13 >= 0; i13--) {
            iArr[i13] = ((int) j10) & 15;
            j10 >>= 4;
        }
        try {
            new c(com.google.zxing.common.reedsolomon.a.f27043k).a(iArr, i12);
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                i14 = (i14 << 4) + iArr[i15];
            }
            return i14;
        } catch (ReedSolomonException unused) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    private int j() {
        if (this.f26836b) {
            return (this.f26837c * 4) + 11;
        }
        int i10 = this.f26837c;
        return i10 <= 4 ? (i10 * 4) + 15 : (i10 * 4) + ((((i10 - 4) / 8) + 1) * 2) + 15;
    }

    private C0279a k(C0279a aVar, boolean z10, int i10, int i11) {
        int a10 = aVar.a() + i10;
        int b10 = aVar.b();
        while (true) {
            b10 += i11;
            if (!o(a10, b10) || this.f26835a.f(a10, b10) != z10) {
                int i12 = a10 - i10;
                int i13 = b10 - i11;
            } else {
                a10 += i10;
            }
        }
        int i122 = a10 - i10;
        int i132 = b10 - i11;
        while (o(i122, i132) && this.f26835a.f(i122, i132) == z10) {
            i122 += i10;
        }
        int i14 = i122 - i10;
        while (o(i14, i132) && this.f26835a.f(i14, i132) == z10) {
            i132 += i11;
        }
        return new C0279a(i14, i132 - i11);
    }

    private C0279a l() {
        l lVar;
        l lVar2;
        l lVar3;
        l lVar4;
        l lVar5;
        l lVar6;
        l lVar7;
        l lVar8;
        try {
            l[] c10 = new q3.c(this.f26835a).c();
            lVar3 = c10[0];
            lVar2 = c10[1];
            lVar = c10[2];
            lVar4 = c10[3];
        } catch (NotFoundException unused) {
            int n10 = this.f26835a.n() / 2;
            int i10 = this.f26835a.i() / 2;
            int i11 = n10 + 7;
            int i12 = i10 - 7;
            l c11 = k(new C0279a(i11, i12), false, 1, -1).c();
            int i13 = i10 + 7;
            l c12 = k(new C0279a(i11, i13), false, 1, 1).c();
            int i14 = n10 - 7;
            l c13 = k(new C0279a(i14, i13), false, -1, 1).c();
            lVar4 = k(new C0279a(i14, i12), false, -1, -1).c();
            l lVar9 = c12;
            lVar = c13;
            lVar3 = c11;
            lVar2 = lVar9;
        }
        int c14 = q3.a.c((((lVar3.c() + lVar4.c()) + lVar2.c()) + lVar.c()) / 4.0f);
        int c15 = q3.a.c((((lVar3.d() + lVar4.d()) + lVar2.d()) + lVar.d()) / 4.0f);
        try {
            l[] c16 = new q3.c(this.f26835a, 15, c14, c15).c();
            lVar6 = c16[0];
            lVar5 = c16[1];
            lVar7 = c16[2];
            lVar8 = c16[3];
        } catch (NotFoundException unused2) {
            int i15 = c14 + 7;
            int i16 = c15 - 7;
            lVar6 = k(new C0279a(i15, i16), false, 1, -1).c();
            int i17 = c15 + 7;
            lVar5 = k(new C0279a(i15, i17), false, 1, 1).c();
            int i18 = c14 - 7;
            lVar7 = k(new C0279a(i18, i17), false, -1, 1).c();
            lVar8 = k(new C0279a(i18, i16), false, -1, -1).c();
        }
        return new C0279a(q3.a.c((((lVar6.c() + lVar8.c()) + lVar5.c()) + lVar7.c()) / 4.0f), q3.a.c((((lVar6.d() + lVar8.d()) + lVar5.d()) + lVar7.d()) / 4.0f));
    }

    private l[] m(l[] lVarArr) {
        return e(lVarArr, this.f26839e * 2, j());
    }

    private static int n(int[] iArr, int i10) throws NotFoundException {
        int i11 = 0;
        for (int i12 : iArr) {
            i11 = (i11 << 3) + ((i12 >> (i10 - 2)) << 1) + (i12 & 1);
        }
        int i13 = ((i11 & 1) << 11) + (i11 >> 1);
        for (int i14 = 0; i14 < 4; i14++) {
            if (Integer.bitCount(f26834g[i14] ^ i13) <= 2) {
                return i14;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private boolean o(int i10, int i11) {
        return i10 >= 0 && i10 < this.f26835a.n() && i11 > 0 && i11 < this.f26835a.i();
    }

    private boolean p(l lVar) {
        return o(q3.a.c(lVar.c()), q3.a.c(lVar.d()));
    }

    private boolean q(C0279a aVar, C0279a aVar2, C0279a aVar3, C0279a aVar4) {
        C0279a aVar5 = new C0279a(aVar.a() - 3, aVar.b() + 3);
        C0279a aVar6 = new C0279a(aVar2.a() - 3, aVar2.b() - 3);
        C0279a aVar7 = new C0279a(aVar3.a() + 3, aVar3.b() - 3);
        C0279a aVar8 = new C0279a(aVar4.a() + 3, aVar4.b() + 3);
        int h10 = h(aVar8, aVar5);
        return h10 != 0 && h(aVar5, aVar6) == h10 && h(aVar6, aVar7) == h10 && h(aVar7, aVar8) == h10;
    }

    private b r(b bVar, l lVar, l lVar2, l lVar3, l lVar4) throws NotFoundException {
        h b10 = h.b();
        int j10 = j();
        int i10 = j10;
        int i11 = j10;
        float f10 = ((float) j10) / 2.0f;
        int i12 = this.f26839e;
        float f11 = f10 - ((float) i12);
        float f12 = f10 + ((float) i12);
        return b10.c(bVar, i11, i10, f11, f11, f12, f11, f12, f12, f11, f12, lVar.c(), lVar.d(), lVar2.c(), lVar2.d(), lVar3.c(), lVar3.d(), lVar4.c(), lVar4.d());
    }

    private int s(l lVar, l lVar2, int i10) {
        float c10 = c(lVar, lVar2);
        float f10 = c10 / ((float) i10);
        float c11 = lVar.c();
        float d10 = lVar.d();
        float c12 = ((lVar2.c() - lVar.c()) * f10) / c10;
        float d11 = (f10 * (lVar2.d() - lVar.d())) / c10;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            float f11 = (float) i12;
            if (this.f26835a.f(q3.a.c((f11 * c12) + c11), q3.a.c((f11 * d11) + d10))) {
                i11 |= 1 << ((i10 - i12) - 1);
            }
        }
        return i11;
    }

    public p3.a a() throws NotFoundException {
        return b(false);
    }

    public p3.a b(boolean z10) throws NotFoundException {
        l[] g10 = g(l());
        if (z10) {
            l lVar = g10[0];
            g10[0] = g10[2];
            g10[2] = lVar;
        }
        f(g10);
        b bVar = this.f26835a;
        int i10 = this.f26840f;
        return new p3.a(r(bVar, g10[i10 % 4], g10[(i10 + 1) % 4], g10[(i10 + 2) % 4], g10[(i10 + 3) % 4]), m(g10), this.f26836b, this.f26838d, this.f26837c);
    }
}
