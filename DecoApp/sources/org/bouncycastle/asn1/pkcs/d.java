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

public class d extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f96748a;

    /* renamed from: b  reason: collision with root package name */
    private h f96749b;

    private d(f0 f0Var) {
        this.f96748a = y.e0(f0Var.c0(0));
        this.f96749b = n0.k0(f0Var.c0(1)).m0();
    }

    public d(y yVar, h hVar) {
        this.f96748a = yVar;
        this.f96749b = hVar;
    }

    public static d L(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public y J() {
        return this.f96748a;
    }

    public h K() {
        return this.f96749b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96748a);
        iVar.a(new n2(0, this.f96749b));
        return new j2(iVar);
    }
}
