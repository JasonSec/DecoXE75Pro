package org.bouncycastle.asn1.est;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    private final a[] f96343a;

    public b(a aVar) {
        this.f96343a = new a[]{aVar};
    }

    private b(f0 f0Var) {
        this.f96343a = new a[f0Var.size()];
        for (int i10 = 0; i10 != f0Var.size(); i10++) {
            this.f96343a[i10] = a.K(f0Var.c0(i10));
        }
    }

    public b(a[] aVarArr) {
        this.f96343a = c.a(aVarArr);
    }

    public static b K(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(f0.a0(obj));
        }
        return null;
    }

    public static b L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public a[] J() {
        return c.a(this.f96343a);
    }

    public c0 o() {
        return new j2((h[]) this.f96343a);
    }

    public int size() {
        return this.f96343a.length;
    }
}
