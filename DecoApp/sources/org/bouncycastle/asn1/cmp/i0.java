package org.bouncycastle.asn1.cmp;

import gn.g;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.u1;
import org.bouncycastle.asn1.x509.z;

public class i0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private g f95728a;

    /* renamed from: b  reason: collision with root package name */
    private z f95729b;

    public i0(g gVar) {
        this.f95728a = gVar;
    }

    public i0(g gVar, u1 u1Var) {
        this.f95728a = gVar;
        this.f95729b = z.X(u1Var.o());
    }

    public i0(g gVar, z zVar) {
        this.f95728a = gVar;
        this.f95729b = zVar;
    }

    private i0(f0 f0Var) {
        this.f95728a = g.K(f0Var.c0(0));
        if (f0Var.size() > 1) {
            this.f95729b = z.X(f0Var.c0(1));
        }
    }

    public static i0 L(Object obj) {
        if (obj instanceof i0) {
            return (i0) obj;
        }
        if (obj != null) {
            return new i0(f0.a0(obj));
        }
        return null;
    }

    public g J() {
        return this.f95728a;
    }

    public z K() {
        return this.f95729b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f95728a);
        z zVar = this.f95729b;
        if (zVar != null) {
            iVar.a(zVar);
        }
        return new j2(iVar);
    }
}
