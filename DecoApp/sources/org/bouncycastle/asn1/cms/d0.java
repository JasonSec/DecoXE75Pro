package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class d0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f95872a;

    /* renamed from: b  reason: collision with root package name */
    private n0 f95873b;

    /* renamed from: c  reason: collision with root package name */
    private b f95874c;

    /* renamed from: d  reason: collision with root package name */
    private z f95875d;

    public d0(n0 n0Var, b bVar, z zVar) {
        this.f95872a = n0Var.o() instanceof n0 ? new t(2) : new t(0);
        this.f95873b = n0Var;
        this.f95874c = bVar;
        this.f95875d = zVar;
    }

    private d0(f0 f0Var) {
        this.f95872a = (t) f0Var.c0(0);
        this.f95873b = n0.K(f0Var.c0(1));
        this.f95874c = b.K(f0Var.c0(2));
        this.f95875d = (z) f0Var.c0(3);
    }

    public static d0 K(Object obj) {
        if (obj instanceof d0) {
            return (d0) obj;
        }
        if (obj != null) {
            return new d0(f0.a0(obj));
        }
        return null;
    }

    public z J() {
        return this.f95875d;
    }

    public b L() {
        return this.f95874c;
    }

    public n0 Q() {
        return this.f95873b;
    }

    public t S() {
        return this.f95872a;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f95872a);
        iVar.a(this.f95873b);
        iVar.a(this.f95874c);
        iVar.a(this.f95875d);
        return new j2(iVar);
    }
}
