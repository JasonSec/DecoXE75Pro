package org.bouncycastle.jce.provider;

import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Date;
import org.bouncycastle.jcajce.f;
import org.bouncycastle.jcajce.g;
import org.bouncycastle.jcajce.util.d;

class y implements f {

    /* renamed from: a  reason: collision with root package name */
    private final d f99773a;

    /* renamed from: b  reason: collision with root package name */
    private g f99774b;

    /* renamed from: c  reason: collision with root package name */
    private Date f99775c = null;

    public y(d dVar) {
        this.f99773a = dVar;
    }

    public void a(g gVar) {
        this.f99774b = gVar;
        this.f99775c = new Date();
    }

    public void b(boolean z10) throws CertPathValidatorException {
        if (!z10) {
            this.f99774b = null;
            this.f99775c = new Date();
            return;
        }
        throw new CertPathValidatorException("forward checking not supported");
    }

    public void check(Certificate certificate) throws CertPathValidatorException {
        try {
            g gVar = this.f99774b;
            b0.b(gVar, gVar.c(), this.f99775c, this.f99774b.e(), (X509Certificate) certificate, this.f99774b.d(), this.f99774b.f(), this.f99774b.a().getCertificates(), this.f99773a);
        } catch (AnnotatedException e10) {
            throw new CertPathValidatorException(e10.getMessage(), e10.getCause() != null ? e10.getCause() : e10, this.f99774b.a(), this.f99774b.b());
        }
    }

    public void setParameter(String str, Object obj) {
    }
}
