package org.bouncycastle.operator.bc;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.h;

public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    protected l f101024a = j.f101034b;

    class a implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ X509CertificateHolder f101025a;

        a(X509CertificateHolder x509CertificateHolder) {
            this.f101025a = x509CertificateHolder;
        }

        public org.bouncycastle.operator.g a(org.bouncycastle.asn1.x509.b bVar) throws OperatorCreationException {
            try {
                return new c(bVar, g.this.d(bVar, g.this.f(this.f101025a.getSubjectPublicKeyInfo())));
            } catch (IOException e10) {
                throw new OperatorCreationException("exception on setup: " + e10, e10);
            }
        }

        public X509CertificateHolder b() {
            return this.f101025a;
        }

        public boolean c() {
            return true;
        }
    }

    class b implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ org.bouncycastle.crypto.params.c f101027a;

        b(org.bouncycastle.crypto.params.c cVar) {
            this.f101027a = cVar;
        }

        public org.bouncycastle.operator.g a(org.bouncycastle.asn1.x509.b bVar) throws OperatorCreationException {
            return new c(bVar, g.this.d(bVar, this.f101027a));
        }

        public X509CertificateHolder b() {
            return null;
        }

        public boolean c() {
            return false;
        }
    }

    private class c implements org.bouncycastle.operator.g {

        /* renamed from: a  reason: collision with root package name */
        private t f101029a;

        /* renamed from: b  reason: collision with root package name */
        private org.bouncycastle.asn1.x509.b f101030b;

        c(org.bouncycastle.asn1.x509.b bVar, t tVar) {
            this.f101030b = bVar;
            this.f101029a = tVar;
        }

        public org.bouncycastle.asn1.x509.b a() {
            return this.f101030b;
        }

        public OutputStream getOutputStream() {
            t tVar = this.f101029a;
            if (tVar != null) {
                return tVar;
            }
            throw new IllegalStateException("verifier not initialised");
        }

        public boolean verify(byte[] bArr) {
            return this.f101029a.c(bArr);
        }
    }

    /* access modifiers changed from: private */
    public t d(org.bouncycastle.asn1.x509.b bVar, org.bouncycastle.crypto.params.c cVar) throws OperatorCreationException {
        e0 e10 = e(bVar);
        e10.a(false, cVar);
        return new t(e10);
    }

    public h b(X509CertificateHolder x509CertificateHolder) throws OperatorCreationException {
        return new a(x509CertificateHolder);
    }

    public h c(org.bouncycastle.crypto.params.c cVar) throws OperatorCreationException {
        return new b(cVar);
    }

    /* access modifiers changed from: protected */
    public abstract e0 e(org.bouncycastle.asn1.x509.b bVar) throws OperatorCreationException;

    /* access modifiers changed from: protected */
    public abstract org.bouncycastle.crypto.params.c f(c1 c1Var) throws IOException;
}
