package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;
import java.util.HashMap;
import java.util.Map;
import jn.a;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.misc.c;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.a0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.spec.h;
import org.bouncycastle.jcajce.util.f;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

class g {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<y, String> f99120a;

    /* renamed from: b  reason: collision with root package name */
    private static final u f99121b = d2.f96091b;

    static {
        HashMap hashMap = new HashMap();
        f99120a = hashMap;
        hashMap.put(a.f92162d, h.f99460b);
        hashMap.put(a.f92163e, h.f99461c);
        hashMap.put(b.f96701j, "SHA1withDSA");
        hashMap.put(r.F9, "SHA1withDSA");
    }

    g() {
    }

    private static String a(y yVar) {
        String e10;
        String e11;
        Provider provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
        if (provider != null && (e11 = e(provider, yVar)) != null) {
            return e11;
        }
        Provider[] providers = Security.getProviders();
        for (int i10 = 0; i10 != providers.length; i10++) {
            Provider provider2 = providers[i10];
            if (provider != provider2 && (e10 = e(provider2, yVar)) != null) {
                return e10;
            }
        }
        return yVar.d0();
    }

    private static String b(y yVar) {
        String a10 = f.a(yVar);
        int indexOf = a10.indexOf(45);
        if (indexOf <= 0 || a10.startsWith("SHA3")) {
            return a10;
        }
        return a10.substring(0, indexOf) + a10.substring(indexOf + 1);
    }

    static String c(org.bouncycastle.asn1.x509.b bVar) {
        org.bouncycastle.asn1.h Q = bVar.Q();
        if (Q != null && !f99121b.S(Q)) {
            if (bVar.J().T(s.f96816i5)) {
                a0 K = a0.K(Q);
                return b(K.J().J()) + "withRSAandMGF1";
            } else if (bVar.J().T(r.V8)) {
                f0 a02 = f0.a0(Q);
                return b((y) a02.c0(0)) + "withECDSA";
            }
        }
        String str = f99120a.get(bVar.J());
        return str != null ? str : a(bVar.J());
    }

    static boolean d(org.bouncycastle.asn1.x509.b bVar) {
        return c.N.T(bVar.J());
    }

    private static String e(Provider provider, y yVar) {
        String property = provider.getProperty("Alg.Alias.Signature." + yVar);
        if (property != null) {
            return property;
        }
        String property2 = provider.getProperty("Alg.Alias.Signature.OID." + yVar);
        if (property2 != null) {
            return property2;
        }
        return null;
    }

    static void f(byte[] bArr, StringBuffer stringBuffer, String str) {
        int length = bArr.length;
        stringBuffer.append("            Signature: ");
        if (length > 20) {
            stringBuffer.append(org.bouncycastle.util.encoders.h.k(bArr, 0, 20));
            stringBuffer.append(str);
            int i10 = 20;
            while (i10 < bArr.length) {
                int length2 = bArr.length - 20;
                stringBuffer.append("                       ");
                stringBuffer.append(i10 < length2 ? org.bouncycastle.util.encoders.h.k(bArr, i10, 20) : org.bouncycastle.util.encoders.h.k(bArr, i10, bArr.length - i10));
                stringBuffer.append(str);
                i10 += 20;
            }
            return;
        }
        stringBuffer.append(org.bouncycastle.util.encoders.h.j(bArr));
        stringBuffer.append(str);
    }

    static void g(Signature signature, org.bouncycastle.asn1.h hVar) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        if (hVar != null && !f99121b.S(hVar)) {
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
