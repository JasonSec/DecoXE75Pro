package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.w;

public class e0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private f f95881a;

    /* renamed from: b  reason: collision with root package name */
    private r0 f95882b;

    /* renamed from: c  reason: collision with root package name */
    private r f95883c;

    /* renamed from: d  reason: collision with root package name */
    private c f95884d;

    private e0(f0 f0Var) {
        this.f95881a = f.a0(f0Var.c0(0));
        int i10 = 1;
        if (1 < f0Var.size() && (f0Var.c0(1) instanceof r0)) {
            this.f95882b = r0.Z(f0Var.c0(1));
            i10 = 2;
        }
        if (i10 < f0Var.size() && (f0Var.c0(i10) instanceof r)) {
            this.f95883c = r.Z(f0Var.c0(i10));
            i10++;
        }
        if (i10 < f0Var.size()) {
            this.f95884d = c.K(f0Var.c0(i10));
        }
    }

    public e0(f fVar, r0 r0Var, r rVar, c cVar) {
        this.f95881a = fVar;
        this.f95882b = r0Var;
        this.f95883c = rVar;
        this.f95884d = cVar;
    }

    public static e0 L(Object obj) {
        if (obj instanceof e0) {
            return (e0) obj;
        }
        if (obj != null) {
            return new e0(f0.a0(obj));
        }
        return null;
    }

    public p2 J() {
        r0 r0Var = this.f95882b;
        return (r0Var == null || (r0Var instanceof p2)) ? (p2) r0Var : new p2(this.f95882b.getString());
    }

    public r0 K() {
        return this.f95882b;
    }

    public c2 Q() {
        r rVar = this.f95883c;
        return (rVar == null || (rVar instanceof c2)) ? (c2) rVar : new c2(this.f95883c.getString(), false);
    }

    public r S() {
        return this.f95883c;
    }

    public c T() {
        return this.f95884d;
    }

    public boolean V() {
        return this.f95881a.d0();
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f95881a);
        r0 r0Var = this.f95882b;
        if (r0Var != null) {
            iVar.a(r0Var);
        }
        r rVar = this.f95883c;
        if (rVar != null) {
            iVar.a(rVar);
        }
        c cVar = this.f95884d;
        if (cVar != null) {
            iVar.a(cVar);
        }
        return new j2(iVar);
    }
}
