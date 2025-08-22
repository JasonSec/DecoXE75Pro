package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.a0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;

class m0 {

    /* renamed from: a  reason: collision with root package name */
    private static final u f99741a = d2.f96091b;

    m0() {
    }

    private static String a(y yVar) {
        return s.I5.T(yVar) ? "MD5" : b.f96700i.T(yVar) ? "SHA1" : d.f96592f.T(yVar) ? "SHA224" : d.f96586c.T(yVar) ? "SHA256" : d.f96588d.T(yVar) ? "SHA384" : d.f96590e.T(yVar) ? "SHA512" : org.bouncycastle.asn1.teletrust.b.f97009c.T(yVar) ? "RIPEMD128" : org.bouncycastle.asn1.teletrust.b.f97008b.T(yVar) ? "RIPEMD160" : org.bouncycastle.asn1.teletrust.b.f97010d.T(yVar) ? "RIPEMD256" : a.f96024b.T(yVar) ? "GOST3411" : yVar.d0();
    }

    static String b(org.bouncycastle.asn1.x509.b bVar) {
        h Q = bVar.Q();
        if (Q != null && !f99741a.S(Q)) {
            if (bVar.J().T(s.f96816i5)) {
                a0 K = a0.K(Q);
                return a(K.J().J()) + "withRSAandMGF1";
            } else if (bVar.J().T(r.V8)) {
                f0 a02 = f0.a0(Q);
                return a(y.e0(a02.c0(0))) + "withECDSA";
            }
        }
        return bVar.J().d0();
    }

    static void c(Signature signature, h hVar) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        if (hVar != null && !f99741a.S(hVar)) {
            AlgorithmParameters instance = AlgorithmParameters.getInstance(signature.getAlgorithm(), signature.getProvider());
            try {
                instance.init(hVar.o().getEncoded());
                if (signature.getAlgorithm().endsWith("MGF1")) {
                    try {
                        signature.setParameter(instance.getParameterSpec(PSSParameterSpec.class));
                    } catch (GeneralSecurityException e10) {
                        throw new SignatureException("Exception extracting parameters: " + e10.getMessage());
                    }
                }
            } catch (IOException e11) {
                throw new SignatureException("IOException decoding parameters: " + e11.getMessage());
            }
        }
    }
}
