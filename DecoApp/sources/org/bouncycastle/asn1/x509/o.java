package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class o extends w {

    /* renamed from: a  reason: collision with root package name */
    f0 f97416a;

    /* renamed from: b  reason: collision with root package name */
    e1 f97417b;

    /* renamed from: c  reason: collision with root package name */
    b f97418c;

    /* renamed from: d  reason: collision with root package name */
    d f97419d;

    private o(f0 f0Var) {
        this.f97416a = f0Var;
        if (f0Var.size() == 3) {
            this.f97417b = e1.L(f0Var.c0(0));
            this.f97418c = b.K(f0Var.c0(1));
            this.f97419d = d.b0(f0Var.c0(2));
            return;
        }
        throw new IllegalArgumentException("sequence wrong size for a certificate");
    }

    public static o K(Object obj) {
        if (obj instanceof o) {
            return (o) obj;
        }
        if (obj != null) {
            return new o(f0.a0(obj));
        }
        return null;
    }

    public static o L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public j1 J() {
        return this.f97417b.J();
    }

    public org.bouncycastle.asn1.x500.d Q() {
        return this.f97417b.S();
    }

    public t S() {
        return this.f97417b.V();
    }

    public d T() {
        return this.f97419d;
    }

    public b V() {
        return this.f97418c;
    }

    public j1 W() {
        return this.f97417b.X();
    }

    public org.bouncycastle.asn1.x500.d X() {
        return this.f97417b.Y();
    }

    public c1 Y() {
        return this.f97417b.Z();
    }

    public e1 Z() {
        return this.f97417b;
    }

    public t a0() {
        return this.f97417b.b0();
    }

    public int b0() {
        return this.f97417b.c0();
    }

    public c0 o() {
        return this.f97416a;
    }
}
