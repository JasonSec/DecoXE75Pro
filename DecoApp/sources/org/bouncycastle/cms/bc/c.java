package org.bouncycastle.cms.bc;

import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.f2;
import org.bouncycastle.cms.j0;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.bc.o;
import org.bouncycastle.operator.g0;
import org.bouncycastle.operator.n;
import org.bouncycastle.operator.p;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private o f21773a = new o();

    /* renamed from: b  reason: collision with root package name */
    private p f21774b;

    /* renamed from: c  reason: collision with root package name */
    private j0 f21775c;

    /* renamed from: d  reason: collision with root package name */
    private g0 f21776d;

    public c(j0 j0Var, g0 g0Var, n nVar, p pVar) {
        this.f21775c = j0Var;
        this.f21776d = g0Var;
        this.f21774b = pVar;
    }

    public f2 a(X509CertificateHolder x509CertificateHolder) throws OperatorCreationException {
        return new f2(this.f21775c, this.f21776d, this.f21773a.b(x509CertificateHolder), this.f21774b);
    }

    public f2 b(org.bouncycastle.crypto.params.c cVar) throws OperatorCreationException {
        return new f2(this.f21775c, this.f21776d, this.f21773a.c(cVar), this.f21774b);
    }
}
