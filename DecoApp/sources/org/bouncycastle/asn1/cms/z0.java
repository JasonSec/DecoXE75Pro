package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class z0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f96018a;

    /* renamed from: b  reason: collision with root package name */
    private r f96019b;

    /* renamed from: c  reason: collision with root package name */
    private e0 f96020c;

    /* renamed from: d  reason: collision with root package name */
    private z f96021d;

    /* renamed from: e  reason: collision with root package name */
    private v f96022e;

    private z0(f0 f0Var) {
        this.f96018a = t.Z(f0Var.c0(0));
        int i10 = 1;
        if (f0Var.c0(1) instanceof r) {
            this.f96019b = r.Z(f0Var.c0(1));
            i10 = 2;
        }
        if ((f0Var.c0(i10) instanceof e0) || (f0Var.c0(i10) instanceof f0)) {
            this.f96020c = e0.L(f0Var.c0(i10));
            i10++;
        }
        if (f0Var.c0(i10) instanceof z) {
            this.f96021d = z.Z(f0Var.c0(i10));
            i10++;
        }
        this.f96022e = v.K(f0Var.c0(i10));
    }

    public z0(r rVar, e0 e0Var, z zVar, v vVar) {
        this.f96018a = new t(1);
        this.f96019b = rVar;
        this.f96020c = e0Var;
        this.f96021d = zVar;
        this.f96022e = vVar;
    }

    public static z0 Q(Object obj) {
        return (obj == null || (obj instanceof z0)) ? (z0) obj : new z0(f0.a0(obj));
    }

    public z J() {
        return this.f96021d;
    }

    public c2 K() {
        r rVar = this.f96019b;
        return (rVar == null || (rVar instanceof c2)) ? (c2) rVar : new c2(this.f96019b.getString(), false);
    }

    public r L() {
        return this.f96019b;
    }

    public e0 S() {
        return this.f96020c;
    }

    public v T() {
        return this.f96022e;
    }

    public c0 o() {
        i iVar = new i(5);
        iVar.a(this.f96018a);
        r rVar = this.f96019b;
        if (rVar != null) {
            iVar.a(rVar);
        }
        e0 e0Var = this.f96020c;
        if (e0Var != null) {
            iVar.a(e0Var);
        }
        z zVar = this.f96021d;
        if (zVar != null) {
            iVar.a(zVar);
        }
        iVar.a(this.f96022e);
        return new i1(iVar);
    }
}
