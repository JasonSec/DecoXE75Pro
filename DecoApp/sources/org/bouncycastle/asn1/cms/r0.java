package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class r0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final n f95963a;

    /* renamed from: b  reason: collision with root package name */
    private final n f95964b;

    public r0(n nVar) {
        this.f95963a = null;
        this.f95964b = nVar;
    }

    public r0(n nVar, n nVar2) {
        this.f95963a = nVar;
        this.f95964b = nVar2;
    }

    private r0(f0 f0Var) {
        h hVar;
        if (f0Var.c0(0) instanceof n0) {
            this.f95963a = n.Q(n0.k0(f0Var.c0(0)), true);
            hVar = f0Var.c0(1);
        } else {
            this.f95963a = null;
            hVar = f0Var.c0(0);
        }
        this.f95964b = n.L(hVar);
    }

    public static r0 J(Object obj) {
        if (obj instanceof r0) {
            return (r0) obj;
        }
        if (obj != null) {
            return new r0(f0.a0(obj));
        }
        return null;
    }

    public n K() {
        return this.f95963a;
    }

    public n L() {
        return this.f95964b;
    }

    public c0 o() {
        i iVar = new i(2);
        n nVar = this.f95963a;
        if (nVar != null) {
            iVar.a(new n2(true, 0, (h) nVar));
        }
        iVar.a(this.f95964b);
        return new j2(iVar);
    }
}
