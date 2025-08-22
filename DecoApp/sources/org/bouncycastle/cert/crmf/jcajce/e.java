package org.bouncycastle.cert.crmf.jcajce;

import java.security.PrivateKey;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.cert.crmf.j;

public class e extends j {
    public e(PrivateKey privateKey, X500Principal x500Principal) {
        this(privateKey, d.L(x500Principal.getEncoded()));
    }

    public e(PrivateKey privateKey, d dVar) {
        this(privateKey, new b0(dVar));
    }

    public e(PrivateKey privateKey, b0 b0Var) {
        super(u.K(privateKey.getEncoded()), b0Var);
    }
}
