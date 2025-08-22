package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class n extends w implements k {

    /* renamed from: a  reason: collision with root package name */
    private y f95942a;

    /* renamed from: b  reason: collision with root package name */
    private h f95943b;

    private n(f0 f0Var) {
        if (f0Var.size() < 1 || f0Var.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        this.f95942a = (y) f0Var.c0(0);
        if (f0Var.size() > 1) {
            n0 n0Var = (n0) f0Var.c0(1);
            if (!n0Var.o0() || n0Var.n() != 0) {
                throw new IllegalArgumentException("Bad tag for 'content'");
            }
            this.f95943b = n0Var.m0();
        }
    }

    public n(y yVar, h hVar) {
        this.f95942a = yVar;
        this.f95943b = hVar;
    }

    public static n L(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(f0.a0(obj));
        }
        return null;
    }

    public static n Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public h J() {
        return this.f95943b;
    }

    public y K() {
        return this.f95942a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f95942a);
        h hVar = this.f95943b;
        if (hVar != null) {
            iVar.a(new n1(0, hVar));
        }
        return new i1(iVar);
    }
}
