package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class t extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f96312a;

    /* renamed from: b  reason: collision with root package name */
    private h f96313b;

    private t(f0 f0Var) {
        this.f96312a = y.e0(f0Var.c0(0));
        this.f96313b = f0Var.c0(1);
    }

    public t(y yVar, h hVar) {
        this.f96312a = yVar;
        this.f96313b = hVar;
    }

    public static t J(Object obj) {
        if (obj instanceof t) {
            return (t) obj;
        }
        if (obj != null) {
            return new t(f0.a0(obj));
        }
        return null;
    }

    public y K() {
        return new y(this.f96312a.d0());
    }

    public h L() {
        return this.f96313b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96312a);
        iVar.a(this.f96313b);
        return new j2(iVar);
    }
}
