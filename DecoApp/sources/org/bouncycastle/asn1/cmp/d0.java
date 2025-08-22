package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class d0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f95704a;

    private d0(f0 f0Var) {
        this.f95704a = f0Var;
    }

    public static d0 J(Object obj) {
        if (obj instanceof d0) {
            return (d0) obj;
        }
        if (obj != null) {
            return new d0(f0.a0(obj));
        }
        return null;
    }

    public t[] K() {
        int size = this.f95704a.size();
        t[] tVarArr = new t[size];
        for (int i10 = 0; i10 != size; i10++) {
            tVarArr[i10] = t.Z(this.f95704a.c0(i10));
        }
        return tVarArr;
    }

    public c0 o() {
        return this.f95704a;
    }
}
