package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.w;

public class d extends w {

    /* renamed from: a  reason: collision with root package name */
    o f97235a;

    /* renamed from: b  reason: collision with root package name */
    o f97236b;

    private d(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f97235a = o.d0(f0Var.c0(0));
            this.f97236b = o.d0(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public d(o oVar, o oVar2) {
        this.f97235a = oVar;
        this.f97236b = oVar2;
    }

    public static d J(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public o K() {
        return this.f97236b;
    }

    public o L() {
        return this.f97235a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97235a);
        iVar.a(this.f97236b);
        return new j2(iVar);
    }
}
