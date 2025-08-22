package org.bouncycastle.asn1.x500;

import org.bouncycastle.asn1.c;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.w;

public class b extends w implements g, k0 {

    /* renamed from: a  reason: collision with root package name */
    private k0 f97142a;

    public b(String str) {
        this.f97142a = new p2(str);
    }

    private b(c cVar) {
        this.f97142a = cVar;
    }

    private b(d0 d0Var) {
        this.f97142a = d0Var;
    }

    private b(l0 l0Var) {
        this.f97142a = l0Var;
    }

    private b(r0 r0Var) {
        this.f97142a = r0Var;
    }

    private b(s0 s0Var) {
        this.f97142a = s0Var;
    }

    public static b J(Object obj) {
        if (obj == null || (obj instanceof b)) {
            return (b) obj;
        }
        if (obj instanceof l0) {
            return new b((l0) obj);
        }
        if (obj instanceof d0) {
            return new b((d0) obj);
        }
        if (obj instanceof s0) {
            return new b((s0) obj);
        }
        if (obj instanceof r0) {
            return new b((r0) obj);
        }
        if (obj instanceof c) {
            return new b((c) obj);
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static b K(n0 n0Var, boolean z10) {
        if (z10) {
            return J(n0Var.m0());
        }
        throw new IllegalArgumentException("choice item must be explicitly tagged");
    }

    public String getString() {
        return this.f97142a.getString();
    }

    public c0 o() {
        return ((h) this.f97142a).o();
    }

    public String toString() {
        return this.f97142a.getString();
    }
}
