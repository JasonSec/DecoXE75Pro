package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.b3;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;

public class c extends w {

    /* renamed from: a  reason: collision with root package name */
    private h0 f95859a;

    private c(h0 h0Var) {
        this.f95859a = h0Var;
    }

    public c(i iVar) {
        this.f95859a = new b3(iVar);
    }

    public static c K(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(h0.Z(obj));
        }
        return null;
    }

    public static c L(n0 n0Var, boolean z10) {
        return K(h0.a0(n0Var, z10));
    }

    public a[] J() {
        int size = this.f95859a.size();
        a[] aVarArr = new a[size];
        for (int i10 = 0; i10 != size; i10++) {
            aVarArr[i10] = a.Q(this.f95859a.b0(i10));
        }
        return aVarArr;
    }

    public c0 o() {
        return this.f95859a;
    }
}
