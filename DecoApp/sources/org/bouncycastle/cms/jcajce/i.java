package org.bouncycastle.cms.jcajce;

import java.security.PrivateKey;
import java.security.Provider;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import org.bouncycastle.cms.b2;
import org.bouncycastle.cms.c2;
import org.bouncycastle.cms.x0;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.f;
import org.bouncycastle.operator.p;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private b f21981a = new b();

    /* renamed from: b  reason: collision with root package name */
    private boolean f21982b;

    /* renamed from: c  reason: collision with root package name */
    private org.bouncycastle.cms.d f21983c;

    /* renamed from: d  reason: collision with root package name */
    private org.bouncycastle.cms.d f21984d;

    /* renamed from: e  reason: collision with root package name */
    private org.bouncycastle.asn1.x509.b f21985e;

    private class b {
        private b() {
        }

        /* access modifiers changed from: package-private */
        public f a(String str, PrivateKey privateKey) throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.b(str).b(a.a(privateKey));
        }

        /* access modifiers changed from: package-private */
        public p b() throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.d().b();
        }
    }

    private class c extends b {

        /* renamed from: b  reason: collision with root package name */
        private final String f21987b;

        public c(String str) {
            super();
            this.f21987b = str;
        }

        /* access modifiers changed from: package-private */
        public f a(String str, PrivateKey privateKey) throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.b(str).f(this.f21987b).b(a.a(privateKey));
        }

        /* access modifiers changed from: package-private */
        public p b() throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.d().d(this.f21987b).b();
        }
    }

    private class d extends b {

        /* renamed from: b  reason: collision with root package name */
        private final Provider f21989b;

        public d(Provider provider) {
            super();
            this.f21989b = provider;
        }

        /* access modifiers changed from: package-private */
        public f a(String str, PrivateKey privateKey) throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.b(str).g(this.f21989b).b(a.a(privateKey));
        }

        /* access modifiers changed from: package-private */
        public p b() throws OperatorCreationException {
            return new org.bouncycastle.operator.jcajce.d().e(this.f21989b).b();
        }
    }

    private c2 d() throws OperatorCreationException {
        c2 c2Var = new c2(this.f21981a.b());
        c2Var.e(this.f21982b);
        c2Var.d(this.f21985e);
        c2Var.f(this.f21983c);
        c2Var.g(this.f21984d);
        return c2Var;
    }

    public b2 a(String str, PrivateKey privateKey, X509Certificate x509Certificate) throws OperatorCreationException, CertificateEncodingException {
        return d().a(this.f21981a.a(str, a.a(privateKey)), new JcaX509CertificateHolder(x509Certificate));
    }

    public b2 b(String str, PrivateKey privateKey, X509CertificateHolder x509CertificateHolder) throws OperatorCreationException {
        return d().a(this.f21981a.a(str, a.a(privateKey)), x509CertificateHolder);
    }

    public b2 c(String str, PrivateKey privateKey, byte[] bArr) throws OperatorCreationException {
        return d().b(this.f21981a.a(str, a.a(privateKey)), bArr);
    }

    public i e(org.bouncycastle.asn1.x509.b bVar) {
        this.f21985e = bVar;
        return this;
    }

    public i f(boolean z10) {
        this.f21982b = z10;
        return this;
    }

    public i g(String str) throws OperatorCreationException {
        this.f21981a = new c(str);
        return this;
    }

    public i h(Provider provider) throws OperatorCreationException {
        this.f21981a = new d(provider);
        return this;
    }

    public i i(org.bouncycastle.asn1.cms.b bVar) {
        this.f21983c = new x0(bVar);
        return this;
    }

    public i j(org.bouncycastle.cms.d dVar) {
        this.f21983c = dVar;
        return this;
    }

    public i k(org.bouncycastle.cms.d dVar) {
        this.f21984d = dVar;
        return this;
    }
}
