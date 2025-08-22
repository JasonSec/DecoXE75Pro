package org.bouncycastle.dvcs;

import in.e;
import in.i;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.cms.s0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.l0;

public class j extends e {

    /* renamed from: b  reason: collision with root package name */
    private i f67754b;

    public j(n nVar) throws DVCSConstructionException {
        super(nVar);
        if (e.f87816f.T(nVar.K())) {
            try {
                this.f67754b = nVar.J().o() instanceof f0 ? i.L(nVar.J()) : i.L(z.Z(nVar.J()).b0());
            } catch (Exception e10) {
                throw new DVCSConstructionException("Unable to parse content: " + e10.getMessage(), e10);
            }
        } else {
            throw new DVCSConstructionException("ContentInfo not a DVCS Response");
        }
    }

    public j(l0 l0Var) throws DVCSConstructionException {
        this(s0.V(l0Var.q().J()).T());
    }

    public h a() {
        return this.f67754b;
    }
}
