package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class z0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private c0 f97676a;

    /* renamed from: b  reason: collision with root package name */
    private b0 f97677b;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public z0(String str) {
        this(new b0(6, str == null ? "" : str));
    }

    private z0(f0 f0Var) {
        if (f0Var.size() < 1 || f0Var.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        for (int i10 = 0; i10 != f0Var.size(); i10++) {
            n0 k02 = n0.k0(f0Var.c0(i10));
            int n10 = k02.n();
            if (n10 == 0) {
                this.f97676a = c0.Q(k02, false);
            } else if (n10 == 1) {
                this.f97677b = b0.L(k02, true);
            } else {
                throw new IllegalArgumentException("Unknown tag in RoleSyntax");
            }
        }
    }

    public z0(b0 b0Var) {
        this((c0) null, b0Var);
    }

    public z0(c0 c0Var, b0 b0Var) {
        if (b0Var == null || b0Var.n() != 6 || ((k0) b0Var.Q()).getString().equals("")) {
            throw new IllegalArgumentException("the role name MUST be non empty and MUST use the URI option of GeneralName");
        }
        this.f97676a = c0Var;
        this.f97677b = b0Var;
    }

    public static z0 J(Object obj) {
        if (obj instanceof z0) {
            return (z0) obj;
        }
        if (obj != null) {
            return new z0(f0.a0(obj));
        }
        return null;
    }

    public c0 K() {
        return this.f97676a;
    }

    public String[] L() {
        c0 c0Var = this.f97676a;
        if (c0Var == null) {
            return new String[0];
        }
        b0[] S = c0Var.S();
        String[] strArr = new String[S.length];
        for (int i10 = 0; i10 < S.length; i10++) {
            h Q = S[i10].Q();
            if (Q instanceof k0) {
                strArr[i10] = ((k0) Q).getString();
            } else {
                strArr[i10] = Q.toString();
            }
        }
        return strArr;
    }

    public b0 Q() {
        return this.f97677b;
    }

    public String S() {
        return ((k0) this.f97677b.Q()).getString();
    }

    public c0 o() {
        i iVar = new i(2);
        c0 c0Var = this.f97676a;
        if (c0Var != null) {
            iVar.a(new n2(false, 0, (h) c0Var));
        }
        iVar.a(new n2(true, 1, (h) this.f97677b));
        return new j2(iVar);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("Name: " + S() + " - Auth: ");
        c0 c0Var = this.f97676a;
        if (c0Var == null || c0Var.S().length == 0) {
            stringBuffer.append("N/A");
        } else {
            String[] L = L();
            stringBuffer.append('[');
            stringBuffer.append(L[0]);
            for (int i10 = 1; i10 < L.length; i10++) {
                stringBuffer.append(", ");
                stringBuffer.append(L[i10]);
            }
            stringBuffer.append(']');
        }
        return stringBuffer.toString();
    }
}
