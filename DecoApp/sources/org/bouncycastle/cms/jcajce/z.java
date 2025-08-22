package org.bouncycastle.cms.jcajce;

import java.math.BigInteger;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.cms.d1;

public class z extends d1 {
    public z(X509Certificate x509Certificate) {
        this(x509Certificate.getIssuerX500Principal(), x509Certificate.getSerialNumber());
    }

    public z(X500Principal x500Principal, BigInteger bigInteger) {
        super(d.L(x500Principal.getEncoded()), bigInteger);
    }
}
