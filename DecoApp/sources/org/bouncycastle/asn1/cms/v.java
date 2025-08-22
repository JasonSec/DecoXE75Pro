package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class v extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private y0 f95995a;

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.asn1.tsp.g f95996b;

    /* renamed from: c  reason: collision with root package name */
    private f0 f95997c;

    public v(y0 y0Var) {
        this.f95995a = y0Var;
    }

    private v(n0 n0Var) {
        if (n0Var.n() == 0) {
            this.f95995a = y0.L(n0Var, false);
        } else if (n0Var.n() == 1) {
            this.f95996b = org.bouncycastle.asn1.tsp.g.S(n0Var, false);
        } else if (n0Var.n() == 2) {
            this.f95997c = f0.b0(n0Var, false);
        } else {
            throw new IllegalArgumentException("unknown tag in Evidence");
        }
    }

    public v(org.bouncycastle.asn1.tsp.g gVar) {
        this.f95996b = gVar;
    }

    public static v K(Object obj) {
        if (obj == null || (obj instanceof v)) {
            return (v) obj;
        }
        if (obj instanceof n0) {
            return new v(n0.k0(obj));
        }
        throw new IllegalArgumentException("unknown object in getInstance");
    }

    public static v L(n0 n0Var, boolean z10) {
        return K(n0Var.m0());
    }

    public org.bouncycastle.asn1.tsp.g J() {
        return this.f95996b;
    }

    public y0 Q() {
        return this.f95995a;
    }

    public c0 o() {
        y0 y0Var = this.f95995a;
        if (y0Var != null) {
            return new n2(false, 0, (h) y0Var);
        }
        org.bouncycastle.asn1.tsp.g gVar = this.f95996b;
        return gVar != null ? new n2(false, 1, (h) gVar) : new n2(false, 2, (h) this.f95997c);
    }
}
