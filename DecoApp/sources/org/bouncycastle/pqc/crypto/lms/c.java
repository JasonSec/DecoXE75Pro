package org.bouncycastle.pqc.crypto.lms;

import java.util.Arrays;
import java.util.List;
import org.bouncycastle.pqc.crypto.ExhaustedPrivateKeyException;

class c {

    static class a extends u {
        public a(LMSigParameters lMSigParameters, LMOtsParameters lMOtsParameters, int i10, byte[] bArr, int i11, byte[] bArr2) {
            super(lMSigParameters, lMOtsParameters, i10, bArr, i11, bArr2);
        }

        /* access modifiers changed from: package-private */
        public j p() {
            throw new RuntimeException("placeholder only");
        }

        public v s() {
            throw new RuntimeException("placeholder only");
        }
    }

    c() {
    }

    public static f a(d dVar) {
        int i10;
        byte[] bArr;
        int c10 = dVar.c();
        u[] uVarArr = new u[c10];
        w[] wVarArr = new w[(dVar.c() - 1)];
        byte[] bArr2 = new byte[32];
        dVar.a().nextBytes(bArr2);
        byte[] bArr3 = new byte[16];
        dVar.a().nextBytes(bArr3);
        byte[] bArr4 = new byte[0];
        int i11 = 0;
        long j10 = 1;
        while (i11 < c10) {
            if (i11 == 0) {
                uVarArr[i11] = new u(dVar.d()[i11].b(), dVar.d()[i11].a(), 0, bArr3, 1 << dVar.d()[i11].b().c(), bArr2);
                i10 = i11;
                bArr = bArr4;
            } else {
                LMSigParameters b10 = dVar.d()[i11].b();
                LMOtsParameters a10 = dVar.d()[i11].a();
                int c11 = 1 << dVar.d()[i11].b().c();
                i10 = i11;
                LMSigParameters lMSigParameters = b10;
                bArr = bArr4;
                uVarArr[i10] = new a(lMSigParameters, a10, -1, bArr, c11, bArr);
            }
            j10 *= (long) (1 << dVar.d()[i10].b().c());
            i11 = i10 + 1;
            bArr4 = bArr;
        }
        if (j10 == 0) {
            j10 = Long.MAX_VALUE;
        }
        return new f(dVar.c(), Arrays.asList(uVarArr), Arrays.asList(wVarArr), 0, j10);
    }

    public static h b(int i10, n nVar) {
        return new h(i10 - 1, nVar.m(), m.b(nVar));
    }

    public static h c(f fVar, byte[] bArr) {
        u uVar;
        x[] xVarArr;
        int l10 = fVar.l();
        synchronized (fVar) {
            e(fVar);
            List<u> k10 = fVar.k();
            List<w> p10 = fVar.p();
            int i10 = l10 - 1;
            uVar = fVar.k().get(i10);
            xVarArr = new x[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i11 + 1;
                xVarArr[i11] = new x(p10.get(i11), k10.get(i12).s());
                i11 = i12;
            }
            fVar.q();
        }
        n n10 = uVar.a().n(xVarArr);
        n10.update(bArr, 0, bArr.length);
        return b(l10, n10);
    }

    public static void d(f fVar) {
        synchronized (fVar) {
            e(fVar);
            fVar.q();
            fVar.k().get(fVar.l() - 1).u();
        }
    }

    static void e(f fVar) {
        synchronized (fVar) {
            if (fVar.g() >= fVar.h()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("hss private key");
                sb2.append(fVar.s() ? " shard" : "");
                sb2.append(" is exhausted");
                throw new ExhaustedPrivateKeyException(sb2.toString());
            }
            int l10 = fVar.l();
            List<u> k10 = fVar.k();
            int i10 = l10;
            while (true) {
                int i11 = i10 - 1;
                if (k10.get(i11).l() != (1 << k10.get(i11).t().c())) {
                    while (i10 < l10) {
                        fVar.u(i10);
                        i10++;
                    }
                } else if (i11 == 0) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("hss private key");
                    sb3.append(fVar.s() ? " shard" : "");
                    sb3.append(" is exhausted the maximum limit for this HSS private key");
                    throw new ExhaustedPrivateKeyException(sb3.toString());
                } else {
                    i10 = i11;
                }
            }
        }
    }

    public static boolean f(g gVar, h hVar, byte[] bArr) {
        int d10 = hVar.d();
        int i10 = d10 + 1;
        if (i10 != gVar.g()) {
            return false;
        }
        w[] wVarArr = new w[i10];
        v[] vVarArr = new v[d10];
        for (int i11 = 0; i11 < d10; i11++) {
            wVarArr[i11] = hVar.c()[i11].b();
            vVarArr[i11] = hVar.c()[i11].a();
        }
        wVarArr[d10] = hVar.b();
        v h10 = gVar.h();
        int i12 = 0;
        while (i12 < d10) {
            if (!m.e(h10, wVarArr[i12], vVarArr[i12].r())) {
                return false;
            }
            try {
                h10 = vVarArr[i12];
                i12++;
            } catch (Exception e10) {
                throw new IllegalStateException(e10.getMessage(), e10);
            }
        }
        return m.e(h10, wVarArr[d10], bArr);
    }
}
