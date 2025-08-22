package org.bouncycastle.pqc.jcajce.provider.qtesla;

import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.digests.j0;
import org.bouncycastle.crypto.m0;
import org.bouncycastle.crypto.s;

class a {
    a() {
    }

    static s a(y yVar) {
        if (yVar.T(d.f96586c)) {
            return new e0();
        }
        if (yVar.T(d.f96590e)) {
            return new h0();
        }
        if (yVar.T(d.f96606m)) {
            return new j0(128);
        }
        if (yVar.T(d.f96608n)) {
            return new j0(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + yVar);
    }

    public static byte[] b(s sVar) {
        int c10 = c(sVar);
        byte[] bArr = new byte[c10];
        if (sVar instanceof m0) {
            ((m0) sVar).g(bArr, 0, c10);
        } else {
            sVar.doFinal(bArr, 0);
        }
        return bArr;
    }

    public static int c(s sVar) {
        boolean z10 = sVar instanceof m0;
        int e10 = sVar.e();
        return z10 ? e10 * 2 : e10;
    }
}
