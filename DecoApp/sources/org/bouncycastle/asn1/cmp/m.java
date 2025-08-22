package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class m extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f95746a;

    public m(o oVar) {
        this.f95746a = new j2((h) oVar);
    }

    private m(f0 f0Var) {
        this.f95746a = f0Var;
    }

    public m(o[] oVarArr) {
        this.f95746a = new j2((h[]) oVarArr);
    }

    public static m J(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(f0.a0(obj));
        }
        return null;
    }

    public o[] K() {
        int size = this.f95746a.size();
        o[] oVarArr = new o[size];
        for (int i10 = 0; i10 != size; i10++) {
            oVarArr[i10] = o.L(this.f95746a.c0(i10));
        }
        return oVarArr;
    }

    public c0 o() {
        return this.f95746a;
    }
}
