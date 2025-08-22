package org.bouncycastle.pkcs.jcajce;

import java.security.PrivateKey;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.pkcs.l;

public class d extends l {
    public d(PrivateKey privateKey) {
        super(u.K(privateKey.getEncoded()));
    }
}
