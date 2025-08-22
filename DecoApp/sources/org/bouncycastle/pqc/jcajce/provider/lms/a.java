package org.bouncycastle.pqc.jcajce.provider.lms;

import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.m0;
import org.bouncycastle.crypto.s;

class a {
    a() {
    }

    public static byte[] a(s sVar) {
        int b10 = b(sVar);
        byte[] bArr = new byte[b10];
        if (sVar instanceof m0) {
            ((m0) sVar).g(bArr, 0, b10);
        } else {
            sVar.doFinal(bArr, 0);
        }
        return bArr;
    }

    public static int b(s sVar) {
        boolean z10 = sVar instanceof m0;
        int e10 = sVar.e();
        return z10 ? e10 * 2 : e10;
    }

    public static String c(y yVar) {
        if (yVar.T(d.f96586c)) {
            return "SHA256";
        }
        if (yVar.T(d.f96590e)) {
            return "SHA512";
        }
        if (yVar.T(d.f96606m)) {
            return "SHAKE128";
        }
        if (yVar.T(d.f96608n)) {
            return "SHAKE256";
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + yVar);
    }
}
