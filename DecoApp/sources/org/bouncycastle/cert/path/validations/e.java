package org.bouncycastle.cert.path.validations;

import org.bouncycastle.asn1.x509.k0;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.path.CertPathValidationException;
import org.bouncycastle.cert.path.c;
import org.bouncycastle.cert.path.d;
import org.bouncycastle.util.m;

public class e implements c {

    /* renamed from: a  reason: collision with root package name */
    private boolean f98042a;

    public e() {
        this(true);
    }

    public e(boolean z10) {
        this.f98042a = z10;
    }

    public m copy() {
        return new e(this.f98042a);
    }

    public void d(d dVar, X509CertificateHolder x509CertificateHolder) throws CertPathValidationException {
        dVar.a(y.f97628f);
        if (!dVar.c()) {
            k0 J = k0.J(x509CertificateHolder.getExtensions());
            if (J != null) {
                if (!J.Q(4)) {
                    throw new CertPathValidationException("Issuer certificate KeyUsage extension does not permit key signing");
                }
            } else if (this.f98042a) {
                throw new CertPathValidationException("KeyUsage extension not present in CA certificate");
            }
        }
    }

    public void i(m mVar) {
        this.f98042a = ((e) mVar).f98042a;
    }
}
