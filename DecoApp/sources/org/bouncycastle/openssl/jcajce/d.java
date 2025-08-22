package org.bouncycastle.openssl.jcajce;

import java.security.PrivateKey;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.openssl.k;
import org.bouncycastle.operator.d0;
import org.bouncycastle.util.io.pem.PemGenerationException;

public class d extends k {
    public d(PrivateKey privateKey, d0 d0Var) throws PemGenerationException {
        super(u.K(privateKey.getEncoded()), d0Var);
    }
}
