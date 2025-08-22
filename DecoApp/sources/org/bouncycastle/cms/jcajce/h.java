package org.bouncycastle.cms.jcajce;

import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.f2;
import org.bouncycastle.cms.j0;
import org.bouncycastle.cms.v0;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.g0;
import org.bouncycastle.operator.l;
import org.bouncycastle.operator.p;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private b f21968a = new b();

    /* renamed from: b  reason: collision with root package name */
    private p f21969b;

    /* renamed from: c  reason: collision with root package name */
    private j0 f21970c = new v0();

    /* renamed from: d  reason: collision with root package name */
    private g0 f21971d = new l();

    private class b {
        private b() {
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.operator.h a(PublicKey publicKey) throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.c().e(publicKey);
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.operator.h b(X509Certificate x509Certificate) throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.c().f(x509Certificate);
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.operator.h c(X509CertificateHolder x509CertificateHolder) throws OperatorCreationException, CertificateException {
            return new org.bouncycastle.operator.jcajce.c().h(x509CertificateHolder);
        }

        /* access modifiers changed from: package-private */
        public p d() throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.d().b();
        }
    }

    private class c extends b {

        /* renamed from: b  reason: collision with root package name */
        private final String f21973b;

        public c(String str) {
            super();
            this.f21973b = str;
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.operator.h a(PublicKey publicKey) throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.c().l(this.f21973b).e(publicKey);
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.operator.h b(X509Certificate x509Certificate) throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.c().l(this.f21973b).f(x509Certificate);
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.operator.h c(X509CertificateHolder x509CertificateHolder) throws OperatorCreationException, CertificateException {
            return new org.bouncycastle.operator.jcajce.c().l(this.f21973b).h(x509CertificateHolder);
        }

        /* access modifiers changed from: package-private */
        public p d() throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.d().d(this.f21973b).b();
        }
    }

    private class d extends b {

        /* renamed from: b  reason: collision with root package name */
        private final Provider f21975b;

        public d(Provider provider) {
            super();
            this.f21975b = provider;
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.operator.h a(PublicKey publicKey) throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.c().m(this.f21975b).e(publicKey);
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.operator.h b(X509Certificate x509Certificate) throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.c().m(this.f21975b).f(x509Certificate);
        }

        /* access modifiers changed from: package-private */
        public org.bouncycastle.operator.h c(X509CertificateHolder x509CertificateHolder) throws OperatorCreationException, CertificateException {
            return new org.bouncycastle.operator.jcajce.c().m(this.f21975b).h(x509CertificateHolder);
        }

        /* access modifiers changed from: package-private */
        public p d() throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.d().e(this.f21975b).b();
        }
    }

    public h(p pVar) {
        this.f21969b = pVar;
    }

    public f2 a(PublicKey publicKey) throws OperatorCreationException {
        return new f2(this.f21970c, this.f21971d, this.f21968a.a(publicKey), this.f21969b);
    }

    public f2 b(X509Certificate x509Certificate) throws OperatorCreationException {
        return new f2(this.f21970c, this.f21971d, this.f21968a.b(x509Certificate), this.f21969b);
    }

    public f2 c(X509CertificateHolder x509CertificateHolder) throws OperatorCreationException, CertificateException {
        return new f2(this.f21970c, this.f21971d, this.f21968a.c(x509CertificateHolder), this.f21969b);
    }

    public h d(String str) {
        this.f21968a = new c(str);
        return this;
    }

    public h e(Provider provider) {
        this.f21968a = new d(provider);
        return this;
    }

    public h f(g0 g0Var) {
        this.f21971d = g0Var;
        return this;
    }

    public h g(j0 j0Var) {
        this.f21970c = j0Var;
        return this;
    }
}
