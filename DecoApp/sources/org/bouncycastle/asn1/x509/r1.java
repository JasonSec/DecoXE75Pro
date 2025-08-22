package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;

public class r1 extends w implements z1, s {

    /* renamed from: a  reason: collision with root package name */
    f0 f97504a;

    /* renamed from: b  reason: collision with root package name */
    f1 f97505b;

    /* renamed from: c  reason: collision with root package name */
    b f97506c;

    /* renamed from: d  reason: collision with root package name */
    d f97507d;

    public r1(f0 f0Var) {
        this.f97504a = f0Var;
        if (f0Var.size() == 3) {
            this.f97505b = f1.L(f0Var.c0(0));
            this.f97506c = b.K(f0Var.c0(1));
            this.f97507d = u1.j0(f0Var.c0(2));
            return;
        }
        throw new IllegalArgumentException("sequence wrong size for a certificate");
    }

    public static r1 K(Object obj) {
        if (obj instanceof r1) {
            return (r1) obj;
        }
        if (obj != null) {
            return new r1(f0.a0(obj));
        }
        return null;
    }

    public static r1 L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public j1 J() {
        return this.f97505b.J();
    }

    public org.bouncycastle.asn1.x500.d Q() {
        return this.f97505b.S();
    }

    public t S() {
        return this.f97505b.V();
    }

    public d T() {
        return this.f97507d;
    }

    public b V() {
        return this.f97506c;
    }

    public j1 W() {
        return this.f97505b.X();
    }

    public org.bouncycastle.asn1.x500.d X() {
        return this.f97505b.Y();
    }

    public c1 Y() {
        return this.f97505b.Z();
    }

    public f1 Z() {
        return this.f97505b;
    }

    public int a0() {
        return this.f97505b.b0();
    }

    public c0 o() {
        return this.f97504a;
    }
}
