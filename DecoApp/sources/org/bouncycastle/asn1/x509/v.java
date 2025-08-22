package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.util.Strings;

public class v extends w {

    /* renamed from: a  reason: collision with root package name */
    w f97578a;

    /* renamed from: b  reason: collision with root package name */
    y0 f97579b;

    /* renamed from: c  reason: collision with root package name */
    c0 f97580c;

    public v(f0 f0Var) {
        for (int i10 = 0; i10 != f0Var.size(); i10++) {
            n0 k02 = n0.k0(f0Var.c0(i10));
            int n10 = k02.n();
            if (n10 == 0) {
                this.f97578a = w.L(k02, true);
            } else if (n10 == 1) {
                this.f97579b = new y0((d) u1.k0(k02, false));
            } else if (n10 == 2) {
                this.f97580c = c0.Q(k02, false);
            } else {
                throw new IllegalArgumentException("Unknown tag encountered in structure: " + k02.n());
            }
        }
    }

    public v(w wVar, y0 y0Var, c0 c0Var) {
        this.f97578a = wVar;
        this.f97579b = y0Var;
        this.f97580c = c0Var;
    }

    private void J(StringBuffer stringBuffer, String str, String str2, String str3) {
        stringBuffer.append("    ");
        stringBuffer.append(str2);
        stringBuffer.append(":");
        stringBuffer.append(str);
        stringBuffer.append("    ");
        stringBuffer.append("    ");
        stringBuffer.append(str3);
        stringBuffer.append(str);
    }

    public static v Q(Object obj) {
        if (obj == null || (obj instanceof v)) {
            return (v) obj;
        }
        if (obj instanceof f0) {
            return new v((f0) obj);
        }
        throw new IllegalArgumentException("Invalid DistributionPoint: " + obj.getClass().getName());
    }

    public static v S(n0 n0Var, boolean z10) {
        return Q(f0.b0(n0Var, z10));
    }

    public c0 K() {
        return this.f97580c;
    }

    public w L() {
        return this.f97578a;
    }

    public y0 T() {
        return this.f97579b;
    }

    public c0 o() {
        i iVar = new i(3);
        w wVar = this.f97578a;
        if (wVar != null) {
            iVar.a(new n2(0, wVar));
        }
        y0 y0Var = this.f97579b;
        if (y0Var != null) {
            iVar.a(new n2(false, 1, (h) y0Var));
        }
        c0 c0Var = this.f97580c;
        if (c0Var != null) {
            iVar.a(new n2(false, 2, (h) c0Var));
        }
        return new j2(iVar);
    }

    public String toString() {
        String e10 = Strings.e();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DistributionPoint: [");
        stringBuffer.append(e10);
        w wVar = this.f97578a;
        if (wVar != null) {
            J(stringBuffer, e10, "distributionPoint", wVar.toString());
        }
        y0 y0Var = this.f97579b;
        if (y0Var != null) {
            J(stringBuffer, e10, "reasons", y0Var.toString());
        }
        c0 c0Var = this.f97580c;
        if (c0Var != null) {
            J(stringBuffer, e10, "cRLIssuer", c0Var.toString());
        }
        stringBuffer.append("]");
        stringBuffer.append(e10);
        return stringBuffer.toString();
    }
}
