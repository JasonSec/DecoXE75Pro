package org.bouncycastle.asn1.x9;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;

public class c extends w {

    /* renamed from: a  reason: collision with root package name */
    private d f97709a;

    /* renamed from: b  reason: collision with root package name */
    private t f97710b;

    public c(d dVar, t tVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("'seed' cannot be null");
        } else if (tVar != null) {
            this.f97709a = dVar;
            this.f97710b = tVar;
        } else {
            throw new IllegalArgumentException("'pgenCounter' cannot be null");
        }
    }

    private c(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f97709a = u1.j0(f0Var.c0(0));
            this.f97710b = t.Z(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public static c J(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(f0.a0(obj));
        }
        return null;
    }

    public static c K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public t L() {
        return this.f97710b;
    }

    public d Q() {
        return this.f97709a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97709a);
        iVar.a(this.f97710b);
        return new j2(iVar);
    }
}
