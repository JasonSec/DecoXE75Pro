package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private r0 f96324a;

    /* renamed from: b  reason: collision with root package name */
    private y f96325b;

    private a(f0 f0Var) {
        int i10 = 0;
        h c02 = f0Var.c0(0);
        if (c02.o() instanceof r0) {
            this.f96324a = r0.Z(c02);
            i10 = 1;
        }
        this.f96325b = y.e0(f0Var.c0(i10));
    }

    public a(y yVar) {
        this.f96325b = yVar;
        this.f96324a = null;
    }

    public a(y yVar, r0 r0Var) {
        this.f96325b = yVar;
        this.f96324a = r0Var;
    }

    public static a Q(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    public p2 J() {
        r0 r0Var = this.f96324a;
        return (r0Var == null || (r0Var instanceof p2)) ? (p2) r0Var : new p2(this.f96324a.getString());
    }

    public r0 K() {
        return this.f96324a;
    }

    public y L() {
        return this.f96325b;
    }

    public c0 o() {
        i iVar = new i(2);
        r0 r0Var = this.f96324a;
        if (r0Var != null) {
            iVar.a(r0Var);
        }
        iVar.a(this.f96325b);
        return new j2(iVar);
    }
}
