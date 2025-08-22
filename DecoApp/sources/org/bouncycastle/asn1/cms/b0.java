package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class b0 extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private y f95857a;

    /* renamed from: b  reason: collision with root package name */
    private p0 f95858b;

    public b0(p0 p0Var) {
        this.f95857a = null;
        this.f95858b = p0Var;
    }

    public b0(y yVar) {
        this.f95857a = yVar;
        this.f95858b = null;
    }

    public static b0 J(Object obj) {
        if (obj == null || (obj instanceof b0)) {
            return (b0) obj;
        }
        if (obj instanceof f0) {
            return new b0(y.J(obj));
        }
        if (obj instanceof n0) {
            n0 n0Var = (n0) obj;
            if (n0Var.n() == 0) {
                return new b0(p0.L(n0Var, false));
            }
        }
        throw new IllegalArgumentException("Invalid KeyAgreeRecipientIdentifier: " + obj.getClass().getName());
    }

    public static b0 K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public y L() {
        return this.f95857a;
    }

    public p0 Q() {
        return this.f95858b;
    }

    public c0 o() {
        y yVar = this.f95857a;
        return yVar != null ? yVar.o() : new n2(false, 0, (h) this.f95858b);
    }
}
