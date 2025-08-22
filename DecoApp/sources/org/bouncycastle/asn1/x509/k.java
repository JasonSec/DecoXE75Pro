package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.util.Strings;

public class k extends w {

    /* renamed from: a  reason: collision with root package name */
    f0 f97353a;

    private k(f0 f0Var) {
        this.f97353a = f0Var;
    }

    public k(v[] vVarArr) {
        this.f97353a = null;
        this.f97353a = new j2((h[]) vVarArr);
    }

    public static k J(z zVar) {
        return L(z.W(zVar, y.f97641s));
    }

    public static k L(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(f0.a0(obj));
        }
        return null;
    }

    public static k Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public v[] K() {
        v[] vVarArr = new v[this.f97353a.size()];
        for (int i10 = 0; i10 != this.f97353a.size(); i10++) {
            vVarArr[i10] = v.Q(this.f97353a.c0(i10));
        }
        return vVarArr;
    }

    public c0 o() {
        return this.f97353a;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String e10 = Strings.e();
        stringBuffer.append("CRLDistPoint:");
        stringBuffer.append(e10);
        v[] K = K();
        for (int i10 = 0; i10 != K.length; i10++) {
            stringBuffer.append("    ");
            stringBuffer.append(K[i10]);
            stringBuffer.append(e10);
        }
        return stringBuffer.toString();
    }
}
