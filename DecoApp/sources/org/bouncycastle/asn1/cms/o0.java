package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class o0 extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    h f95947a;

    public o0(c0 c0Var) {
        this.f95947a = c0Var;
    }

    public o0(a0 a0Var) {
        this.f95947a = new n2(false, 2, (h) a0Var);
    }

    public o0(c0 c0Var) {
        this.f95947a = new n2(false, 1, (h) c0Var);
    }

    public o0(d0 d0Var) {
        this.f95947a = d0Var;
    }

    public o0(j0 j0Var) {
        this.f95947a = new n2(false, 4, (h) j0Var);
    }

    public o0(l0 l0Var) {
        this.f95947a = new n2(false, 3, (h) l0Var);
    }

    public static o0 K(Object obj) {
        if (obj == null || (obj instanceof o0)) {
            return (o0) obj;
        }
        if (obj instanceof f0) {
            return new o0((c0) (f0) obj);
        }
        if (obj instanceof n0) {
            return new o0((c0) (n0) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    private a0 L(n0 n0Var) {
        return a0.L(n0Var, n0Var.o0());
    }

    public h J() {
        h hVar = this.f95947a;
        if (!(hVar instanceof n0)) {
            return d0.K(hVar);
        }
        n0 n0Var = (n0) hVar;
        int n10 = n0Var.n();
        if (n10 == 1) {
            return c0.K(n0Var, false);
        }
        if (n10 == 2) {
            return L(n0Var);
        }
        if (n10 == 3) {
            return l0.L(n0Var, false);
        }
        if (n10 == 4) {
            return j0.K(n0Var, false);
        }
        throw new IllegalStateException("unknown tag");
    }

    public t Q() {
        h hVar = this.f95947a;
        if (!(hVar instanceof n0)) {
            return d0.K(hVar).S();
        }
        n0 n0Var = (n0) hVar;
        int n10 = n0Var.n();
        if (n10 == 1) {
            return c0.K(n0Var, false).V();
        }
        if (n10 == 2) {
            return L(n0Var).T();
        }
        if (n10 == 3) {
            return l0.L(n0Var, false).T();
        }
        if (n10 == 4) {
            return new t(0);
        }
        throw new IllegalStateException("unknown tag");
    }

    public boolean S() {
        return this.f95947a instanceof n0;
    }

    public c0 o() {
        return this.f95947a.o();
    }
}
