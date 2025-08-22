package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class p0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final y f97440a;

    /* renamed from: b  reason: collision with root package name */
    private final h f97441b;

    private p0(f0 f0Var) {
        this.f97440a = y.e0(f0Var.c0(0));
        this.f97441b = n0.k0(f0Var.c0(1)).m0();
    }

    public p0(y yVar, h hVar) {
        this.f97440a = yVar;
        this.f97441b = hVar;
    }

    public static p0 J(Object obj) {
        if (obj instanceof p0) {
            return (p0) obj;
        }
        if (obj != null) {
            return new p0(f0.a0(obj));
        }
        return null;
    }

    public y K() {
        return this.f97440a;
    }

    public h L() {
        return this.f97441b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97440a);
        iVar.a(new n2(true, 0, this.f97441b));
        return new j2(iVar);
    }
}
