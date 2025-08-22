package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;

public class c0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f95702a;

    private c0(f0 f0Var) {
        this.f95702a = f0Var;
    }

    public static c0 J(Object obj) {
        if (obj instanceof c0) {
            return (c0) obj;
        }
        if (obj != null) {
            return new c0(f0.a0(obj));
        }
        return null;
    }

    public k[] K() {
        int size = this.f95702a.size();
        k[] kVarArr = new k[size];
        for (int i10 = 0; i10 != size; i10++) {
            kVarArr[i10] = k.L(this.f95702a.c0(i10));
        }
        return kVarArr;
    }

    public org.bouncycastle.asn1.c0 o() {
        return this.f95702a;
    }
}
