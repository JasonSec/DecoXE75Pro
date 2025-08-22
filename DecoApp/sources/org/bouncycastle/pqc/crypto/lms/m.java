package org.bouncycastle.pqc.crypto.lms;

import org.bouncycastle.crypto.s;

class m {

    /* renamed from: a  reason: collision with root package name */
    static final short f101481a = -32126;

    /* renamed from: b  reason: collision with root package name */
    static final short f101482b = -31869;

    m() {
    }

    public static u a(LMSigParameters lMSigParameters, LMOtsParameters lMOtsParameters, int i10, byte[] bArr, byte[] bArr2) throws IllegalArgumentException {
        if (bArr2 == null || bArr2.length < lMSigParameters.d()) {
            throw new IllegalArgumentException("root seed is less than " + lMSigParameters.d());
        }
        return new u(lMSigParameters, lMOtsParameters, i10, bArr, 1 << lMSigParameters.c(), bArr2);
    }

    public static w b(n nVar) {
        return new w(nVar.d().e(), z.c(nVar.d(), nVar.j(), nVar.a()), nVar.k(), nVar.c());
    }

    public static w c(u uVar, byte[] bArr) {
        n a10 = uVar.a();
        a10.update(bArr, 0, bArr.length);
        return b(a10);
    }

    public static boolean d(v vVar, n nVar) {
        w wVar = (w) nVar.l();
        LMSigParameters c10 = wVar.c();
        int c11 = c10.c();
        byte[][] e10 = wVar.e();
        byte[] g10 = z.g(nVar);
        int d10 = (1 << c11) + wVar.d();
        byte[] g11 = vVar.g();
        s a10 = b.a(c10.b());
        int e11 = a10.e();
        byte[] bArr = new byte[e11];
        a10.update(g11, 0, g11.length);
        a0.e(d10, a10);
        a0.d(f101481a, a10);
        a10.update(g10, 0, g10.length);
        a10.doFinal(bArr, 0);
        int i10 = 0;
        while (d10 > 1) {
            if ((d10 & 1) == 1) {
                a10.update(g11, 0, g11.length);
                a0.e(d10 / 2, a10);
                a0.d(f101482b, a10);
                byte[] bArr2 = e10[i10];
                a10.update(bArr2, 0, bArr2.length);
                a10.update(bArr, 0, e11);
            } else {
                a10.update(g11, 0, g11.length);
                a0.e(d10 / 2, a10);
                a0.d(f101482b, a10);
                a10.update(bArr, 0, e11);
                byte[] bArr3 = e10[i10];
                a10.update(bArr3, 0, bArr3.length);
            }
            a10.doFinal(bArr, 0);
            d10 /= 2;
            i10++;
        }
        return vVar.m(bArr);
    }

    public static boolean e(v vVar, w wVar, byte[] bArr) {
        n f10 = vVar.f(wVar);
        a0.b(bArr, f10);
        return d(vVar, f10);
    }

    public static boolean f(v vVar, byte[] bArr, byte[] bArr2) {
        n c10 = vVar.c(bArr);
        a0.b(bArr2, c10);
        return d(vVar, c10);
    }
}
