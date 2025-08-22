package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class h extends w {

    /* renamed from: a  reason: collision with root package name */
    private m f96277a;

    /* renamed from: b  reason: collision with root package name */
    private e f96278b;

    public h(m mVar) {
        this(mVar, (e) null);
    }

    public h(m mVar, e eVar) {
        this.f96277a = mVar;
        this.f96278b = eVar;
    }

    private h(f0 f0Var) {
        if (f0Var.size() < 1 || f0Var.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        this.f96277a = m.L(f0Var.c0(0));
        if (f0Var.size() > 1) {
            this.f96278b = e.Q(f0Var.c0(1));
        }
    }

    public static h L(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(f0.a0(obj));
        }
        return null;
    }

    public m J() {
        return this.f96277a;
    }

    public e K() {
        return this.f96278b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96277a.o());
        e eVar = this.f96278b;
        if (eVar != null) {
            iVar.a(eVar.o());
        }
        return new j2(iVar);
    }
}
