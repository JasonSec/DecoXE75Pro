package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b1;
import org.bouncycastle.asn1.z;

public class f0 extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private h f95894a;

    public f0(c0 c0Var) {
        this.f95894a = c0Var;
    }

    public f0(h0 h0Var) {
        this.f95894a = new n2(false, 1, (h) h0Var);
    }

    public f0(y yVar) {
        this.f95894a = yVar;
    }

    public f0(b1 b1Var) {
        this.f95894a = new n2(false, 0, (h) b1Var);
    }

    public f0(z zVar) {
        this(new b1(zVar.b0()));
    }

    public static f0 K(Object obj) {
        if (obj == null || (obj instanceof f0)) {
            return (f0) obj;
        }
        if ((obj instanceof y) || (obj instanceof org.bouncycastle.asn1.f0)) {
            return new f0(y.J(obj));
        }
        if (obj instanceof n0) {
            n0 n0Var = (n0) obj;
            if (n0Var.n() == 0) {
                return new f0(b1.L(n0Var, false));
            }
            if (n0Var.n() == 1) {
                return new f0(h0.L(n0Var, false));
            }
        }
        throw new IllegalArgumentException("Invalid OriginatorIdentifierOrKey: " + obj.getClass().getName());
    }

    public static f0 L(n0 n0Var, boolean z10) {
        if (z10) {
            return K(n0Var.m0());
        }
        throw new IllegalArgumentException("Can't implicitly tag OriginatorIdentifierOrKey");
    }

    public h J() {
        return this.f95894a;
    }

    public y Q() {
        h hVar = this.f95894a;
        if (hVar instanceof y) {
            return (y) hVar;
        }
        return null;
    }

    public h0 S() {
        h hVar = this.f95894a;
        if (!(hVar instanceof n0) || ((n0) hVar).n() != 1) {
            return null;
        }
        return h0.L((n0) this.f95894a, false);
    }

    public b1 T() {
        h hVar = this.f95894a;
        if (!(hVar instanceof n0) || ((n0) hVar).n() != 0) {
            return null;
        }
        return b1.L((n0) this.f95894a, false);
    }

    public c0 o() {
        return this.f95894a.o();
    }
}
