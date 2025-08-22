package in;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b0;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    private g f87818a;

    /* renamed from: b  reason: collision with root package name */
    private k f87819b;

    /* renamed from: c  reason: collision with root package name */
    private b0 f87820c;

    public f(g gVar, k kVar) {
        this(gVar, kVar, (b0) null);
    }

    public f(g gVar, k kVar, b0 b0Var) {
        this.f87818a = gVar;
        this.f87819b = kVar;
        this.f87820c = b0Var;
    }

    private f(f0 f0Var) {
        this.f87818a = g.Q(f0Var.c0(0));
        this.f87819b = k.K(f0Var.c0(1));
        if (f0Var.size() > 2) {
            this.f87820c = b0.K(f0Var.c0(2));
        }
    }

    public static f K(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(f0.a0(obj));
        }
        return null;
    }

    public static f L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public k J() {
        return this.f87819b;
    }

    public g Q() {
        return this.f87818a;
    }

    public b0 S() {
        return this.f87820c;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f87818a);
        iVar.a(this.f87819b);
        b0 b0Var = this.f87820c;
        if (b0Var != null) {
            iVar.a(b0Var);
        }
        return new j2(iVar);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DVCSRequest {\nrequestInformation: ");
        sb2.append(this.f87818a);
        sb2.append("\ndata: ");
        sb2.append(this.f87819b);
        sb2.append("\n");
        if (this.f87820c != null) {
            str = "transactionIdentifier: " + this.f87820c + "\n";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("}\n");
        return sb2.toString();
    }
}
