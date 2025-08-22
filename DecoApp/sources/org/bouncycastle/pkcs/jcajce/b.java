package org.bouncycastle.pkcs.jcajce;

import java.security.PublicKey;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.pkcs.c;

public class b extends c {
    public b(X500Principal x500Principal, PublicKey publicKey) {
        super(d.L(x500Principal.getEncoded()), c1.L(publicKey.getEncoded()));
    }

    public b(d dVar, PublicKey publicKey) {
        super(dVar, c1.L(publicKey.getEncoded()));
    }
}
