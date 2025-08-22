package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.util.Strings;

public class w extends org.bouncycastle.asn1.w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f97585c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f97586d = 1;

    /* renamed from: a  reason: collision with root package name */
    h f97587a;

    /* renamed from: b  reason: collision with root package name */
    int f97588b;

    public w(int i10, h hVar) {
        this.f97588b = i10;
        this.f97587a = hVar;
    }

    public w(n0 n0Var) {
        int n10 = n0Var.n();
        this.f97588b = n10;
        this.f97587a = n10 == 0 ? c0.Q(n0Var, false) : h0.a0(n0Var, false);
    }

    public w(c0 c0Var) {
        this(0, c0Var);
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

    public static w K(Object obj) {
        if (obj == null || (obj instanceof w)) {
            return (w) obj;
        }
        if (obj instanceof n0) {
            return new w((n0) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public static w L(n0 n0Var, boolean z10) {
        return K(n0.l0(n0Var, true));
    }

    public h Q() {
        return this.f97587a;
    }

    public int S() {
        return this.f97588b;
    }

    public c0 o() {
        return new n2(false, this.f97588b, this.f97587a);
    }

    public String toString() {
        String str;
        String str2;
        String e10 = Strings.e();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DistributionPointName: [");
        stringBuffer.append(e10);
        if (this.f97588b == 0) {
            str2 = this.f97587a.toString();
            str = "fullName";
        } else {
            str2 = this.f97587a.toString();
            str = "nameRelativeToCRLIssuer";
        }
        J(stringBuffer, e10, str, str2);
        stringBuffer.append("]");
        stringBuffer.append(e10);
        return stringBuffer.toString();
    }
}
