package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;

public class h0 extends w {

    /* renamed from: a  reason: collision with root package name */
    c0 f97309a;

    /* renamed from: b  reason: collision with root package name */
    t f97310b;

    /* renamed from: c  reason: collision with root package name */
    d f97311c;

    private h0(f0 f0Var) {
        if (f0Var.size() == 2 || f0Var.size() == 3) {
            this.f97309a = c0.L(f0Var.c0(0));
            this.f97310b = t.Z(f0Var.c0(1));
            if (f0Var.size() == 3) {
                this.f97311c = u1.j0(f0Var.c0(2));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public h0(org.bouncycastle.asn1.x500.d dVar, BigInteger bigInteger) {
        this(new c0(new b0(dVar)), new t(bigInteger));
    }

    public h0(c0 c0Var, BigInteger bigInteger) {
        this(c0Var, new t(bigInteger));
    }

    public h0(c0 c0Var, t tVar) {
        this.f97309a = c0Var;
        this.f97310b = tVar;
    }

    public static h0 J(Object obj) {
        if (obj instanceof h0) {
            return (h0) obj;
        }
        if (obj != null) {
            return new h0(f0.a0(obj));
        }
        return null;
    }

    public static h0 K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public c0 L() {
        return this.f97309a;
    }

    public d Q() {
        return this.f97311c;
    }

    public t S() {
        return this.f97310b;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f97309a);
        iVar.a(this.f97310b);
        d dVar = this.f97311c;
        if (dVar != null) {
            iVar.a(dVar);
        }
        return new j2(iVar);
    }
}
