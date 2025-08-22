package org.bouncycastle.cms;

import java.io.IOException;
import java.util.List;
import org.bouncycastle.asn1.cms.b0;
import org.bouncycastle.asn1.cms.c0;
import org.bouncycastle.asn1.cms.f0;
import org.bouncycastle.asn1.cms.h0;
import org.bouncycastle.asn1.cms.m0;
import org.bouncycastle.asn1.cms.y;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class f1 extends x1 {

    /* renamed from: h  reason: collision with root package name */
    private c0 f21883h;

    /* renamed from: i  reason: collision with root package name */
    private z f21884i;

    f1(c0 c0Var, v1 v1Var, z zVar, b bVar, i0 i0Var, a aVar) {
        super(c0Var.L(), bVar, i0Var, aVar);
        this.f21883h = c0Var;
        this.f22215a = v1Var;
        this.f21884i = zVar;
    }

    private c1 m(l1 l1Var) throws CMSException {
        throw new CMSException("No support for 'originator' as IssuerAndSerialNumber or SubjectKeyIdentifier");
    }

    private c1 n(b bVar, h0 h0Var) {
        return new c1(bVar, h0Var.Q().Z());
    }

    private c1 o(b bVar, f0 f0Var) throws CMSException, IOException {
        h0 S = f0Var.S();
        if (S != null) {
            return n(bVar, S);
        }
        y Q = f0Var.Q();
        return m(Q != null ? new l1(Q.K(), Q.L().c0()) : new l1(f0Var.T().Q()));
    }

    static void q(List list, c0 c0Var, b bVar, i0 i0Var, a aVar) {
        org.bouncycastle.asn1.f0 S = c0Var.S();
        for (int i10 = 0; i10 < S.size(); i10++) {
            m0 L = m0.L(S.c0(i10));
            b0 K = L.K();
            y L2 = K.L();
            List list2 = list;
            list.add(new f1(c0Var, L2 != null ? new d1(L2.K(), L2.L().c0()) : new d1(K.Q().S().b0()), L.J(), bVar, i0Var, aVar));
        }
    }

    /* access modifiers changed from: protected */
    public z1 k(u1 u1Var) throws CMSException, IOException {
        c1 c1Var = (c1) u1Var;
        return c1Var.d(this.f22216b, this.f22217c, o(c1Var.f(), this.f21883h.Q()), this.f21883h.T(), this.f21884i.b0());
    }

    public f0 l() {
        return this.f21883h.Q();
    }

    public byte[] p() {
        z T = this.f21883h.T();
        if (T != null) {
            return a.p(T.b0());
        }
        return null;
    }
}
