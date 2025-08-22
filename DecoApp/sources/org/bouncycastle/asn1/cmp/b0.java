package org.bouncycastle.asn1.cmp;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;

public class b0 extends w {

    /* renamed from: a  reason: collision with root package name */
    t f95673a;

    /* renamed from: b  reason: collision with root package name */
    v f95674b;

    /* renamed from: c  reason: collision with root package name */
    d f95675c;

    public b0(a0 a0Var) {
        this.f95673a = t.Z(a0Var.o());
    }

    public b0(a0 a0Var, v vVar) {
        this.f95673a = t.Z(a0Var.o());
        this.f95674b = vVar;
    }

    public b0(a0 a0Var, v vVar, u uVar) {
        this.f95673a = t.Z(a0Var.o());
        this.f95674b = vVar;
        this.f95675c = uVar;
    }

    private b0(f0 f0Var) {
        d b02;
        this.f95673a = t.Z(f0Var.c0(0));
        this.f95674b = null;
        this.f95675c = null;
        if (f0Var.size() > 2) {
            this.f95674b = v.J(f0Var.c0(1));
            b02 = u1.j0(f0Var.c0(2));
        } else if (f0Var.size() > 1) {
            h c02 = f0Var.c0(1);
            if (c02 instanceof d) {
                b02 = d.b0(c02);
            } else {
                this.f95674b = v.J(c02);
                return;
            }
        } else {
            return;
        }
        this.f95675c = b02;
    }

    public static b0 K(Object obj) {
        if (obj instanceof b0) {
            return (b0) obj;
        }
        if (obj != null) {
            return new b0(f0.a0(obj));
        }
        return null;
    }

    public static b0 L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public d J() {
        return this.f95675c;
    }

    public BigInteger Q() {
        return this.f95673a.c0();
    }

    public v S() {
        return this.f95674b;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95673a);
        v vVar = this.f95674b;
        if (vVar != null) {
            iVar.a(vVar);
        }
        d dVar = this.f95675c;
        if (dVar != null) {
            iVar.a(dVar);
        }
        return new j2(iVar);
    }
}
