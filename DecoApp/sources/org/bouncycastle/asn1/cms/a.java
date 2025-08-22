package org.bouncycastle.asn1.cms;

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
    private y f95844a;

    /* renamed from: b  reason: collision with root package name */
    private h0 f95845b;

    private a(f0 f0Var) {
        this.f95844a = (y) f0Var.c0(0);
        this.f95845b = (h0) f0Var.c0(1);
    }

    public a(y yVar, h0 h0Var) {
        this.f95844a = yVar;
        this.f95845b = h0Var;
    }

    public static a Q(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    public y J() {
        return this.f95844a;
    }

    public h0 K() {
        return this.f95845b;
    }

    public h[] L() {
        return this.f95845b.g0();
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f95844a);
        iVar.a(this.f95845b);
        return new j2(iVar);
    }
}
