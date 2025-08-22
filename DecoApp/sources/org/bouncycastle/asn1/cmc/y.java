package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;

public class y extends w {

    /* renamed from: a  reason: collision with root package name */
    private final a f95646a;

    /* renamed from: b  reason: collision with root package name */
    private final org.bouncycastle.asn1.y f95647b;

    /* renamed from: c  reason: collision with root package name */
    private final h f95648c;

    public y(a aVar, org.bouncycastle.asn1.y yVar, h hVar) {
        this.f95646a = aVar;
        this.f95647b = yVar;
        this.f95648c = hVar;
    }

    private y(f0 f0Var) {
        if (f0Var.size() == 3) {
            this.f95646a = a.L(f0Var.c0(0));
            this.f95647b = org.bouncycastle.asn1.y.e0(f0Var.c0(1));
            this.f95648c = f0Var.c0(2);
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public static y K(Object obj) {
        if (obj instanceof y) {
            return (y) obj;
        }
        if (obj != null) {
            return new y(f0.a0(obj));
        }
        return null;
    }

    public static y L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public a J() {
        return this.f95646a;
    }

    public org.bouncycastle.asn1.y Q() {
        return this.f95647b;
    }

    public h S() {
        return this.f95648c;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95646a);
        iVar.a(this.f95647b);
        iVar.a(this.f95648c);
        return new j2(iVar);
    }
}
