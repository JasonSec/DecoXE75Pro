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

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private l f96626a;

    /* renamed from: b  reason: collision with root package name */
    private b f96627b;

    /* renamed from: c  reason: collision with root package name */
    private u1 f96628c;

    /* renamed from: d  reason: collision with root package name */
    private f0 f96629d;

    private a(f0 f0Var) {
        this.f96626a = l.J(f0Var.c0(0));
        this.f96627b = b.K(f0Var.c0(1));
        this.f96628c = (u1) f0Var.c0(2);
        if (f0Var.size() > 3) {
            this.f96629d = f0.b0((n0) f0Var.c0(3), true);
        }
    }

    public a(l lVar, b bVar, u1 u1Var, f0 f0Var) {
        this.f96626a = lVar;
        this.f96627b = bVar;
        this.f96628c = u1Var;
        this.f96629d = f0Var;
    }

    public static a K(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    public static a L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public f0 J() {
        return this.f96629d;
    }

    public u1 Q() {
        return this.f96628c;
    }

    public b S() {
        return this.f96627b;
    }

    public l T() {
        return this.f96626a;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f96626a);
        iVar.a(this.f96627b);
        iVar.a(this.f96628c);
        f0 f0Var = this.f96629d;
        if (f0Var != null) {
            iVar.a(new n2(true, 0, (h) f0Var));
        }
        return new j2(iVar);
    }
}
