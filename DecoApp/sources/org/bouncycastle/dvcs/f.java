package org.bouncycastle.dvcs;

import in.e;
import in.m;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.cms.s0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.l0;

public class f extends e {

    /* renamed from: b  reason: collision with root package name */
    private in.f f67746b;

    /* renamed from: c  reason: collision with root package name */
    private i f67747c;

    /* renamed from: d  reason: collision with root package name */
    private h f67748d;

    public f(n nVar) throws DVCSConstructionException {
        super(nVar);
        h bVar;
        if (e.f87815e.T(nVar.K())) {
            try {
                this.f67746b = nVar.J().o() instanceof f0 ? in.f.K(nVar.J()) : in.f.K(z.Z(nVar.J()).b0());
                i iVar = new i(this.f67746b.Q());
                this.f67747c = iVar;
                int h10 = iVar.h();
                if (h10 == m.f87863b.L().intValue()) {
                    bVar = new d(this.f67746b.J());
                } else if (h10 == m.f87864c.L().intValue()) {
                    bVar = new r(this.f67746b.J());
                } else if (h10 == m.f87865d.L().intValue()) {
                    bVar = new p(this.f67746b.J());
                } else if (h10 == m.f87866e.L().intValue()) {
                    bVar = new b(this.f67746b.J());
                } else {
                    throw new DVCSConstructionException("Unknown service type: " + h10);
                }
                this.f67748d = bVar;
            } catch (Exception e10) {
                throw new DVCSConstructionException("Unable to parse content: " + e10.getMessage(), e10);
            }
        } else {
            throw new DVCSConstructionException("ContentInfo not a DVCS Request");
        }
    }

    public f(l0 l0Var) throws DVCSConstructionException {
        this(s0.V(l0Var.q().J()).T());
    }

    public h a() {
        return this.f67746b;
    }

    public h c() {
        return this.f67748d;
    }

    public i d() {
        return this.f67747c;
    }

    public b0 e() {
        return this.f67746b.S();
    }
}
