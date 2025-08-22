package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class m0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private e0[] f97398a;

    /* renamed from: b  reason: collision with root package name */
    private e0[] f97399b;

    private m0(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            n0 k02 = n0.k0(d02.nextElement());
            int n10 = k02.n();
            if (n10 == 0) {
                this.f97398a = K(f0.b0(k02, false));
            } else if (n10 == 1) {
                this.f97399b = K(f0.b0(k02, false));
            } else {
                throw new IllegalArgumentException("Unknown tag encountered: " + k02.n());
            }
        }
    }

    public m0(e0[] e0VarArr, e0[] e0VarArr2) {
        this.f97398a = J(e0VarArr);
        this.f97399b = J(e0VarArr2);
    }

    private static e0[] J(e0[] e0VarArr) {
        if (e0VarArr == null) {
            return null;
        }
        int length = e0VarArr.length;
        e0[] e0VarArr2 = new e0[length];
        System.arraycopy(e0VarArr, 0, e0VarArr2, 0, length);
        return e0VarArr2;
    }

    private e0[] K(f0 f0Var) {
        int size = f0Var.size();
        e0[] e0VarArr = new e0[size];
        for (int i10 = 0; i10 != size; i10++) {
            e0VarArr[i10] = e0.K(f0Var.c0(i10));
        }
        return e0VarArr;
    }

    public static m0 Q(Object obj) {
        if (obj instanceof m0) {
            return (m0) obj;
        }
        if (obj != null) {
            return new m0(f0.a0(obj));
        }
        return null;
    }

    public e0[] L() {
        return J(this.f97399b);
    }

    public e0[] S() {
        return J(this.f97398a);
    }

    public c0 o() {
        i iVar = new i(2);
        if (this.f97398a != null) {
            iVar.a(new n2(false, 0, (h) new j2((h[]) this.f97398a)));
        }
        if (this.f97399b != null) {
            iVar.a(new n2(false, 1, (h) new j2((h[]) this.f97399b)));
        }
        return new j2(iVar);
    }
}
