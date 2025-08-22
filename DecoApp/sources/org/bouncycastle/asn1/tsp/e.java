package org.bouncycastle.asn1.tsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cms.a;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;

public class e extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f97046a;

    private e(f0 f0Var) {
        this.f97046a = f0Var;
    }

    public e(a[] aVarArr) {
        this.f97046a = new j2((h[]) aVarArr);
    }

    public static e K(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(f0.a0(obj));
        }
        return null;
    }

    public static e L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public a[] J() {
        int size = this.f97046a.size();
        a[] aVarArr = new a[size];
        for (int i10 = 0; i10 != size; i10++) {
            aVarArr[i10] = a.Q(this.f97046a.c0(i10));
        }
        return aVarArr;
    }

    public c0 o() {
        return this.f97046a;
    }
}
