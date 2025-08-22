package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class z extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f95843a;

    public z(y yVar) {
        this.f95843a = new j2((h) yVar);
    }

    private z(f0 f0Var) {
        this.f95843a = f0Var;
    }

    public z(y[] yVarArr) {
        this.f95843a = new j2((h[]) yVarArr);
    }

    public static z J(Object obj) {
        if (obj instanceof z) {
            return (z) obj;
        }
        if (obj != null) {
            return new z(f0.a0(obj));
        }
        return null;
    }

    public y[] K() {
        int size = this.f95843a.size();
        y[] yVarArr = new y[size];
        for (int i10 = 0; i10 != size; i10++) {
            yVarArr[i10] = y.S(this.f95843a.c0(i10));
        }
        return yVarArr;
    }

    public c0 o() {
        return this.f95843a;
    }
}
