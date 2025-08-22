package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class h extends w {

    /* renamed from: a  reason: collision with root package name */
    private a[] f97308a;

    private h(f0 f0Var) {
        if (f0Var.size() >= 1) {
            this.f97308a = new a[f0Var.size()];
            for (int i10 = 0; i10 != f0Var.size(); i10++) {
                this.f97308a[i10] = a.L(f0Var.c0(i10));
            }
            return;
        }
        throw new IllegalArgumentException("sequence may not be empty");
    }

    public h(a aVar) {
        this.f97308a = new a[]{aVar};
    }

    public h(y yVar, b0 b0Var) {
        this(new a(yVar, b0Var));
    }

    public h(a[] aVarArr) {
        this.f97308a = J(aVarArr);
    }

    private static a[] J(a[] aVarArr) {
        a[] aVarArr2 = new a[aVarArr.length];
        System.arraycopy(aVarArr, 0, aVarArr2, 0, aVarArr.length);
        return aVarArr2;
    }

    public static h K(z zVar) {
        return Q(z.W(zVar, y.A));
    }

    public static h Q(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(f0.a0(obj));
        }
        return null;
    }

    public a[] L() {
        return J(this.f97308a);
    }

    public c0 o() {
        return new j2((org.bouncycastle.asn1.h[]) this.f97308a);
    }

    public String toString() {
        return "AuthorityInformationAccess: Oid(" + this.f97308a[0].K().d0() + ")";
    }
}
