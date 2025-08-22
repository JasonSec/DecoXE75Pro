package org.bouncycastle.cert.jcajce;

import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.cert.b;

public class c extends b {
    public c(X509Certificate x509Certificate) {
        this(x509Certificate.getIssuerX500Principal());
    }

    public c(X500Principal x500Principal) {
        super(d.L(x500Principal.getEncoded()));
    }
}
