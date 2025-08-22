package org.bouncycastle.cms;

import java.io.IOException;
import org.bouncycastle.asn1.cms.a0;
import org.bouncycastle.asn1.x509.b;

public class b1 extends x1 {

    /* renamed from: h  reason: collision with root package name */
    private a0 f21746h;

    b1(a0 a0Var, b bVar, i0 i0Var, a aVar) {
        super(a0Var.S(), bVar, i0Var, aVar);
        this.f21746h = a0Var;
        this.f22215a = new z0(a0Var.Q().Q().b0());
    }

    /* access modifiers changed from: protected */
    public z1 k(u1 u1Var) throws CMSException, IOException {
        return ((y0) u1Var).a(this.f22216b, this.f22217c, this.f21746h.J().b0());
    }
}
