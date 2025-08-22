package org.bouncycastle.cert.jcajce;

import java.math.BigInteger;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Date;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.j1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.j;

public class l extends j {
    public l(X509Certificate x509Certificate) throws CertificateEncodingException {
        super(new JcaX509CertificateHolder(x509Certificate));
    }

    public l(X509Certificate x509Certificate, BigInteger bigInteger, Date date, Date date2, X500Principal x500Principal, PublicKey publicKey) {
        this(x509Certificate.getSubjectX500Principal(), bigInteger, date, date2, x500Principal, publicKey);
    }

    public l(X509Certificate x509Certificate, BigInteger bigInteger, Date date, Date date2, d dVar, PublicKey publicKey) {
        this(d.L(x509Certificate.getSubjectX500Principal().getEncoded()), bigInteger, date, date2, dVar, publicKey);
    }

    public l(X500Principal x500Principal, BigInteger bigInteger, Date date, Date date2, X500Principal x500Principal2, PublicKey publicKey) {
        super(d.L(x500Principal.getEncoded()), bigInteger, date, date2, d.L(x500Principal2.getEncoded()), c1.L(publicKey.getEncoded()));
    }

    public l(d dVar, BigInteger bigInteger, Date date, Date date2, d dVar2, PublicKey publicKey) {
        super(dVar, bigInteger, date, date2, dVar2, c1.L(publicKey.getEncoded()));
    }

    public l(d dVar, BigInteger bigInteger, j1 j1Var, j1 j1Var2, d dVar2, PublicKey publicKey) {
        super(dVar, bigInteger, j1Var, j1Var2, dVar2, c1.L(publicKey.getEncoded()));
    }

    public l r(y yVar, boolean z10, X509Certificate x509Certificate) throws CertificateEncodingException {
        f(yVar, z10, new JcaX509CertificateHolder(x509Certificate));
        return this;
    }
}
