package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class u extends w {

    /* renamed from: a  reason: collision with root package name */
    f0 f96314a;

    private u(f0 f0Var) {
        this.f96314a = f0Var;
    }

    public u(t[] tVarArr) {
        this.f96314a = new j2((h[]) tVarArr);
    }

    public static u K(Object obj) {
        if (obj instanceof u) {
            return (u) obj;
        }
        if (obj instanceof f0) {
            return new u(f0.a0(obj));
        }
        return null;
    }

    public t J(int i10) {
        return t.J(this.f96314a.c0(i10));
    }

    public c0 o() {
        return this.f96314a;
    }

    public int size() {
        return this.f96314a.size();
    }
}
