package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class g extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f97289a;

    /* renamed from: b  reason: collision with root package name */
    private f0 f97290b;

    /* renamed from: c  reason: collision with root package name */
    private c f97291c;

    /* renamed from: d  reason: collision with root package name */
    private b f97292d;

    /* renamed from: e  reason: collision with root package name */
    private t f97293e;

    /* renamed from: f  reason: collision with root package name */
    private d f97294f;

    /* renamed from: g  reason: collision with root package name */
    private f0 f97295g;

    /* renamed from: h  reason: collision with root package name */
    private d f97296h;

    /* renamed from: i  reason: collision with root package name */
    private z f97297i;

    private g(f0 f0Var) {
        if (f0Var.size() < 6 || f0Var.size() > 9) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        int i10 = 0;
        if (f0Var.c0(0) instanceof t) {
            this.f97289a = t.Z(f0Var.c0(0));
            i10 = 1;
        } else {
            this.f97289a = new t(0);
        }
        this.f97290b = f0.L(f0Var.c0(i10));
        this.f97291c = c.J(f0Var.c0(i10 + 1));
        this.f97292d = b.K(f0Var.c0(i10 + 2));
        this.f97293e = t.Z(f0Var.c0(i10 + 3));
        this.f97294f = d.J(f0Var.c0(i10 + 4));
        this.f97295g = f0.a0(f0Var.c0(i10 + 5));
        for (int i11 = i10 + 6; i11 < f0Var.size(); i11++) {
            h c02 = f0Var.c0(i11);
            if (c02 instanceof d) {
                this.f97296h = d.b0(f0Var.c0(i11));
            } else if ((c02 instanceof f0) || (c02 instanceof z)) {
                this.f97297i = z.X(f0Var.c0(i11));
            }
        }
    }

    public static g S(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(f0.a0(obj));
        }
        return null;
    }

    public static g T(n0 n0Var, boolean z10) {
        return S(f0.b0(n0Var, z10));
    }

    public d J() {
        return this.f97294f;
    }

    public f0 K() {
        return this.f97295g;
    }

    public z L() {
        return this.f97297i;
    }

    public f0 Q() {
        return this.f97290b;
    }

    public c V() {
        return this.f97291c;
    }

    public d W() {
        return this.f97296h;
    }

    public t X() {
        return this.f97293e;
    }

    public b Y() {
        return this.f97292d;
    }

    public t Z() {
        return this.f97289a;
    }

    public c0 o() {
        i iVar = new i(9);
        if (!this.f97289a.d0(0)) {
            iVar.a(this.f97289a);
        }
        iVar.a(this.f97290b);
        iVar.a(this.f97291c);
        iVar.a(this.f97292d);
        iVar.a(this.f97293e);
        iVar.a(this.f97294f);
        iVar.a(this.f97295g);
        d dVar = this.f97296h;
        if (dVar != null) {
            iVar.a(dVar);
        }
        z zVar = this.f97297i;
        if (zVar != null) {
            iVar.a(zVar);
        }
        return new j2(iVar);
    }
}
