package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.d1;

public class p extends w {

    /* renamed from: a  reason: collision with root package name */
    d1 f97435a;

    /* renamed from: b  reason: collision with root package name */
    b f97436b;

    /* renamed from: c  reason: collision with root package name */
    d f97437c;

    /* renamed from: d  reason: collision with root package name */
    boolean f97438d = false;

    /* renamed from: e  reason: collision with root package name */
    int f97439e;

    private p(f0 f0Var) {
        if (f0Var.size() == 3) {
            this.f97435a = d1.K(f0Var.c0(0));
            this.f97436b = b.K(f0Var.c0(1));
            this.f97437c = u1.j0(f0Var.c0(2));
            return;
        }
        throw new IllegalArgumentException("sequence wrong size for CertificateList");
    }

    public static p J(Object obj) {
        if (obj instanceof p) {
            return (p) obj;
        }
        if (obj != null) {
            return new p(f0.a0(obj));
        }
        return null;
    }

    public static p K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public org.bouncycastle.asn1.x500.d L() {
        return this.f97435a.Q();
    }

    public j1 Q() {
        return this.f97435a.S();
    }

    public Enumeration S() {
        return this.f97435a.T();
    }

    public d1.b[] T() {
        return this.f97435a.V();
    }

    public d V() {
        return this.f97437c;
    }

    public b W() {
        return this.f97436b;
    }

    public d1 X() {
        return this.f97435a;
    }

    public j1 Y() {
        return this.f97435a.X();
    }

    public int Z() {
        return this.f97435a.Z();
    }

    public int hashCode() {
        if (!this.f97438d) {
            this.f97439e = super.hashCode();
            this.f97438d = true;
        }
        return this.f97439e;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f97435a);
        iVar.a(this.f97436b);
        iVar.a(this.f97437c);
        return new j2(iVar);
    }
}
