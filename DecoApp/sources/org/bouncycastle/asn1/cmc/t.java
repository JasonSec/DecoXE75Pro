package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.y0;

public class t extends w {

    /* renamed from: a  reason: collision with root package name */
    private final d f95631a;

    /* renamed from: b  reason: collision with root package name */
    private b0 f95632b;

    /* renamed from: c  reason: collision with root package name */
    private o f95633c;

    /* renamed from: d  reason: collision with root package name */
    private y0 f95634d;

    private t(f0 f0Var) {
        int i10 = 1;
        if (f0Var.size() < 1 || f0Var.size() > 4) {
            throw new IllegalArgumentException("incorrect sequence size");
        }
        this.f95631a = d.L(f0Var.c0(0));
        if (f0Var.size() > 1 && (f0Var.c0(1).o() instanceof n0)) {
            this.f95632b = b0.K(f0Var.c0(1));
            i10 = 2;
        }
        if (f0Var.size() > i10 && (f0Var.c0(i10).o() instanceof o)) {
            this.f95633c = o.d0(f0Var.c0(i10));
            i10++;
        }
        if (f0Var.size() > i10 && (f0Var.c0(i10).o() instanceof org.bouncycastle.asn1.d)) {
            this.f95634d = new y0(org.bouncycastle.asn1.d.b0(f0Var.c0(i10)));
        }
    }

    public t(d dVar, b0 b0Var, o oVar, y0 y0Var) {
        this.f95631a = dVar;
        this.f95632b = b0Var;
        this.f95633c = oVar;
        this.f95634d = y0Var;
    }

    public static t J(Object obj) {
        if (obj instanceof t) {
            return (t) obj;
        }
        if (obj != null) {
            return new t(f0.a0(obj));
        }
        return null;
    }

    public d K() {
        return this.f95631a;
    }

    public y0 L() {
        return this.f95634d;
    }

    public o Q() {
        return this.f95633c;
    }

    public b0 S() {
        return this.f95632b;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f95631a);
        b0 b0Var = this.f95632b;
        if (b0Var != null) {
            iVar.a(b0Var);
        }
        o oVar = this.f95633c;
        if (oVar != null) {
            iVar.a(oVar);
        }
        y0 y0Var = this.f95634d;
        if (y0Var != null) {
            iVar.a(y0Var);
        }
        return new j2(iVar);
    }
}
