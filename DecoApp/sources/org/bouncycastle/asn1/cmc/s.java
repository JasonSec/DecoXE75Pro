package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.y;

public class s extends w {

    /* renamed from: a  reason: collision with root package name */
    private final y[] f95630a;

    private s(f0 f0Var) {
        this.f95630a = new y[f0Var.size()];
        for (int i10 = 0; i10 != f0Var.size(); i10++) {
            this.f95630a[i10] = y.S(f0Var.c0(i10));
        }
    }

    public s(y yVar) {
        this.f95630a = new y[]{yVar};
    }

    public s(y[] yVarArr) {
        this.f95630a = k0.b(yVarArr);
    }

    public static s K(Object obj) {
        if (obj instanceof s) {
            return (s) obj;
        }
        if (obj != null) {
            return new s(f0.a0(obj));
        }
        return null;
    }

    public static s L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public y[] J() {
        return k0.b(this.f95630a);
    }

    public c0 o() {
        return new j2((h[]) this.f95630a);
    }
}
