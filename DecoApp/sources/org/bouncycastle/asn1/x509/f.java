package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    g f97268a;

    /* renamed from: b  reason: collision with root package name */
    b f97269b;

    /* renamed from: c  reason: collision with root package name */
    d f97270c;

    private f(f0 f0Var) {
        if (f0Var.size() == 3) {
            this.f97268a = g.S(f0Var.c0(0));
            this.f97269b = b.K(f0Var.c0(1));
            this.f97270c = u1.j0(f0Var.c0(2));
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public f(g gVar, b bVar, u1 u1Var) {
        this.f97268a = gVar;
        this.f97269b = bVar;
        this.f97270c = u1Var;
    }

    public static f K(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(f0.a0(obj));
        }
        return null;
    }

    public g J() {
        return this.f97268a;
    }

    public b L() {
        return this.f97269b;
    }

    public d Q() {
        return this.f97270c;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f97268a);
        iVar.a(this.f97269b);
        iVar.a(this.f97270c);
        return new j2(iVar);
    }
}
