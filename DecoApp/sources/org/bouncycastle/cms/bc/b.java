package org.bouncycastle.cms.bc;

import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.f2;
import org.bouncycastle.cms.j0;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.bc.n;
import org.bouncycastle.operator.g0;
import org.bouncycastle.operator.p;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private n f21769a;

    /* renamed from: b  reason: collision with root package name */
    private p f21770b;

    /* renamed from: c  reason: collision with root package name */
    private j0 f21771c;

    /* renamed from: d  reason: collision with root package name */
    private g0 f21772d;

    public b(j0 j0Var, g0 g0Var, org.bouncycastle.operator.n nVar, p pVar) {
        this.f21771c = j0Var;
        this.f21772d = g0Var;
        this.f21769a = new n(nVar);
        this.f21770b = pVar;
    }

    public f2 a(X509CertificateHolder x509CertificateHolder) throws OperatorCreationException {
        return new f2(this.f21771c, this.f21772d, this.f21769a.b(x509CertificateHolder), this.f21770b);
    }

    public f2 b(c cVar) throws OperatorCreationException {
        return new f2(this.f21771c, this.f21772d, this.f21769a.c(cVar), this.f21770b);
    }
}
