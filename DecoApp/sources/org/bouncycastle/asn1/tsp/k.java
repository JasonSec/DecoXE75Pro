package org.bouncycastle.asn1.tsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;

public class k extends w {

    /* renamed from: a  reason: collision with root package name */
    t f97068a;

    /* renamed from: b  reason: collision with root package name */
    h f97069b;

    /* renamed from: c  reason: collision with root package name */
    y f97070c;

    /* renamed from: d  reason: collision with root package name */
    t f97071d;

    /* renamed from: e  reason: collision with root package name */
    f f97072e;

    /* renamed from: f  reason: collision with root package name */
    z f97073f;

    private k(f0 f0Var) {
        int size = f0Var.size();
        this.f97068a = t.Z(f0Var.c0(0));
        this.f97069b = h.L(f0Var.c0(1));
        for (int i10 = 2; i10 < size; i10++) {
            if (f0Var.c0(i10) instanceof y) {
                J(this.f97070c, i10, 2);
                this.f97070c = y.e0(f0Var.c0(i10));
            } else if (f0Var.c0(i10) instanceof t) {
                J(this.f97071d, i10, 3);
                this.f97071d = t.Z(f0Var.c0(i10));
            } else if (f0Var.c0(i10) instanceof f) {
                J(this.f97072e, i10, 4);
                this.f97072e = f.a0(f0Var.c0(i10));
            } else if (f0Var.c0(i10) instanceof n0) {
                J(this.f97073f, i10, 5);
                n0 n0Var = (n0) f0Var.c0(i10);
                if (n0Var.n() == 0) {
                    this.f97073f = z.Y(n0Var, false);
                }
            } else {
                throw new IllegalArgumentException("unidentified structure in sequence");
            }
        }
    }

    public k(h hVar, y yVar, t tVar, f fVar, z zVar) {
        this.f97068a = new t(1);
        this.f97069b = hVar;
        this.f97070c = yVar;
        this.f97071d = tVar;
        this.f97072e = fVar;
        this.f97073f = zVar;
    }

    private void J(Object obj, int i10, int i11) {
        if (obj != null || i10 > i11) {
            throw new IllegalArgumentException("badly placed optional in sequence");
        }
    }

    public static k Q(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(f0.a0(obj));
        }
        return null;
    }

    public f K() {
        f fVar = this.f97072e;
        return fVar == null ? f.f96347e : fVar;
    }

    public z L() {
        return this.f97073f;
    }

    public h S() {
        return this.f97069b;
    }

    public t T() {
        return this.f97071d;
    }

    public y V() {
        return this.f97070c;
    }

    public t W() {
        return this.f97068a;
    }

    public c0 o() {
        i iVar = new i(6);
        iVar.a(this.f97068a);
        iVar.a(this.f97069b);
        y yVar = this.f97070c;
        if (yVar != null) {
            iVar.a(yVar);
        }
        t tVar = this.f97071d;
        if (tVar != null) {
            iVar.a(tVar);
        }
        f fVar = this.f97072e;
        if (fVar != null && fVar.d0()) {
            iVar.a(this.f97072e);
        }
        z zVar = this.f97073f;
        if (zVar != null) {
            iVar.a(new n2(false, 0, (h) zVar));
        }
        return new j2(iVar);
    }
}
