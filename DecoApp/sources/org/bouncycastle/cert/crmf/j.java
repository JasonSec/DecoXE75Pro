package org.bouncycastle.cert.crmf;

import gn.b;
import gn.k;
import gn.l;
import gn.o;
import java.io.IOException;
import org.bouncycastle.asn1.cms.t;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.e0;
import org.bouncycastle.cms.w1;
import org.bouncycastle.cms.x;
import org.bouncycastle.operator.d0;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private x f97867a;

    /* renamed from: b  reason: collision with root package name */
    private e0 f97868b;

    public j(u uVar, b0 b0Var) {
        try {
            this.f97868b = new e0(b.f87677h, new k(uVar, b0Var).getEncoded());
            this.f97867a = new x();
        } catch (IOException unused) {
            throw new IllegalStateException("unable to encode key and general name info");
        }
    }

    public j a(w1 w1Var) {
        this.f97867a.a(w1Var);
        return this;
    }

    public i b(d0 d0Var) throws CMSException {
        return new i(new o(new l(t.L(this.f97867a.e(this.f97868b, d0Var).h().J()))));
    }
}
