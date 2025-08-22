package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class r extends w {

    /* renamed from: a  reason: collision with root package name */
    private final s0[] f97501a;

    private r(f0 f0Var) {
        this.f97501a = new s0[f0Var.size()];
        for (int i10 = 0; i10 != f0Var.size(); i10++) {
            this.f97501a[i10] = s0.J(f0Var.c0(i10));
        }
    }

    public r(s0 s0Var) {
        this.f97501a = new s0[]{s0Var};
    }

    public r(s0[] s0VarArr) {
        this.f97501a = J(s0VarArr);
    }

    private static s0[] J(s0[] s0VarArr) {
        s0[] s0VarArr2 = new s0[s0VarArr.length];
        System.arraycopy(s0VarArr, 0, s0VarArr2, 0, s0VarArr.length);
        return s0VarArr2;
    }

    public static r K(z zVar) {
        return L(z.W(zVar, y.f97642t));
    }

    public static r L(Object obj) {
        if (obj instanceof r) {
            return (r) obj;
        }
        if (obj != null) {
            return new r(f0.a0(obj));
        }
        return null;
    }

    public static r Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public s0 S(y yVar) {
        int i10 = 0;
        while (true) {
            s0[] s0VarArr = this.f97501a;
            if (i10 == s0VarArr.length) {
                return null;
            }
            if (yVar.T(s0VarArr[i10].K())) {
                return this.f97501a[i10];
            }
            i10++;
        }
    }

    public s0[] T() {
        return J(this.f97501a);
    }

    public c0 o() {
        return new j2((h[]) this.f97501a);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (s0 append : this.f97501a) {
            if (stringBuffer.length() != 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(append);
        }
        return "CertificatePolicies: [" + stringBuffer + "]";
    }
}
