package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class k0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f95928a;

    /* renamed from: b  reason: collision with root package name */
    private h f95929b;

    private k0(f0 f0Var) {
        this.f95928a = y.e0(f0Var.c0(0));
        this.f95929b = f0Var.c0(1);
    }

    public k0(y yVar, h hVar) {
        this.f95928a = yVar;
        this.f95929b = hVar;
    }

    public static k0 L(Object obj) {
        if (obj instanceof k0) {
            return (k0) obj;
        }
        if (obj != null) {
            return new k0(f0.a0(obj));
        }
        return null;
    }

    public static k0 Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public h J() {
        return this.f95929b;
    }

    public y K() {
        return this.f95928a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f95928a);
        iVar.a(this.f95929b);
        return new j2(iVar);
    }
}
