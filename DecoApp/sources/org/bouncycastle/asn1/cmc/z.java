package org.bouncycastle.asn1.cmc;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class z extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private final e f95649a;

    /* renamed from: b  reason: collision with root package name */
    private final c0 f95650b;

    /* renamed from: c  reason: collision with root package name */
    private final r f95651c;

    z(c0 c0Var) {
        this((e) null, c0Var, (r) null);
    }

    z(e eVar) {
        this(eVar, (c0) null, (r) null);
    }

    private z(e eVar, c0 c0Var, r rVar) {
        this.f95649a = eVar;
        this.f95650b = c0Var;
        this.f95651c = rVar;
    }

    z(r rVar) {
        this((e) null, (c0) null, rVar);
    }

    public static z J(Object obj) {
        if (obj instanceof z) {
            return (z) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof t) {
                return new z(e.J(o10));
            }
            if (o10 instanceof f0) {
                return ((f0) o10).c0(0) instanceof y ? new z(r.L(o10)) : new z(c0.J(o10));
            }
        } else if (obj instanceof byte[]) {
            try {
                return J(c0.V((byte[]) obj));
            } catch (IOException e10) {
                throw new IllegalArgumentException("parsing error: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance(): " + obj.getClass().getName());
    }

    public boolean K() {
        return this.f95651c != null;
    }

    public boolean L() {
        return this.f95649a != null;
    }

    public boolean Q() {
        return this.f95650b != null;
    }

    public c0 o() {
        c0 c0Var = this.f95650b;
        if (c0Var != null) {
            return c0Var.o();
        }
        e eVar = this.f95649a;
        return eVar != null ? eVar.o() : this.f95651c.o();
    }
}
