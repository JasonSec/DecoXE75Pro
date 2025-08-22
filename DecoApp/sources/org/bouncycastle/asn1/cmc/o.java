package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class o extends w {

    /* renamed from: a  reason: collision with root package name */
    private final f0 f95619a;

    public o(d dVar) {
        this.f95619a = new j2((h) dVar);
    }

    private o(f0 f0Var) {
        if (f0Var.size() == 1) {
            this.f95619a = f0.a0(f0Var.c0(0));
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public o(d[] dVarArr) {
        this.f95619a = new j2((h[]) dVarArr);
    }

    public static o K(Object obj) {
        if (obj instanceof o) {
            return (o) obj;
        }
        if (obj != null) {
            return new o(f0.a0(obj));
        }
        return null;
    }

    public d[] J() {
        d[] dVarArr = new d[this.f95619a.size()];
        for (int i10 = 0; i10 != this.f95619a.size(); i10++) {
            dVarArr[i10] = d.L(this.f95619a.c0(i10));
        }
        return dVarArr;
    }

    public c0 o() {
        return new j2((h) this.f95619a);
    }
}
