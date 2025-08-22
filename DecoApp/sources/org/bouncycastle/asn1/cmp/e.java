package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;

public class e extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f95705a;

    private e(f0 f0Var) {
        this.f95705a = f0Var;
    }

    public static e J(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(f0.a0(obj));
        }
        return null;
    }

    public i[] K() {
        int size = this.f95705a.size();
        i[] iVarArr = new i[size];
        for (int i10 = 0; i10 != size; i10++) {
            iVarArr[i10] = i.L(this.f95705a.c0(i10));
        }
        return iVarArr;
    }

    public c0 o() {
        return this.f95705a;
    }
}
