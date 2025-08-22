package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.w;

public class j extends w {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.ocsp.j f96293a;

    /* renamed from: b  reason: collision with root package name */
    private o f96294b;

    private j(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f96293a = org.bouncycastle.asn1.ocsp.j.J(f0Var.c0(0));
            this.f96294b = (o) f0Var.c0(1);
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public j(org.bouncycastle.asn1.ocsp.j jVar, o oVar) {
        this.f96293a = jVar;
        this.f96294b = oVar;
    }

    public static j J(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(f0.a0(obj));
        }
        return null;
    }

    public org.bouncycastle.asn1.ocsp.j K() {
        return this.f96293a;
    }

    public o L() {
        return this.f96294b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96293a);
        iVar.a(this.f96294b);
        return new j2(iVar);
    }
}
