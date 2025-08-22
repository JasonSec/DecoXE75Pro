package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.u1;
import org.bouncycastle.asn1.x509.z;

public class q extends w {

    /* renamed from: f  reason: collision with root package name */
    private static final t f96684f = new t(0);

    /* renamed from: a  reason: collision with root package name */
    t f96685a;

    /* renamed from: b  reason: collision with root package name */
    b0 f96686b;

    /* renamed from: c  reason: collision with root package name */
    f0 f96687c;

    /* renamed from: d  reason: collision with root package name */
    z f96688d;

    /* renamed from: e  reason: collision with root package name */
    boolean f96689e;

    private q(f0 f0Var) {
        int i10 = 0;
        if (!(f0Var.c0(0) instanceof n0) || ((n0) f0Var.c0(0)).n() != 0) {
            this.f96685a = f96684f;
        } else {
            this.f96689e = true;
            this.f96685a = t.a0((n0) f0Var.c0(0), true);
            i10 = 1;
        }
        if (f0Var.c0(i10) instanceof n0) {
            this.f96686b = b0.L((n0) f0Var.c0(i10), true);
            i10++;
        }
        int i11 = i10 + 1;
        this.f96687c = (f0) f0Var.c0(i10);
        if (f0Var.size() == i11 + 1) {
            this.f96688d = z.Y((n0) f0Var.c0(i11), true);
        }
    }

    public q(b0 b0Var, f0 f0Var, u1 u1Var) {
        this.f96685a = f96684f;
        this.f96686b = b0Var;
        this.f96687c = f0Var;
        this.f96688d = z.X(u1Var);
    }

    public q(b0 b0Var, f0 f0Var, z zVar) {
        this.f96685a = f96684f;
        this.f96686b = b0Var;
        this.f96687c = f0Var;
        this.f96688d = zVar;
    }

    public static q J(Object obj) {
        if (obj instanceof q) {
            return (q) obj;
        }
        if (obj != null) {
            return new q(f0.a0(obj));
        }
        return null;
    }

    public static q K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public z L() {
        return this.f96688d;
    }

    public f0 Q() {
        return this.f96687c;
    }

    public b0 S() {
        return this.f96686b;
    }

    public t T() {
        return this.f96685a;
    }

    public c0 o() {
        i iVar = new i(4);
        if (!this.f96685a.T(f96684f) || this.f96689e) {
            iVar.a(new n2(true, 0, (h) this.f96685a));
        }
        b0 b0Var = this.f96686b;
        if (b0Var != null) {
            iVar.a(new n2(true, 1, (h) b0Var));
        }
        iVar.a(this.f96687c);
        z zVar = this.f96688d;
        if (zVar != null) {
            iVar.a(new n2(true, 2, (h) zVar));
        }
        return new j2(iVar);
    }
}
