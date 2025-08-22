package org.bouncycastle.cert.selector.jcajce;

import java.math.BigInteger;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cert.selector.d;

public class c extends d {
    public c(X509Certificate x509Certificate) {
        super(f(x509Certificate.getIssuerX500Principal()), x509Certificate.getSerialNumber(), g(x509Certificate));
    }

    public c(X500Principal x500Principal, BigInteger bigInteger) {
        super(f(x500Principal), bigInteger);
    }

    public c(X500Principal x500Principal, BigInteger bigInteger, byte[] bArr) {
        super(f(x500Principal), bigInteger, bArr);
    }

    private static org.bouncycastle.asn1.x500.d f(X500Principal x500Principal) {
        if (x500Principal == null) {
            return null;
        }
        return org.bouncycastle.asn1.x500.d.L(x500Principal.getEncoded());
    }

    private static byte[] g(X509Certificate x509Certificate) {
        byte[] extensionValue = x509Certificate.getExtensionValue(y.f97627e.d0());
        if (extensionValue != null) {
            return z.Z(z.Z(extensionValue).b0()).b0();
        }
        return null;
    }
}
