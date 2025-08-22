package org.bouncycastle.cms;

import org.bouncycastle.asn1.cms.d0;
import org.bouncycastle.asn1.cms.n0;
import org.bouncycastle.asn1.cms.y;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class j1 extends x1 {

    /* renamed from: h  reason: collision with root package name */
    private d0 f21919h;

    j1(d0 d0Var, b bVar, i0 i0Var, a aVar) {
        super(d0Var.L(), bVar, i0Var, aVar);
        h1 h1Var;
        this.f21919h = d0Var;
        n0 Q = d0Var.Q();
        boolean L = Q.L();
        h J = Q.J();
        if (L) {
            h1Var = new h1(z.Z(J).b0());
        } else {
            y J2 = y.J(J);
            h1Var = new h1(J2.K(), J2.L().c0());
        }
        this.f22215a = h1Var;
    }

    /* access modifiers changed from: protected */
    public z1 k(u1 u1Var) throws CMSException {
        return ((g1) u1Var).a(this.f22216b, this.f22217c, this.f21919h.J().b0());
    }
}
