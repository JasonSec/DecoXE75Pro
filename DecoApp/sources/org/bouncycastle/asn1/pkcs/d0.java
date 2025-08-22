package org.bouncycastle.asn1.pkcs;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class d0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f96750a;

    /* renamed from: b  reason: collision with root package name */
    private l f96751b;

    /* renamed from: c  reason: collision with root package name */
    private b f96752c;

    /* renamed from: d  reason: collision with root package name */
    private h0 f96753d;

    /* renamed from: e  reason: collision with root package name */
    private b f96754e;

    /* renamed from: f  reason: collision with root package name */
    private z f96755f;

    /* renamed from: g  reason: collision with root package name */
    private h0 f96756g;

    public d0(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f96750a = (t) d02.nextElement();
        this.f96751b = l.K(d02.nextElement());
        this.f96752c = b.K(d02.nextElement());
        Object nextElement = d02.nextElement();
        if (nextElement instanceof n0) {
            this.f96753d = h0.a0((n0) nextElement, false);
            nextElement = d02.nextElement();
        } else {
            this.f96753d = null;
        }
        this.f96754e = b.K(nextElement);
        this.f96755f = z.Z(d02.nextElement());
        if (d02.hasMoreElements()) {
            this.f96756g = h0.a0((n0) d02.nextElement(), false);
        } else {
            this.f96756g = null;
        }
    }

    public d0(t tVar, l lVar, b bVar, h0 h0Var, b bVar2, z zVar, h0 h0Var2) {
        this.f96750a = tVar;
        this.f96751b = lVar;
        this.f96752c = bVar;
        this.f96753d = h0Var;
        this.f96754e = bVar2;
        this.f96755f = zVar;
        this.f96756g = h0Var2;
    }

    public static d0 S(Object obj) {
        if (obj instanceof d0) {
            return (d0) obj;
        }
        if (obj instanceof f0) {
            return new d0((f0) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public h0 J() {
        return this.f96753d;
    }

    public b K() {
        return this.f96752c;
    }

    public b L() {
        return this.f96754e;
    }

    public z Q() {
        return this.f96755f;
    }

    public l T() {
        return this.f96751b;
    }

    public h0 V() {
        return this.f96756g;
    }

    public t W() {
        return this.f96750a;
    }

    public c0 o() {
        i iVar = new i(7);
        iVar.a(this.f96750a);
        iVar.a(this.f96751b);
        iVar.a(this.f96752c);
        h0 h0Var = this.f96753d;
        if (h0Var != null) {
            iVar.a(new n2(false, 0, (h) h0Var));
        }
        iVar.a(this.f96754e);
        iVar.a(this.f96755f);
        h0 h0Var2 = this.f96756g;
        if (h0Var2 != null) {
            iVar.a(new n2(false, 1, (h) h0Var2));
        }
        return new j2(iVar);
    }
}
