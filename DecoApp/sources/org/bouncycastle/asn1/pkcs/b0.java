package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d3;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z2;

public class b0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f96737a;

    /* renamed from: b  reason: collision with root package name */
    private h f96738b;

    /* renamed from: c  reason: collision with root package name */
    private h0 f96739c;

    private b0(f0 f0Var) {
        this.f96737a = (y) f0Var.c0(0);
        this.f96738b = ((n0) f0Var.c0(1)).m0();
        if (f0Var.size() == 3) {
            this.f96739c = (h0) f0Var.c0(2);
        }
    }

    public b0(y yVar, h hVar) {
        this.f96737a = yVar;
        this.f96738b = hVar;
        this.f96739c = null;
    }

    public b0(y yVar, h hVar, h0 h0Var) {
        this.f96737a = yVar;
        this.f96738b = hVar;
        this.f96739c = h0Var;
    }

    public static b0 Q(Object obj) {
        if (obj instanceof b0) {
            return (b0) obj;
        }
        if (obj != null) {
            return new b0(f0.a0(obj));
        }
        return null;
    }

    public h0 J() {
        return this.f96739c;
    }

    public y K() {
        return this.f96737a;
    }

    public h L() {
        return this.f96738b;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f96737a);
        iVar.a(new d3(true, 0, this.f96738b));
        h0 h0Var = this.f96739c;
        if (h0Var != null) {
            iVar.a(h0Var);
        }
        return new z2(iVar);
    }
}
