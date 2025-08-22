package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class l0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f95745a;

    public l0(i0 i0Var) {
        this.f95745a = new j2((h) i0Var);
    }

    private l0(f0 f0Var) {
        this.f95745a = f0Var;
    }

    public l0(i0[] i0VarArr) {
        this.f95745a = new j2((h[]) i0VarArr);
    }

    public static l0 J(Object obj) {
        if (obj instanceof l0) {
            return (l0) obj;
        }
        if (obj != null) {
            return new l0(f0.a0(obj));
        }
        return null;
    }

    public i0[] K() {
        int size = this.f95745a.size();
        i0[] i0VarArr = new i0[size];
        for (int i10 = 0; i10 != size; i10++) {
            i0VarArr[i10] = i0.L(this.f95745a.c0(i10));
        }
        return i0VarArr;
    }

    public c0 o() {
        return this.f95745a;
    }
}
