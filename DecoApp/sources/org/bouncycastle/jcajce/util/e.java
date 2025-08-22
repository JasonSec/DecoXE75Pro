package org.bouncycastle.jcajce.util;

import java.io.IOException;
import java.security.AlgorithmParameters;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;

public class e {
    private e() {
    }

    public static h a(AlgorithmParameters algorithmParameters) throws IOException {
        try {
            return c0.V(algorithmParameters.getEncoded("ASN.1"));
        } catch (Exception unused) {
            return c0.V(algorithmParameters.getEncoded());
        }
    }

    public static String b(y yVar) {
        return s.I5.T(yVar) ? "MD5" : b.f96700i.T(yVar) ? "SHA1" : d.f96592f.T(yVar) ? "SHA224" : d.f96586c.T(yVar) ? "SHA256" : d.f96588d.T(yVar) ? "SHA384" : d.f96590e.T(yVar) ? "SHA512" : org.bouncycastle.asn1.teletrust.b.f97009c.T(yVar) ? "RIPEMD128" : org.bouncycastle.asn1.teletrust.b.f97008b.T(yVar) ? "RIPEMD160" : org.bouncycastle.asn1.teletrust.b.f97010d.T(yVar) ? "RIPEMD256" : a.f96024b.T(yVar) ? "GOST3411" : yVar.d0();
    }

    public static void c(AlgorithmParameters algorithmParameters, h hVar) throws IOException {
        try {
            algorithmParameters.init(hVar.o().getEncoded(), "ASN.1");
        } catch (Exception unused) {
            algorithmParameters.init(hVar.o().getEncoded());
        }
    }
}
