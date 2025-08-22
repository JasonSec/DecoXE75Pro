package org.bouncycastle.cert.jcajce;

import java.security.cert.CRLException;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import java.util.Date;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.cert.i;

public class k extends i {
    public k(X509CRL x509crl) throws CRLException {
        super(new JcaX509CRLHolder(x509crl));
    }

    public k(X509Certificate x509Certificate, Date date) {
        this(x509Certificate.getSubjectX500Principal(), date);
    }

    public k(X500Principal x500Principal, Date date) {
        super(d.L(x500Principal.getEncoded()), date);
    }
}
