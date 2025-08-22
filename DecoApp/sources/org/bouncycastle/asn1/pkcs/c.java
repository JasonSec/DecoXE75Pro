package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class c extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f96740a;

    /* renamed from: b  reason: collision with root package name */
    private h f96741b;

    private c(f0 f0Var) {
        this.f96740a = (y) f0Var.c0(0);
        this.f96741b = ((n0) f0Var.c0(1)).m0();
    }

    public c(y yVar, h hVar) {
        this.f96740a = yVar;
        this.f96741b = hVar;
    }

    public static c L(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(f0.a0(obj));
        }
        return null;
    }

    public y J() {
        return this.f96740a;
    }

    public h K() {
        return this.f96741b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96740a);
        iVar.a(new n2(0, this.f96741b));
        return new j2(iVar);
    }
}
