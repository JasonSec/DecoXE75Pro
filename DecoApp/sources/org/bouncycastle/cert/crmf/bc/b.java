package org.bouncycastle.cert.crmf.bc;

import gn.m;
import java.io.IOException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.cert.crmf.CRMFException;
import org.bouncycastle.cert.crmf.f;
import org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.operator.d0;
import org.bouncycastle.operator.x;

public class b extends f {
    public b(x xVar, d0 d0Var) {
        super(xVar, d0Var);
    }

    public m f(X509Certificate x509Certificate) throws CertificateEncodingException, CRMFException {
        return b(new JcaX509CertificateHolder(x509Certificate));
    }

    public m g(c cVar) throws CRMFException, IOException {
        return a(org.bouncycastle.crypto.util.m.a(cVar));
    }
}
