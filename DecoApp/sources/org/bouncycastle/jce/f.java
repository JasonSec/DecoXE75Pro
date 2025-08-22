package org.bouncycastle.jce;

import java.io.IOException;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.pkcs.g;
import org.bouncycastle.asn1.pkcs.n;
import org.bouncycastle.asn1.pkcs.t;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;

public class f {
    private static byte[] a(y yVar, byte[] bArr, int i10, char[] cArr, byte[] bArr2, String str) throws Exception {
        SecretKeyFactory instance = SecretKeyFactory.getInstance(yVar.d0(), str);
        PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(bArr, i10);
        SecretKey generateSecret = instance.generateSecret(new PBEKeySpec(cArr));
        Mac instance2 = Mac.getInstance(yVar.d0(), str);
        instance2.init(generateSecret, pBEParameterSpec);
        instance2.update(bArr2);
        return instance2.doFinal();
    }

    public static byte[] b(byte[] bArr) throws IOException {
        return t.K(bArr).G(j.f96487a);
    }

    public static byte[] c(byte[] bArr, char[] cArr, String str) throws IOException {
        t K = t.K(bArr);
        g J = K.J();
        g gVar = new g(J.K(), new f2(c0.V(z.Z(J.J()).b0()).G(j.f96487a)));
        n L = K.L();
        try {
            int intValue = L.K().intValue();
            return new t(gVar, new n(new org.bouncycastle.asn1.x509.t(new b(L.L().J().J(), d2.f96091b), a(L.L().J().J(), L.Q(), intValue, cArr, z.Z(gVar.J()).b0(), str)), L.Q(), intValue)).G(j.f96487a);
        } catch (Exception e10) {
            throw new IOException("error constructing MAC: " + e10.toString());
        }
    }
}
