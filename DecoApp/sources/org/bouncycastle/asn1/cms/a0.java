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

public class a0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f95846a;

    /* renamed from: b  reason: collision with root package name */
    private z f95847b;

    /* renamed from: c  reason: collision with root package name */
    private b f95848c;

    /* renamed from: d  reason: collision with root package name */
    private z f95849d;

    public a0(z zVar, b bVar, z zVar2) {
        this.f95846a = new t(4);
        this.f95847b = zVar;
        this.f95848c = bVar;
        this.f95849d = zVar2;
    }

    public a0(f0 f0Var) {
        this.f95846a = (t) f0Var.c0(0);
        this.f95847b = z.K(f0Var.c0(1));
        this.f95848c = b.K(f0Var.c0(2));
        this.f95849d = (z) f0Var.c0(3);
    }

    public static a0 K(Object obj) {
        if (obj instanceof a0) {
            return (a0) obj;
        }
        if (obj != null) {
            return new a0(f0.a0(obj));
        }
        return null;
    }

    public static a0 L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public z J() {
        return this.f95849d;
    }

    public z Q() {
        return this.f95847b;
    }

    public b S() {
        return this.f95848c;
    }

    public t T() {
        return this.f95846a;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f95846a);
        iVar.a(this.f95847b);
        iVar.a(this.f95848c);
        iVar.a(this.f95849d);
        return new j2(iVar);
    }
}
