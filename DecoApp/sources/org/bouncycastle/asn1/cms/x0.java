package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.p;

public class x0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private n f96010a;

    /* renamed from: b  reason: collision with root package name */
    private p f96011b;

    public x0(n nVar) {
        this.f96010a = nVar;
    }

    private x0(f0 f0Var) {
        this.f96010a = n.L(f0Var.c0(0));
        if (f0Var.size() == 2) {
            this.f96011b = p.J(f0Var.c0(1));
        }
    }

    public static x0 L(Object obj) {
        if (obj instanceof x0) {
            return (x0) obj;
        }
        if (obj != null) {
            return new x0(f0.a0(obj));
        }
        return null;
    }

    public p J() {
        return this.f96011b;
    }

    public p K() {
        return this.f96011b;
    }

    public n Q() {
        return this.f96010a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96010a);
        p pVar = this.f96011b;
        if (pVar != null) {
            iVar.a(pVar);
        }
        return new j2(iVar);
    }
}
