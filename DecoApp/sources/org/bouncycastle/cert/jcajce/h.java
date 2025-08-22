package org.bouncycastle.cert.jcajce;

import java.security.Provider;
import java.security.cert.CertificateException;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.e;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.jcajce.c;

public class h implements e {

    /* renamed from: a  reason: collision with root package name */
    private c f97961a = new c();

    public org.bouncycastle.operator.h a(c1 c1Var) throws OperatorCreationException {
        return this.f97961a.g(c1Var);
    }

    public org.bouncycastle.operator.h b(X509CertificateHolder x509CertificateHolder) throws OperatorCreationException {
        try {
            return this.f97961a.h(x509CertificateHolder);
        } catch (CertificateException e10) {
            throw new OperatorCreationException("Unable to process certificate: " + e10.getMessage(), e10);
        }
    }

    public h c(String str) {
        this.f97961a.l(str);
        return this;
    }

    public h d(Provider provider) {
        this.f97961a.m(provider);
        return this;
    }
}
