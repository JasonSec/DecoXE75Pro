package org.bouncycastle.cert.jcajce;

import java.math.BigInteger;
import java.security.PublicKey;
import java.util.Date;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.cert.g;

public class j extends g {
    public j(X500Principal x500Principal, BigInteger bigInteger, Date date, Date date2, X500Principal x500Principal2, PublicKey publicKey) {
        super(d.L(x500Principal.getEncoded()), bigInteger, date, date2, d.L(x500Principal2.getEncoded()), c1.L(publicKey.getEncoded()));
    }

    public j(d dVar, BigInteger bigInteger, Date date, Date date2, d dVar2, PublicKey publicKey) {
        super(dVar, bigInteger, date, date2, dVar2, c1.L(publicKey.getEncoded()));
    }
}
