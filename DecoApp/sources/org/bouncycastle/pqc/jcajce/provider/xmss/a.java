package org.bouncycastle.pqc.jcajce.provider.xmss;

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

    static y b(String str) {
        if (str.equals("SHA-256")) {
            return d.f96586c;
        }
        if (str.equals("SHA-512")) {
            return d.f96590e;
        }
        if (str.equals("SHAKE128")) {
            return d.f96606m;
        }
        if (str.equals("SHAKE256")) {
            return d.f96608n;
        }
        throw new IllegalArgumentException("unrecognized digest: " + str);
    }

    public static byte[] c(s sVar) {
        int d10 = d(sVar);
        byte[] bArr = new byte[d10];
        if (sVar instanceof m0) {
            ((m0) sVar).g(bArr, 0, d10);
        } else {
            sVar.doFinal(bArr, 0);
        }
        return bArr;
    }

    public static int d(s sVar) {
        boolean z10 = sVar instanceof m0;
        int e10 = sVar.e();
        return z10 ? e10 * 2 : e10;
    }

    public static String e(y yVar) {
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
