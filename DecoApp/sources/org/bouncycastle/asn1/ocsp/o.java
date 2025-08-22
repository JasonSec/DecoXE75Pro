package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;

public class o extends w {

    /* renamed from: a  reason: collision with root package name */
    b f96676a;

    /* renamed from: b  reason: collision with root package name */
    u1 f96677b;

    /* renamed from: c  reason: collision with root package name */
    f0 f96678c;

    private o(f0 f0Var) {
        this.f96676a = b.K(f0Var.c0(0));
        this.f96677b = (u1) f0Var.c0(1);
        if (f0Var.size() == 3) {
            this.f96678c = f0.b0((n0) f0Var.c0(2), true);
        }
    }

    public o(b bVar, u1 u1Var) {
        this.f96676a = bVar;
        this.f96677b = u1Var;
    }

    public o(b bVar, u1 u1Var, f0 f0Var) {
        this.f96676a = bVar;
        this.f96677b = u1Var;
        this.f96678c = f0Var;
    }

    public static o K(Object obj) {
        if (obj instanceof o) {
            return (o) obj;
        }
        if (obj != null) {
            return new o(f0.a0(obj));
        }
        return null;
    }

    public static o L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public f0 J() {
        return this.f96678c;
    }

    public u1 Q() {
        return this.f96677b;
    }

    public b S() {
        return this.f96676a;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f96676a);
        iVar.a(this.f96677b);
        f0 f0Var = this.f96678c;
        if (f0Var != null) {
            iVar.a(new n2(true, 0, (h) f0Var));
        }
        return new j2(iVar);
    }
}
