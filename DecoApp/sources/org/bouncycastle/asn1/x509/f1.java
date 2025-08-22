package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.d;

public class f1 extends w implements z1, s {

    /* renamed from: a  reason: collision with root package name */
    f0 f97277a;

    /* renamed from: b  reason: collision with root package name */
    t f97278b;

    /* renamed from: c  reason: collision with root package name */
    t f97279c;

    /* renamed from: d  reason: collision with root package name */
    b f97280d;

    /* renamed from: e  reason: collision with root package name */
    d f97281e;

    /* renamed from: f  reason: collision with root package name */
    j1 f97282f;

    /* renamed from: g  reason: collision with root package name */
    j1 f97283g;

    /* renamed from: h  reason: collision with root package name */
    d f97284h;

    /* renamed from: i  reason: collision with root package name */
    c1 f97285i;

    /* renamed from: j  reason: collision with root package name */
    org.bouncycastle.asn1.d f97286j;

    /* renamed from: k  reason: collision with root package name */
    org.bouncycastle.asn1.d f97287k;

    /* renamed from: l  reason: collision with root package name */
    u1 f97288l;

    public f1(f0 f0Var) {
        int i10;
        this.f97277a = f0Var;
        if (f0Var.c0(0) instanceof n0) {
            this.f97278b = t.a0((n0) f0Var.c0(0), true);
            i10 = 0;
        } else {
            this.f97278b = new t(0);
            i10 = -1;
        }
        this.f97279c = t.Z(f0Var.c0(i10 + 1));
        this.f97280d = b.K(f0Var.c0(i10 + 2));
        this.f97281e = d.L(f0Var.c0(i10 + 3));
        f0 f0Var2 = (f0) f0Var.c0(i10 + 4);
        this.f97282f = j1.K(f0Var2.c0(0));
        this.f97283g = j1.K(f0Var2.c0(1));
        this.f97284h = d.L(f0Var.c0(i10 + 5));
        int i11 = i10 + 6;
        this.f97285i = c1.L(f0Var.c0(i11));
        for (int size = (f0Var.size() - i11) - 1; size > 0; size--) {
            n0 k02 = n0.k0(f0Var.c0(i11 + size));
            int n10 = k02.n();
            if (n10 == 1) {
                this.f97286j = org.bouncycastle.asn1.d.c0(k02, false);
            } else if (n10 == 2) {
                this.f97287k = org.bouncycastle.asn1.d.c0(k02, false);
            } else if (n10 == 3) {
                this.f97288l = u1.T(k02);
            }
        }
    }

    public static f1 L(Object obj) {
        if (obj instanceof f1) {
            return (f1) obj;
        }
        if (obj != null) {
            return new f1(f0.a0(obj));
        }
        return null;
    }

    public static f1 Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public j1 J() {
        return this.f97283g;
    }

    public u1 K() {
        return this.f97288l;
    }

    public d S() {
        return this.f97281e;
    }

    public org.bouncycastle.asn1.d T() {
        return this.f97286j;
    }

    public t V() {
        return this.f97279c;
    }

    public b W() {
        return this.f97280d;
    }

    public j1 X() {
        return this.f97282f;
    }

    public d Y() {
        return this.f97284h;
    }

    public c1 Z() {
        return this.f97285i;
    }

    public org.bouncycastle.asn1.d a0() {
        return this.f97287k;
    }

    public int b0() {
        return this.f97278b.i0() + 1;
    }

    public t c0() {
        return this.f97278b;
    }

    public c0 o() {
        return this.f97277a;
    }
}
