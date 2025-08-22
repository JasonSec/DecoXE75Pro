package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    org.bouncycastle.asn1.x509.b f96630a;

    /* renamed from: b  reason: collision with root package name */
    z f96631b;

    /* renamed from: c  reason: collision with root package name */
    z f96632c;

    /* renamed from: d  reason: collision with root package name */
    t f96633d;

    private b(f0 f0Var) {
        this.f96630a = org.bouncycastle.asn1.x509.b.K(f0Var.c0(0));
        this.f96631b = (z) f0Var.c0(1);
        this.f96632c = (z) f0Var.c0(2);
        this.f96633d = (t) f0Var.c0(3);
    }

    public b(org.bouncycastle.asn1.x509.b bVar, z zVar, z zVar2, t tVar) {
        this.f96630a = bVar;
        this.f96631b = zVar;
        this.f96632c = zVar2;
        this.f96633d = tVar;
    }

    public static b K(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(f0.a0(obj));
        }
        return null;
    }

    public static b L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public org.bouncycastle.asn1.x509.b J() {
        return this.f96630a;
    }

    public z Q() {
        return this.f96632c;
    }

    public z S() {
        return this.f96631b;
    }

    public t T() {
        return this.f96633d;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f96630a);
        iVar.a(this.f96631b);
        iVar.a(this.f96632c);
        iVar.a(this.f96633d);
        return new j2(iVar);
    }
}
