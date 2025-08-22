package org.bouncycastle.cms.bc;

import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.f2;
import org.bouncycastle.cms.j0;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.bc.s;
import org.bouncycastle.operator.g0;
import org.bouncycastle.operator.p;

public class n {

    /* renamed from: a  reason: collision with root package name */
    private s f21790a;

    /* renamed from: b  reason: collision with root package name */
    private p f21791b;

    /* renamed from: c  reason: collision with root package name */
    private j0 f21792c;

    /* renamed from: d  reason: collision with root package name */
    private g0 f21793d;

    public n(j0 j0Var, g0 g0Var, org.bouncycastle.operator.n nVar, p pVar) {
        this.f21792c = j0Var;
        this.f21793d = g0Var;
        this.f21790a = new s(nVar);
        this.f21791b = pVar;
    }

    public f2 a(X509CertificateHolder x509CertificateHolder) throws OperatorCreationException {
        return new f2(this.f21792c, this.f21793d, this.f21790a.b(x509CertificateHolder), this.f21791b);
    }

    public f2 b(c cVar) throws OperatorCreationException {
        return new f2(this.f21792c, this.f21793d, this.f21790a.c(cVar), this.f21791b);
    }
}
