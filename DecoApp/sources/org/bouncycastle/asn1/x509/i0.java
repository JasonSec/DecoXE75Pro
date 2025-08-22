package org.bouncycastle.asn1.x509;

import ok.a;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.util.Strings;

public class i0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private w f97316a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f97317b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f97318c;

    /* renamed from: d  reason: collision with root package name */
    private y0 f97319d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f97320e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f97321f;

    /* renamed from: g  reason: collision with root package name */
    private f0 f97322g;

    private i0(f0 f0Var) {
        this.f97322g = f0Var;
        for (int i10 = 0; i10 != f0Var.size(); i10++) {
            n0 k02 = n0.k0(f0Var.c0(i10));
            int n10 = k02.n();
            if (n10 == 0) {
                this.f97316a = w.L(k02, true);
            } else if (n10 == 1) {
                this.f97317b = f.b0(k02, false).d0();
            } else if (n10 == 2) {
                this.f97318c = f.b0(k02, false).d0();
            } else if (n10 == 3) {
                this.f97319d = new y0(d.c0(k02, false));
            } else if (n10 == 4) {
                this.f97320e = f.b0(k02, false).d0();
            } else if (n10 == 5) {
                this.f97321f = f.b0(k02, false).d0();
            } else {
                throw new IllegalArgumentException("unknown tag in IssuingDistributionPoint");
            }
        }
    }

    public i0(w wVar, boolean z10, boolean z11) {
        this(wVar, false, false, (y0) null, z10, z11);
    }

    public i0(w wVar, boolean z10, boolean z11, y0 y0Var, boolean z12, boolean z13) {
        this.f97316a = wVar;
        this.f97320e = z12;
        this.f97321f = z13;
        this.f97318c = z11;
        this.f97317b = z10;
        this.f97319d = y0Var;
        i iVar = new i(6);
        if (wVar != null) {
            iVar.a(new n2(true, 0, (h) wVar));
        }
        if (z10) {
            iVar.a(new n2(false, 1, (h) f.c0(true)));
        }
        if (z11) {
            iVar.a(new n2(false, 2, (h) f.c0(true)));
        }
        if (y0Var != null) {
            iVar.a(new n2(false, 3, (h) y0Var));
        }
        if (z12) {
            iVar.a(new n2(false, 4, (h) f.c0(true)));
        }
        if (z13) {
            iVar.a(new n2(false, 5, (h) f.c0(true)));
        }
        this.f97322g = new j2(iVar);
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

    private String K(boolean z10) {
        return z10 ? a.f87262g : a.f87261f;
    }

    public static i0 Q(Object obj) {
        if (obj instanceof i0) {
            return (i0) obj;
        }
        if (obj != null) {
            return new i0(f0.a0(obj));
        }
        return null;
    }

    public static i0 S(n0 n0Var, boolean z10) {
        return Q(f0.b0(n0Var, z10));
    }

    public w L() {
        return this.f97316a;
    }

    public y0 T() {
        return this.f97319d;
    }

    public boolean V() {
        return this.f97320e;
    }

    public boolean W() {
        return this.f97321f;
    }

    public boolean X() {
        return this.f97318c;
    }

    public boolean Y() {
        return this.f97317b;
    }

    public c0 o() {
        return this.f97322g;
    }

    public String toString() {
        String e10 = Strings.e();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("IssuingDistributionPoint: [");
        stringBuffer.append(e10);
        w wVar = this.f97316a;
        if (wVar != null) {
            J(stringBuffer, e10, "distributionPoint", wVar.toString());
        }
        boolean z10 = this.f97317b;
        if (z10) {
            J(stringBuffer, e10, "onlyContainsUserCerts", K(z10));
        }
        boolean z11 = this.f97318c;
        if (z11) {
            J(stringBuffer, e10, "onlyContainsCACerts", K(z11));
        }
        y0 y0Var = this.f97319d;
        if (y0Var != null) {
            J(stringBuffer, e10, "onlySomeReasons", y0Var.toString());
        }
        boolean z12 = this.f97321f;
        if (z12) {
            J(stringBuffer, e10, "onlyContainsAttributeCerts", K(z12));
        }
        boolean z13 = this.f97320e;
        if (z13) {
            J(stringBuffer, e10, "indirectCRL", K(z13));
        }
        stringBuffer.append("]");
        stringBuffer.append(e10);
        return stringBuffer.toString();
    }
}
