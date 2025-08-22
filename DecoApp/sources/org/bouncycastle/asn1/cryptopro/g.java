package org.bouncycastle.asn1.cryptopro;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class g extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f96070a;

    /* renamed from: b  reason: collision with root package name */
    private y f96071b;

    /* renamed from: c  reason: collision with root package name */
    private y f96072c;

    private g(f0 f0Var) {
        this.f96070a = (y) f0Var.c0(0);
        this.f96071b = (y) f0Var.c0(1);
        if (f0Var.size() > 2) {
            this.f96072c = (y) f0Var.c0(2);
        }
    }

    public g(y yVar, y yVar2) {
        this.f96070a = yVar;
        this.f96071b = yVar2;
        this.f96072c = null;
    }

    public g(y yVar, y yVar2, y yVar3) {
        this.f96070a = yVar;
        this.f96071b = yVar2;
        this.f96072c = yVar3;
    }

    public static g L(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(f0.a0(obj));
        }
        return null;
    }

    public static g Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public y J() {
        return this.f96071b;
    }

    public y K() {
        return this.f96072c;
    }

    public y S() {
        return this.f96070a;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f96070a);
        iVar.a(this.f96071b);
        y yVar = this.f96072c;
        if (yVar != null) {
            iVar.a(yVar);
        }
        return new j2(iVar);
    }
}
