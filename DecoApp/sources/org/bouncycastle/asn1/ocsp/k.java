package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;

public class k extends w {

    /* renamed from: a  reason: collision with root package name */
    y f96663a;

    /* renamed from: b  reason: collision with root package name */
    z f96664b;

    private k(f0 f0Var) {
        this.f96663a = (y) f0Var.c0(0);
        this.f96664b = (z) f0Var.c0(1);
    }

    public k(y yVar, z zVar) {
        this.f96663a = yVar;
        this.f96664b = zVar;
    }

    public static k J(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(f0.a0(obj));
        }
        return null;
    }

    public static k K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public z L() {
        return this.f96664b;
    }

    public y Q() {
        return this.f96663a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96663a);
        iVar.a(this.f96664b);
        return new j2(iVar);
    }
}
