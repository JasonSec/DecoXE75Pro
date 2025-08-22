package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class n extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f95747a;

    public n(o oVar) {
        this.f95747a = new j2((h) oVar);
    }

    private n(f0 f0Var) {
        this.f95747a = f0Var;
    }

    public n(o[] oVarArr) {
        this.f95747a = new j2((h[]) oVarArr);
    }

    public static n J(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(f0.a0(obj));
        }
        return null;
    }

    public o[] K() {
        int size = this.f95747a.size();
        o[] oVarArr = new o[size];
        for (int i10 = 0; i10 != size; i10++) {
            oVarArr[i10] = o.L(this.f95747a.c0(i10));
        }
        return oVarArr;
    }

    public c0 o() {
        return this.f95747a;
    }
}
