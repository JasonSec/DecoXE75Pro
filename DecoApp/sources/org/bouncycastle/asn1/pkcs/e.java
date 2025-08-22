package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;

public class e extends w {

    /* renamed from: a  reason: collision with root package name */
    protected f f96757a;

    /* renamed from: b  reason: collision with root package name */
    protected b f96758b;

    /* renamed from: c  reason: collision with root package name */
    protected u1 f96759c;

    protected e() {
        this.f96757a = null;
        this.f96758b = null;
        this.f96759c = null;
    }

    public e(f0 f0Var) {
        this.f96757a = null;
        this.f96758b = null;
        this.f96759c = null;
        this.f96757a = f.K(f0Var.c0(0));
        this.f96758b = b.K(f0Var.c0(1));
        this.f96759c = (u1) f0Var.c0(2);
    }

    public e(f fVar, b bVar, u1 u1Var) {
        this.f96757a = fVar;
        this.f96758b = bVar;
        this.f96759c = u1Var;
    }

    public static e K(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(f0.a0(obj));
        }
        return null;
    }

    public f J() {
        return this.f96757a;
    }

    public u1 L() {
        return this.f96759c;
    }

    public b Q() {
        return this.f96758b;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f96757a);
        iVar.a(this.f96758b);
        iVar.a(this.f96759c);
        return new j2(iVar);
    }
}
