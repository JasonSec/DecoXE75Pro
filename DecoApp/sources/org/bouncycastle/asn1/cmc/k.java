package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.w;

public class k extends w {

    /* renamed from: a  reason: collision with root package name */
    private final h f95599a;

    /* renamed from: b  reason: collision with root package name */
    private final f0 f95600b;

    /* renamed from: c  reason: collision with root package name */
    private final r0 f95601c;

    /* renamed from: d  reason: collision with root package name */
    private final z f95602d;

    k(h hVar, f0 f0Var, r0 r0Var, z zVar) {
        this.f95599a = hVar;
        this.f95600b = f0Var;
        this.f95601c = r0Var;
        this.f95602d = zVar;
    }

    private k(f0 f0Var) {
        h c02;
        if (f0Var.size() < 2 || f0Var.size() > 4) {
            throw new IllegalArgumentException("incorrect sequence size");
        }
        this.f95599a = h.J(f0Var.c0(0));
        this.f95600b = f0.a0(f0Var.c0(1));
        if (f0Var.size() > 2) {
            if (f0Var.size() == 4) {
                this.f95601c = r0.Z(f0Var.c0(2));
                c02 = f0Var.c0(3);
            } else if (f0Var.c0(2) instanceof r0) {
                this.f95601c = r0.Z(f0Var.c0(2));
            } else {
                this.f95601c = null;
                c02 = f0Var.c0(2);
            }
            this.f95602d = z.J(c02);
            return;
        }
        this.f95601c = null;
        this.f95602d = null;
    }

    public static k K(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(f0.a0(obj));
        }
        return null;
    }

    public a[] J() {
        return k0.c(this.f95600b);
    }

    public z L() {
        return this.f95602d;
    }

    public p2 Q() {
        r0 r0Var = this.f95601c;
        return (r0Var == null || (r0Var instanceof p2)) ? (p2) r0Var : new p2(this.f95601c.getString());
    }

    public r0 S() {
        return this.f95601c;
    }

    public h T() {
        return this.f95599a;
    }

    public boolean V() {
        return this.f95602d != null;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f95599a);
        iVar.a(this.f95600b);
        r0 r0Var = this.f95601c;
        if (r0Var != null) {
            iVar.a(r0Var);
        }
        z zVar = this.f95602d;
        if (zVar != null) {
            iVar.a(zVar);
        }
        return new j2(iVar);
    }
}
