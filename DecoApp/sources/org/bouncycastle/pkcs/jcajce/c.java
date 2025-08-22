package org.bouncycastle.pkcs.jcajce;

import java.io.IOException;
import java.security.PrivateKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.operator.d0;
import org.bouncycastle.pkcs.PKCSIOException;
import org.bouncycastle.pkcs.i;

public class c extends i {
    public c(PrivateKey privateKey) {
        super(u.K(privateKey.getEncoded()));
    }

    public c(PrivateKey privateKey, d0 d0Var) {
        super(u.K(privateKey.getEncoded()), d0Var);
    }

    public c(X509Certificate x509Certificate) throws IOException {
        super(c(x509Certificate));
    }

    private static o c(X509Certificate x509Certificate) throws IOException {
        try {
            return o.K(x509Certificate.getEncoded());
        } catch (CertificateEncodingException e10) {
            throw new PKCSIOException("cannot encode certificate: " + e10.getMessage(), e10);
        }
    }
}
