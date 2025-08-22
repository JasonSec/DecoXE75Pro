package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class g extends w {

    /* renamed from: a  reason: collision with root package name */
    h f96651a;

    /* renamed from: b  reason: collision with root package name */
    k f96652b;

    private g(f0 f0Var) {
        this.f96651a = h.J(f0Var.c0(0));
        if (f0Var.size() == 2) {
            this.f96652b = k.K((n0) f0Var.c0(1), true);
        }
    }

    public g(h hVar, k kVar) {
        this.f96651a = hVar;
        this.f96652b = kVar;
    }

    public static g J(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(f0.a0(obj));
        }
        return null;
    }

    public static g K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public k L() {
        return this.f96652b;
    }

    public h Q() {
        return this.f96651a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96651a);
        k kVar = this.f96652b;
        if (kVar != null) {
            iVar.a(new n2(true, 0, (h) kVar));
        }
        return new j2(iVar);
    }
}
