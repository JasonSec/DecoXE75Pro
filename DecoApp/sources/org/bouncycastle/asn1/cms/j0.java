package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class j0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f95919a;

    /* renamed from: b  reason: collision with root package name */
    private h f95920b;

    private j0(f0 f0Var) {
        this.f95919a = y.e0(f0Var.c0(0));
        this.f95920b = f0Var.c0(1);
    }

    public j0(y yVar, h hVar) {
        this.f95919a = yVar;
        this.f95920b = hVar;
    }

    public static j0 J(Object obj) {
        if (obj instanceof j0) {
            return (j0) obj;
        }
        if (obj != null) {
            return new j0(f0.a0(obj));
        }
        return null;
    }

    public static j0 K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public y L() {
        return this.f95919a;
    }

    public h Q() {
        return this.f95920b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f95919a);
        iVar.a(this.f95920b);
        return new j2(iVar);
    }
}
