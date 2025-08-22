package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class v extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f96315a;

    /* renamed from: b  reason: collision with root package name */
    private n f96316b;

    /* renamed from: c  reason: collision with root package name */
    private u f96317c;

    private v(f0 f0Var) {
        if (f0Var.size() == 2 || f0Var.size() == 3) {
            this.f96315a = y.e0(f0Var.c0(0));
            this.f96316b = n.L(f0Var.c0(1));
            if (f0Var.size() == 3) {
                this.f96317c = u.K(f0Var.c0(2));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public v(y yVar, n nVar) {
        this(yVar, nVar, (u) null);
    }

    public v(y yVar, n nVar, u uVar) {
        this.f96315a = yVar;
        this.f96316b = nVar;
        this.f96317c = uVar;
    }

    public static v J(Object obj) {
        if (obj instanceof v) {
            return (v) obj;
        }
        if (obj != null) {
            return new v(f0.a0(obj));
        }
        return null;
    }

    public n K() {
        return this.f96316b;
    }

    public y L() {
        return new y(this.f96315a.d0());
    }

    public u Q() {
        return this.f96317c;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f96315a);
        iVar.a(this.f96316b);
        u uVar = this.f96317c;
        if (uVar != null) {
            iVar.a(uVar);
        }
        return new j2(iVar);
    }
}
