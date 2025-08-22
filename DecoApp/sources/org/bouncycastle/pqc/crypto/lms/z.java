package org.bouncycastle.pqc.crypto.lms;

import org.bouncycastle.crypto.s;
import org.bouncycastle.util.a;
import org.bouncycastle.util.o;

class z {

    /* renamed from: a  reason: collision with root package name */
    private static final short f101520a = -32640;

    /* renamed from: b  reason: collision with root package name */
    private static final int f101521b = 20;

    /* renamed from: c  reason: collision with root package name */
    private static final int f101522c = 23;

    /* renamed from: d  reason: collision with root package name */
    private static final int f101523d = 22;

    /* renamed from: e  reason: collision with root package name */
    static final int f101524e = -3;

    /* renamed from: f  reason: collision with root package name */
    static final int f101525f = 32;

    /* renamed from: g  reason: collision with root package name */
    static final int f101526g = 32;

    /* renamed from: h  reason: collision with root package name */
    static final short f101527h = -32383;

    z() {
    }

    public static int a(byte[] bArr, int i10, LMOtsParameters lMOtsParameters) {
        int i11 = (1 << lMOtsParameters.i()) - 1;
        int i12 = 0;
        for (int i13 = 0; i13 < (i10 * 8) / lMOtsParameters.i(); i13++) {
            i12 = (i12 + i11) - b(bArr, i13, lMOtsParameters.i());
        }
        return i12 << lMOtsParameters.c();
    }

    public static int b(byte[] bArr, int i10, int i11) {
        return (bArr[(i10 * i11) / 8] >>> (((~i10) & ((8 / i11) - 1)) * i11)) & ((1 << i11) - 1);
    }

    public static l c(j jVar, byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = bArr;
        LMOtsParameters d10 = jVar.d();
        int d11 = d10.d();
        int e10 = d10.e();
        int i10 = d10.i();
        byte[] bArr4 = new byte[(e10 * d11)];
        s a10 = b.a(d10.b());
        b0 a11 = jVar.a();
        int a12 = a(bArr3, d11, d10);
        bArr3[d11] = (byte) ((a12 >>> 8) & 255);
        bArr3[d11 + 1] = (byte) a12;
        int i11 = d11 + 23;
        byte[] b10 = a.i().d(jVar.b()).m(jVar.e()).k(0, i11).b();
        a11.h(0);
        int i12 = 0;
        while (i12 < e10) {
            o.K((short) i12, b10, 20);
            int i13 = 23;
            a11.b(b10, i12 < e10 + -1, 23);
            int b11 = b(bArr3, i12, i10);
            for (int i14 = 0; i14 < b11; i14++) {
                b10[22] = (byte) i14;
                a10.update(b10, 0, i11);
                i13 = 23;
                a10.doFinal(b10, 23);
            }
            System.arraycopy(b10, i13, bArr4, d11 * i12, d11);
            i12++;
        }
        return new l(d10, bArr2, bArr4);
    }

    public static l d(LMSigParameters lMSigParameters, j jVar, byte[][] bArr, byte[] bArr2, boolean z10) {
        byte[] bArr3;
        byte[] bArr4 = new byte[34];
        if (!z10) {
            n f10 = jVar.f(lMSigParameters, bArr);
            a0.a(bArr2, 0, bArr2.length, f10);
            bArr3 = f10.a();
            bArr4 = f10.j();
        } else {
            bArr3 = new byte[32];
            System.arraycopy(bArr2, 0, bArr4, 0, jVar.d().d());
        }
        return c(jVar, bArr4, bArr3);
    }

    public static boolean e(k kVar, l lVar, byte[] bArr, boolean z10) throws LMSException {
        if (lVar.c().equals(kVar.f())) {
            return a.g(f(kVar, lVar, bArr), kVar.e());
        }
        throw new LMSException("public key and signature ots types do not match");
    }

    public static byte[] f(k kVar, l lVar, byte[] bArr) {
        n a10 = kVar.a(lVar);
        a0.b(bArr, a10);
        return g(a10);
    }

    public static byte[] g(n nVar) {
        k i10 = nVar.i();
        LMOtsParameters f10 = i10.f();
        Object l10 = nVar.l();
        l b10 = l10 instanceof w ? ((w) l10).b() : (l) l10;
        int d10 = f10.d();
        int i11 = f10.i();
        int e10 = f10.e();
        byte[] j10 = nVar.j();
        int a10 = a(j10, d10, f10);
        j10[d10] = (byte) ((a10 >>> 8) & 255);
        j10[d10 + 1] = (byte) a10;
        byte[] c10 = i10.c();
        int g10 = i10.g();
        s a11 = b.a(f10.b());
        a0.b(c10, a11);
        a0.e(g10, a11);
        a0.d(f101520a, a11);
        a m10 = a.i().d(c10).m(g10);
        int i12 = d10 + 23;
        byte[] b11 = m10.k(0, i12).b();
        int i13 = (1 << i11) - 1;
        byte[] d11 = b10.d();
        s a12 = b.a(f10.b());
        for (int i14 = 0; i14 < e10; i14++) {
            o.K((short) i14, b11, 20);
            System.arraycopy(d11, i14 * d10, b11, 23, d10);
            for (int b12 = b(j10, i14, i11); b12 < i13; b12++) {
                b11[22] = (byte) b12;
                a12.update(b11, 0, i12);
                a12.doFinal(b11, 23);
            }
            a11.update(b11, 23, d10);
        }
        byte[] bArr = new byte[d10];
        a11.doFinal(bArr, 0);
        return bArr;
    }

    public static k h(j jVar) {
        return new k(jVar.d(), jVar.b(), jVar.e(), i(jVar.d(), jVar.b(), jVar.e(), jVar.c()));
    }

    static byte[] i(LMOtsParameters lMOtsParameters, byte[] bArr, int i10, byte[] bArr2) {
        s a10 = b.a(lMOtsParameters.b());
        byte[] b10 = a.i().d(bArr).m(i10).l(-32640).k(0, 22).b();
        a10.update(b10, 0, b10.length);
        s a11 = b.a(lMOtsParameters.b());
        byte[] b11 = a.i().d(bArr).m(i10).k(0, a11.e() + 23).b();
        b0 b0Var = new b0(bArr, bArr2, b.a(lMOtsParameters.b()));
        b0Var.i(i10);
        b0Var.h(0);
        int e10 = lMOtsParameters.e();
        int d10 = lMOtsParameters.d();
        int i11 = (1 << lMOtsParameters.i()) - 1;
        int i12 = 0;
        while (i12 < e10) {
            b0Var.b(b11, i12 < e10 + -1, 23);
            o.K((short) i12, b11, 20);
            for (int i13 = 0; i13 < i11; i13++) {
                b11[22] = (byte) i13;
                a11.update(b11, 0, b11.length);
                a11.doFinal(b11, 23);
            }
            a10.update(b11, 23, d10);
            i12++;
        }
        byte[] bArr3 = new byte[a10.e()];
        a10.doFinal(bArr3, 0);
        return bArr3;
    }
}
