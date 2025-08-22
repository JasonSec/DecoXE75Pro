package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class m0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private b0 f95940a;

    /* renamed from: b  reason: collision with root package name */
    private z f95941b;

    public m0(b0 b0Var, z zVar) {
        this.f95940a = b0Var;
        this.f95941b = zVar;
    }

    private m0(f0 f0Var) {
        this.f95940a = b0.J(f0Var.c0(0));
        this.f95941b = (z) f0Var.c0(1);
    }

    public static m0 L(Object obj) {
        if (obj instanceof m0) {
            return (m0) obj;
        }
        if (obj != null) {
            return new m0(f0.a0(obj));
        }
        return null;
    }

    public static m0 Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public z J() {
        return this.f95941b;
    }

    public b0 K() {
        return this.f95940a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f95940a);
        iVar.a(this.f95941b);
        return new j2(iVar);
    }
}
