package in;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cmp.b0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;

public class d extends w {

    /* renamed from: a  reason: collision with root package name */
    private b0 f87809a;

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.asn1.x509.b0 f87810b;

    public d(b0 b0Var) {
        this(b0Var, (org.bouncycastle.asn1.x509.b0) null);
    }

    public d(b0 b0Var, org.bouncycastle.asn1.x509.b0 b0Var2) {
        this.f87809a = b0Var;
        this.f87810b = b0Var2;
    }

    private d(f0 f0Var) {
        this.f87809a = b0.K(f0Var.c0(0));
        if (f0Var.size() > 1) {
            this.f87810b = org.bouncycastle.asn1.x509.b0.K(f0Var.c0(1));
        }
    }

    public static d J(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public static d K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public org.bouncycastle.asn1.x509.b0 L() {
        return this.f87810b;
    }

    public b0 Q() {
        return this.f87809a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f87809a);
        org.bouncycastle.asn1.x509.b0 b0Var = this.f87810b;
        if (b0Var != null) {
            iVar.a(b0Var);
        }
        return new j2(iVar);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DVCSErrorNotice {\ntransactionStatus: ");
        sb2.append(this.f87809a);
        sb2.append("\n");
        if (this.f87810b != null) {
            str = "transactionIdentifier: " + this.f87810b + "\n";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("}\n");
        return sb2.toString();
    }
}
