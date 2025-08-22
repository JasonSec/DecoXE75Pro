package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.w;

public class t extends w implements s {

    /* renamed from: a  reason: collision with root package name */
    private g f96870a;

    /* renamed from: b  reason: collision with root package name */
    private n f96871b;

    private t(f0 f0Var) {
        this.f96871b = null;
        if (org.bouncycastle.asn1.t.Z(f0Var.c0(0)).d0(3)) {
            this.f96870a = g.L(f0Var.c0(1));
            if (f0Var.size() == 3) {
                this.f96871b = n.J(f0Var.c0(2));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("wrong version for PFX PDU");
    }

    public t(g gVar, n nVar) {
        this.f96870a = gVar;
        this.f96871b = nVar;
    }

    public static t K(Object obj) {
        if (obj instanceof t) {
            return (t) obj;
        }
        if (obj != null) {
            return new t(f0.a0(obj));
        }
        return null;
    }

    public g J() {
        return this.f96870a;
    }

    public n L() {
        return this.f96871b;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(new org.bouncycastle.asn1.t(3));
        iVar.a(this.f96870a);
        n nVar = this.f96871b;
        if (nVar != null) {
            iVar.a(nVar);
        }
        return new i1(iVar);
    }
}
