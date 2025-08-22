package org.bouncycastle.cert.path.validations;

import java.math.BigInteger;
import org.bouncycastle.asn1.x509.j;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.path.CertPathValidationException;
import org.bouncycastle.cert.path.c;
import org.bouncycastle.cert.path.d;
import org.bouncycastle.util.b;
import org.bouncycastle.util.m;

public class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private boolean f98030a;

    /* renamed from: b  reason: collision with root package name */
    private Integer f98031b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f98032c;

    public a() {
        this(true);
    }

    public a(boolean z10) {
        this.f98030a = true;
        this.f98031b = null;
        this.f98032c = z10;
    }

    public m copy() {
        a aVar = new a();
        aVar.f98032c = this.f98032c;
        aVar.f98030a = this.f98030a;
        aVar.f98031b = this.f98031b;
        return aVar;
    }

    public void d(d dVar, X509CertificateHolder x509CertificateHolder) throws CertPathValidationException {
        BigInteger Q;
        dVar.a(y.f97632j);
        if (this.f98030a) {
            j J = j.J(x509CertificateHolder.getExtensions());
            this.f98030a = (J != null && J.S()) || (J == null && !this.f98032c);
            if (this.f98031b != null && !x509CertificateHolder.getSubject().equals(x509CertificateHolder.getIssuer())) {
                if (this.f98031b.intValue() >= 0) {
                    this.f98031b = org.bouncycastle.util.j.g(this.f98031b.intValue() - 1);
                } else {
                    throw new CertPathValidationException("Basic constraints violated: path length exceeded");
                }
            }
            if (J != null && (Q = J.Q()) != null) {
                int l10 = b.l(Q);
                Integer num = this.f98031b;
                if (num != null) {
                    l10 = Math.min(l10, num.intValue());
                }
                this.f98031b = org.bouncycastle.util.j.g(l10);
                return;
            }
            return;
        }
        throw new CertPathValidationException("Basic constraints violated: issuer is not a CA");
    }

    public void i(m mVar) {
        a aVar = (a) mVar;
        this.f98032c = aVar.f98032c;
        this.f98030a = aVar.f98030a;
        this.f98031b = aVar.f98031b;
    }
}
