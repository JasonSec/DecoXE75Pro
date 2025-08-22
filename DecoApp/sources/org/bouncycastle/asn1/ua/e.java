package org.bouncycastle.asn1.ua;

import java.math.BigInteger;
import java.util.Random;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;

public abstract class e {
    public static i a(org.bouncycastle.math.ec.e eVar, byte[] bArr) {
        f fVar;
        f n10 = eVar.n(BigInteger.valueOf((long) (bArr[bArr.length - 1] & 1)));
        f n11 = eVar.n(new BigInteger(1, bArr));
        if (!d(n11).equals(eVar.o())) {
            n11 = n11.b();
        }
        if (n11.j()) {
            fVar = eVar.q().o();
        } else {
            f c10 = c(eVar, n11.p().h().k(eVar.q()).a(eVar.o()).a(n11));
            if (c10 != null) {
                if (!d(c10).equals(n10)) {
                    c10 = c10.b();
                }
                fVar = n11.k(c10);
            } else {
                fVar = null;
            }
        }
        if (fVar != null) {
            return eVar.I(n11.v(), fVar.v());
        }
        throw new IllegalArgumentException("Invalid point compression");
    }

    public static byte[] b(i iVar) {
        i B = iVar.B();
        f f10 = B.f();
        byte[] e10 = f10.e();
        if (!f10.j()) {
            if (d(B.g().d(f10)).i()) {
                int length = e10.length - 1;
                e10[length] = (byte) (e10[length] | 1);
            } else {
                int length2 = e10.length - 1;
                e10[length2] = (byte) (e10[length2] & 254);
            }
        }
        return e10;
    }

    private static f c(org.bouncycastle.math.ec.e eVar, f fVar) {
        f fVar2;
        if (fVar.j()) {
            return fVar;
        }
        f n10 = eVar.n(d.f100194a);
        Random random = new Random();
        int g10 = fVar.g();
        do {
            f n11 = eVar.n(new BigInteger(g10, random));
            f fVar3 = fVar;
            fVar2 = n10;
            for (int i10 = 1; i10 <= g10 - 1; i10++) {
                f p10 = fVar3.p();
                fVar2 = fVar2.p().a(p10.k(n11));
                fVar3 = p10.a(fVar);
            }
            if (!fVar3.j()) {
                return null;
            }
        } while (fVar2.p().a(fVar2).j());
        return fVar2;
    }

    private static f d(f fVar) {
        f fVar2 = fVar;
        for (int i10 = 1; i10 < fVar.g(); i10++) {
            fVar2 = fVar2.p().a(fVar);
        }
        return fVar2;
    }
}
