package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;

public class h0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final a f95580a;

    /* renamed from: b  reason: collision with root package name */
    private final n f95581b;

    public h0(a aVar, n nVar) {
        this.f95580a = aVar;
        this.f95581b = nVar;
    }

    private h0(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f95580a = a.L(f0Var.c0(0));
            this.f95581b = n.L(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public static h0 J(Object obj) {
        if (obj instanceof h0) {
            return (h0) obj;
        }
        if (obj != null) {
            return new h0(f0.a0(obj));
        }
        return null;
    }

    public static h0 K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f95580a);
        iVar.a(this.f95581b);
        return new j2(iVar);
    }
}
