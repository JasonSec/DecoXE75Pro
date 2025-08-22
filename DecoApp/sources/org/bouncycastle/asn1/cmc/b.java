package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    private final a[] f95502a;

    public b(a aVar) {
        this.f95502a = new a[]{aVar};
    }

    private b(f0 f0Var) {
        this.f95502a = k0.c(f0Var);
    }

    public b(a[] aVarArr) {
        this.f95502a = k0.a(aVarArr);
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
        return k0.a(this.f95502a);
    }

    public c0 o() {
        return new j2((h[]) this.f95502a);
    }
}
