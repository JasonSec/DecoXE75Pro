package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    q f96649a;

    /* renamed from: b  reason: collision with root package name */
    o f96650b;

    private f(f0 f0Var) {
        this.f96649a = q.J(f0Var.c0(0));
        if (f0Var.size() == 2) {
            this.f96650b = o.L((n0) f0Var.c0(1), true);
        }
    }

    public f(q qVar, o oVar) {
        this.f96649a = qVar;
        this.f96650b = oVar;
    }

    public static f J(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(f0.a0(obj));
        }
        return null;
    }

    public static f K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public o L() {
        return this.f96650b;
    }

    public q Q() {
        return this.f96649a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96649a);
        o oVar = this.f96650b;
        if (oVar != null) {
            iVar.a(new n2(true, 0, (h) oVar));
        }
        return new j2(iVar);
    }
}
