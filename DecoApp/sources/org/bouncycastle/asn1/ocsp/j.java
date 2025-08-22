package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.z;

public class j extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private h f96662a;

    public j(d dVar) {
        this.f96662a = dVar;
    }

    public j(z zVar) {
        this.f96662a = zVar;
    }

    public static j J(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj instanceof f2) {
            return new j((z) (f2) obj);
        }
        if (!(obj instanceof n0)) {
            return new j(d.L(obj));
        }
        n0 n0Var = (n0) obj;
        return n0Var.n() == 1 ? new j(d.Q(n0Var, true)) : new j(z.a0(n0Var, true));
    }

    public static j K(n0 n0Var, boolean z10) {
        return J(n0Var.m0());
    }

    public byte[] L() {
        h hVar = this.f96662a;
        if (hVar instanceof z) {
            return ((z) hVar).b0();
        }
        return null;
    }

    public d Q() {
        h hVar = this.f96662a;
        if (hVar instanceof z) {
            return null;
        }
        return d.L(hVar);
    }

    public c0 o() {
        h hVar = this.f96662a;
        return hVar instanceof z ? new n2(true, 2, hVar) : new n2(true, 1, hVar);
    }
}
