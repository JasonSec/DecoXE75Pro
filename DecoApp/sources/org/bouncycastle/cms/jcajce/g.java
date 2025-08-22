package org.bouncycastle.cms.jcajce;

import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import org.bouncycastle.cms.b2;
import org.bouncycastle.cms.c2;
import org.bouncycastle.cms.d;
import org.bouncycastle.cms.k0;
import org.bouncycastle.cms.w0;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.f;
import org.bouncycastle.operator.p;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private c2 f21967a;

    public g(p pVar) {
        this(pVar, new w0());
    }

    public g(p pVar, k0 k0Var) {
        this.f21967a = new c2(pVar, k0Var);
    }

    public b2 a(f fVar, X509Certificate x509Certificate) throws OperatorCreationException, CertificateEncodingException {
        return b(fVar, new JcaX509CertificateHolder(x509Certificate));
    }

    public b2 b(f fVar, X509CertificateHolder x509CertificateHolder) throws OperatorCreationException {
        return this.f21967a.a(fVar, x509CertificateHolder);
    }

    public b2 c(f fVar, byte[] bArr) throws OperatorCreationException {
        return this.f21967a.b(fVar, bArr);
    }

    public g d(b bVar) {
        this.f21967a.d(bVar);
        return this;
    }

    public g e(boolean z10) {
        this.f21967a.e(z10);
        return this;
    }

    public g f(d dVar) {
        this.f21967a.f(dVar);
        return this;
    }

    public g g(d dVar) {
        this.f21967a.g(dVar);
        return this;
    }
}
