package org.bouncycastle.cert.path.validations;

import java.util.Collection;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.path.CertPathValidationException;
import org.bouncycastle.cert.path.c;
import org.bouncycastle.util.m;
import org.bouncycastle.util.q;
import org.bouncycastle.util.s;

public class b implements c {

    /* renamed from: a  reason: collision with root package name */
    private s f98033a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public d f98034b;

    class a implements q {
        a() {
        }

        public Object clone() {
            return this;
        }

        public boolean h8(Object obj) {
            return ((X509CRLHolder) obj).getIssuer().equals(b.this.f98034b);
        }
    }

    public b(d dVar, s sVar) {
        this.f98034b = dVar;
        this.f98033a = sVar;
    }

    public m copy() {
        return new b(this.f98034b, this.f98033a);
    }

    public void d(org.bouncycastle.cert.path.d dVar, X509CertificateHolder x509CertificateHolder) throws CertPathValidationException {
        Collection<X509CRLHolder> b10 = this.f98033a.b(new a());
        if (!b10.isEmpty()) {
            for (X509CRLHolder revokedCertificate : b10) {
                if (revokedCertificate.getRevokedCertificate(x509CertificateHolder.getSerialNumber()) != null) {
                    throw new CertPathValidationException("Certificate revoked");
                }
            }
            this.f98034b = x509CertificateHolder.getSubject();
            return;
        }
        throw new CertPathValidationException("CRL for " + this.f98034b + " not found");
    }

    public void i(m mVar) {
        b bVar = (b) mVar;
        this.f98034b = bVar.f98034b;
        this.f98033a = bVar.f98033a;
    }
}
