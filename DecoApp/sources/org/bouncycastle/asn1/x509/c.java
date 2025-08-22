package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class c extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    h f97230a;

    /* renamed from: b  reason: collision with root package name */
    c0 f97231b;

    public c(c0 c0Var) {
        this.f97230a = c0Var;
        this.f97231b = c0Var.o();
    }

    public c(n1 n1Var) {
        this.f97230a = n1Var;
        this.f97231b = new n2(false, 0, (h) n1Var);
    }

    public static c J(Object obj) {
        if (obj == null || (obj instanceof c)) {
            return (c) obj;
        }
        if (obj instanceof n1) {
            return new c(n1.K(obj));
        }
        if (obj instanceof c0) {
            return new c((c0) obj);
        }
        if (obj instanceof n0) {
            return new c(n1.L((n0) obj, false));
        }
        if (obj instanceof f0) {
            return new c(c0.L(obj));
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public static c K(n0 n0Var, boolean z10) {
        return J(n0Var.m0());
    }

    public h L() {
        return this.f97230a;
    }

    public c0 o() {
        return this.f97231b;
    }
}
