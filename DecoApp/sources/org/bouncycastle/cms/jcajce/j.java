package org.bouncycastle.cms.jcajce;

import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.f2;
import org.bouncycastle.cms.v0;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.h;
import org.bouncycastle.operator.l;
import org.bouncycastle.operator.p;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private b f21994a = new b();

    private class b {
        private b() {
        }

        /* access modifiers changed from: package-private */
        public h a(PublicKey publicKey) throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.c().e(publicKey);
        }

        /* access modifiers changed from: package-private */
        public h b(X509Certificate x509Certificate) throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.c().f(x509Certificate);
        }

        /* access modifiers changed from: package-private */
        public h c(X509CertificateHolder x509CertificateHolder) throws OperatorCreationException, CertificateException {
            return new org.bouncycastle.operator.jcajce.c().h(x509CertificateHolder);
        }

        /* access modifiers changed from: package-private */
        public p d() throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.d().b();
        }
    }

    private class c extends b {

        /* renamed from: b  reason: collision with root package name */
        private final String f21996b;

        public c(String str) {
            super();
            this.f21996b = str;
        }

        /* access modifiers changed from: package-private */
        public h a(PublicKey publicKey) throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.c().l(this.f21996b).e(publicKey);
        }

        /* access modifiers changed from: package-private */
        public h b(X509Certificate x509Certificate) throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.c().l(this.f21996b).f(x509Certificate);
        }

        /* access modifiers changed from: package-private */
        public h c(X509CertificateHolder x509CertificateHolder) throws OperatorCreationException, CertificateException {
            return new org.bouncycastle.operator.jcajce.c().l(this.f21996b).h(x509CertificateHolder);
        }

        /* access modifiers changed from: package-private */
        public p d() throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.d().d(this.f21996b).b();
        }
    }

    private class d extends b {

        /* renamed from: b  reason: collision with root package name */
        private final Provider f21998b;

        public d(Provider provider) {
            super();
            this.f21998b = provider;
        }

        /* access modifiers changed from: package-private */
        public h a(PublicKey publicKey) throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.c().m(this.f21998b).e(publicKey);
        }

        /* access modifiers changed from: package-private */
        public h b(X509Certificate x509Certificate) throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.c().m(this.f21998b).f(x509Certificate);
        }

        /* access modifiers changed from: package-private */
        public h c(X509CertificateHolder x509CertificateHolder) throws OperatorCreationException, CertificateException {
            return new org.bouncycastle.operator.jcajce.c().m(this.f21998b).h(x509CertificateHolder);
        }

        /* access modifiers changed from: package-private */
        public p d() throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.d().e(this.f21998b).b();
        }
    }

    public f2 a(PublicKey publicKey) throws OperatorCreationException {
        return new f2(new v0(), new l(), this.f21994a.a(publicKey), this.f21994a.d());
    }

    public f2 b(X509Certificate x509Certificate) throws OperatorCreationException {
        return new f2(new v0(), new l(), this.f21994a.b(x509Certificate), this.f21994a.d());
    }

    public f2 c(X509CertificateHolder x509CertificateHolder) throws OperatorCreationException, CertificateException {
        return new f2(new v0(), new l(), this.f21994a.c(x509CertificateHolder), this.f21994a.d());
    }

    public j d(String str) {
        this.f21994a = new c(str);
        return this;
    }

    public j e(Provider provider) {
        this.f21994a = new d(provider);
        return this;
    }
}
