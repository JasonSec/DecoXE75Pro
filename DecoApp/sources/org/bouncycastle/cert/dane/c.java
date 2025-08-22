package org.bouncycastle.cert.dane;

import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.o;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private final g f97932a;

    public c(o oVar) {
        this.f97932a = new g(oVar);
    }

    public b a(String str, int i10, X509CertificateHolder x509CertificateHolder) throws DANEException {
        if (i10 < 0 || i10 > 3) {
            throw new DANEException("unknown certificate usage: " + i10);
        }
        return new b(this.f97932a.a(str).a(), new byte[]{(byte) i10, 0, 0}, x509CertificateHolder);
    }

    public b b(String str, X509CertificateHolder x509CertificateHolder) throws DANEException {
        return a(str, 3, x509CertificateHolder);
    }
}
