package org.bouncycastle.asn1.tsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z2;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f97047a;

    /* renamed from: b  reason: collision with root package name */
    private h f97048b;

    private f(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f97047a = y.e0(f0Var.c0(0));
            this.f97048b = f0Var.c0(1);
            return;
        }
        throw new IllegalArgumentException("wrong sequence size in constructor: " + f0Var.size());
    }

    public f(y yVar, h hVar) {
        this.f97047a = yVar;
        this.f97048b = hVar;
    }

    public static f J(w wVar) {
        if (wVar instanceof f) {
            return (f) wVar;
        }
        if (wVar != null) {
            return new f(f0.a0(wVar));
        }
        return null;
    }

    public static f K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97047a);
        iVar.a(this.f97048b);
        return new z2(iVar);
    }
}
