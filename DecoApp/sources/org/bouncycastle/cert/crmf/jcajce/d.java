package org.bouncycastle.cert.crmf.jcajce;

import gn.m;
import java.security.PrivateKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.cert.crmf.CRMFException;
import org.bouncycastle.cert.crmf.f;
import org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import org.bouncycastle.operator.d0;
import org.bouncycastle.operator.x;

public class d extends f {
    public d(x xVar, d0 d0Var) {
        super(xVar, d0Var);
    }

    public m f(PrivateKey privateKey) throws CertificateEncodingException, CRMFException {
        return a(u.K(privateKey.getEncoded()));
    }

    public m g(X509Certificate x509Certificate) throws CertificateEncodingException, CRMFException {
        return b(new JcaX509CertificateHolder(x509Certificate));
    }
}
