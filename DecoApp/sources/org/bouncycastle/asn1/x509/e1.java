package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.util.p;

public class e1 extends w {

    /* renamed from: a  reason: collision with root package name */
    f0 f97256a;

    /* renamed from: b  reason: collision with root package name */
    t f97257b;

    /* renamed from: c  reason: collision with root package name */
    t f97258c;

    /* renamed from: d  reason: collision with root package name */
    b f97259d;

    /* renamed from: e  reason: collision with root package name */
    d f97260e;

    /* renamed from: f  reason: collision with root package name */
    j1 f97261f;

    /* renamed from: g  reason: collision with root package name */
    j1 f97262g;

    /* renamed from: h  reason: collision with root package name */
    d f97263h;

    /* renamed from: i  reason: collision with root package name */
    c1 f97264i;

    /* renamed from: j  reason: collision with root package name */
    org.bouncycastle.asn1.d f97265j;

    /* renamed from: k  reason: collision with root package name */
    org.bouncycastle.asn1.d f97266k;

    /* renamed from: l  reason: collision with root package name */
    z f97267l;

    private e1(f0 f0Var) {
        int i10;
        boolean z10;
        boolean z11;
        this.f97256a = f0Var;
        if (f0Var.c0(0) instanceof n0) {
            this.f97257b = t.a0((n0) f0Var.c0(0), true);
            i10 = 0;
        } else {
            this.f97257b = new t(0);
            i10 = -1;
        }
        if (this.f97257b.d0(0)) {
            z10 = false;
            z11 = true;
        } else if (this.f97257b.d0(1)) {
            z11 = false;
            z10 = true;
        } else if (this.f97257b.d0(2)) {
            z11 = false;
            z10 = false;
        } else {
            throw new IllegalArgumentException("version number not recognised");
        }
        this.f97258c = t.Z(f0Var.c0(i10 + 1));
        this.f97259d = b.K(f0Var.c0(i10 + 2));
        this.f97260e = d.L(f0Var.c0(i10 + 3));
        f0 f0Var2 = (f0) f0Var.c0(i10 + 4);
        this.f97261f = j1.K(f0Var2.c0(0));
        this.f97262g = j1.K(f0Var2.c0(1));
        this.f97263h = d.L(f0Var.c0(i10 + 5));
        int i11 = i10 + 6;
        this.f97264i = c1.L(f0Var.c0(i11));
        int size = (f0Var.size() - i11) - 1;
        if (size == 0 || !z11) {
            while (size > 0) {
                n0 n0Var = (n0) f0Var.c0(i11 + size);
                int n10 = n0Var.n();
                if (n10 == 1) {
                    this.f97265j = u1.k0(n0Var, false);
                } else if (n10 == 2) {
                    this.f97266k = u1.k0(n0Var, false);
                } else if (n10 != 3) {
                    throw new IllegalArgumentException("Unknown tag encountered in structure: " + n0Var.n());
                } else if (!z10) {
                    this.f97267l = z.X(f0.b0(n0Var, true));
                } else {
                    throw new IllegalArgumentException("version 2 certificate cannot contain extensions");
                }
                size--;
            }
            return;
        }
        throw new IllegalArgumentException("version 1 certificate contains extra data");
    }

    public static e1 L(Object obj) {
        if (obj instanceof e1) {
            return (e1) obj;
        }
        if (obj != null) {
            return new e1(f0.a0(obj));
        }
        return null;
    }

    public static e1 Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public j1 J() {
        return this.f97262g;
    }

    public z K() {
        return this.f97267l;
    }

    public d S() {
        return this.f97260e;
    }

    public org.bouncycastle.asn1.d T() {
        return this.f97265j;
    }

    public t V() {
        return this.f97258c;
    }

    public b W() {
        return this.f97259d;
    }

    public j1 X() {
        return this.f97261f;
    }

    public d Y() {
        return this.f97263h;
    }

    public c1 Z() {
        return this.f97264i;
    }

    public org.bouncycastle.asn1.d a0() {
        return this.f97266k;
    }

    public t b0() {
        return this.f97257b;
    }

    public int c0() {
        return this.f97257b.i0() + 1;
    }

    public c0 o() {
        if (p.c("org.bouncycastle.x509.allow_non-der_tbscert") == null) {
            return this.f97256a;
        }
        if (p.d("org.bouncycastle.x509.allow_non-der_tbscert")) {
            return this.f97256a;
        }
        i iVar = new i();
        if (!this.f97257b.d0(0)) {
            iVar.a(new n2(true, 0, (h) this.f97257b));
        }
        iVar.a(this.f97258c);
        iVar.a(this.f97259d);
        iVar.a(this.f97260e);
        i iVar2 = new i(2);
        iVar2.a(this.f97261f);
        iVar2.a(this.f97262g);
        iVar.a(new j2(iVar2));
        h hVar = this.f97263h;
        if (hVar == null) {
            hVar = new j2();
        }
        iVar.a(hVar);
        iVar.a(this.f97264i);
        org.bouncycastle.asn1.d dVar = this.f97265j;
        if (dVar != null) {
            iVar.a(new n2(false, 1, (h) dVar));
        }
        org.bouncycastle.asn1.d dVar2 = this.f97266k;
        if (dVar2 != null) {
            iVar.a(new n2(false, 2, (h) dVar2));
        }
        z zVar = this.f97267l;
        if (zVar != null) {
            iVar.a(new n2(true, 3, (h) zVar));
        }
        return new j2(iVar);
    }
}
