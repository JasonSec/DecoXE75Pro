package org.bouncycastle.pqc.jcajce.provider.mceliece;

import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.util.f;

class l {
    l() {
    }

    static b a(String str) {
        if (str.equals("SHA-1")) {
            return new b(org.bouncycastle.asn1.oiw.b.f96700i, d2.f96091b);
        }
        if (str.equals("SHA-224")) {
            return new b(d.f96592f);
        }
        if (str.equals("SHA-256")) {
            return new b(d.f96586c);
        }
        if (str.equals("SHA-384")) {
            return new b(d.f96588d);
        }
        if (str.equals("SHA-512")) {
            return new b(d.f96590e);
        }
        throw new IllegalArgumentException("unrecognised digest algorithm: " + str);
    }

    static s b(b bVar) {
        if (bVar.J().T(org.bouncycastle.asn1.oiw.b.f96700i)) {
            return f.c();
        }
        if (bVar.J().T(d.f96592f)) {
            return f.d();
        }
        if (bVar.J().T(d.f96586c)) {
            return f.e();
        }
        if (bVar.J().T(d.f96588d)) {
            return f.f();
        }
        if (bVar.J().T(d.f96590e)) {
            return f.k();
        }
        throw new IllegalArgumentException("unrecognised OID in digest algorithm identifier: " + bVar.J());
    }
}
