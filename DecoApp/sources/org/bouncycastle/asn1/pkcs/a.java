package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f96725a;

    /* renamed from: b  reason: collision with root package name */
    private h0 f96726b;

    public a(f0 f0Var) {
        this.f96725a = (y) f0Var.c0(0);
        this.f96726b = (h0) f0Var.c0(1);
    }

    public a(y yVar, h0 h0Var) {
        this.f96725a = yVar;
        this.f96726b = h0Var;
    }

    public static a Q(Object obj) {
        if (obj == null || (obj instanceof a)) {
            return (a) obj;
        }
        if (obj instanceof f0) {
            return new a((f0) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public y J() {
        return this.f96725a;
    }

    public h0 K() {
        return this.f96726b;
    }

    public h[] L() {
        return this.f96726b.g0();
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96725a);
        iVar.a(this.f96726b);
        return new j2(iVar);
    }
}
