package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.Strings;

public class c0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final b0[] f97232a;

    private c0(f0 f0Var) {
        this.f97232a = new b0[f0Var.size()];
        for (int i10 = 0; i10 != f0Var.size(); i10++) {
            this.f97232a[i10] = b0.K(f0Var.c0(i10));
        }
    }

    public c0(b0 b0Var) {
        this.f97232a = new b0[]{b0Var};
    }

    public c0(b0[] b0VarArr) {
        this.f97232a = J(b0VarArr);
    }

    private static b0[] J(b0[] b0VarArr) {
        b0[] b0VarArr2 = new b0[b0VarArr.length];
        System.arraycopy(b0VarArr, 0, b0VarArr2, 0, b0VarArr.length);
        return b0VarArr2;
    }

    public static c0 K(z zVar, y yVar) {
        return L(z.W(zVar, yVar));
    }

    public static c0 L(Object obj) {
        if (obj instanceof c0) {
            return (c0) obj;
        }
        if (obj != null) {
            return new c0(f0.a0(obj));
        }
        return null;
    }

    public static c0 Q(n0 n0Var, boolean z10) {
        return new c0(f0.b0(n0Var, z10));
    }

    public b0[] S() {
        return J(this.f97232a);
    }

    public org.bouncycastle.asn1.c0 o() {
        return new j2((h[]) this.f97232a);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String e10 = Strings.e();
        stringBuffer.append("GeneralNames:");
        stringBuffer.append(e10);
        for (int i10 = 0; i10 != this.f97232a.length; i10++) {
            stringBuffer.append("    ");
            stringBuffer.append(this.f97232a[i10]);
            stringBuffer.append(e10);
        }
        return stringBuffer.toString();
    }
}
