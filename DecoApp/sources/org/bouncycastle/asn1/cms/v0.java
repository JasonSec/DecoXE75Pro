package org.bouncycastle.asn1.cms;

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

public class v0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f95998a;

    /* renamed from: b  reason: collision with root package name */
    private u0 f95999b;

    /* renamed from: c  reason: collision with root package name */
    private b f96000c;

    /* renamed from: d  reason: collision with root package name */
    private h0 f96001d;

    /* renamed from: e  reason: collision with root package name */
    private b f96002e;

    /* renamed from: f  reason: collision with root package name */
    private z f96003f;

    /* renamed from: g  reason: collision with root package name */
    private h0 f96004g;

    public v0(u0 u0Var, b bVar, c cVar, b bVar2, z zVar, c cVar2) {
        this.f95998a = u0Var.L() ? new t(3) : new t(1);
        this.f95999b = u0Var;
        this.f96000c = bVar;
        this.f96001d = h0.Z(cVar);
        this.f96002e = bVar2;
        this.f96003f = zVar;
        this.f96004g = h0.Z(cVar2);
    }

    public v0(u0 u0Var, b bVar, h0 h0Var, b bVar2, z zVar, h0 h0Var2) {
        this.f95998a = u0Var.L() ? new t(3) : new t(1);
        this.f95999b = u0Var;
        this.f96000c = bVar;
        this.f96001d = h0Var;
        this.f96002e = bVar2;
        this.f96003f = zVar;
        this.f96004g = h0Var2;
    }

    private v0(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f95998a = (t) d02.nextElement();
        this.f95999b = u0.K(d02.nextElement());
        this.f96000c = b.K(d02.nextElement());
        Object nextElement = d02.nextElement();
        if (nextElement instanceof n0) {
            this.f96001d = h0.a0((n0) nextElement, false);
            nextElement = d02.nextElement();
        } else {
            this.f96001d = null;
        }
        this.f96002e = b.K(nextElement);
        this.f96003f = z.Z(d02.nextElement());
        if (d02.hasMoreElements()) {
            this.f96004g = h0.a0((n0) d02.nextElement(), false);
        } else {
            this.f96004g = null;
        }
    }

    public static v0 S(Object obj) throws IllegalArgumentException {
        if (obj instanceof v0) {
            return (v0) obj;
        }
        if (obj != null) {
            return new v0(f0.a0(obj));
        }
        return null;
    }

    public h0 J() {
        return this.f96001d;
    }

    public b K() {
        return this.f96000c;
    }

    public b L() {
        return this.f96002e;
    }

    public z Q() {
        return this.f96003f;
    }

    public u0 T() {
        return this.f95999b;
    }

    public h0 V() {
        return this.f96004g;
    }

    public t W() {
        return this.f95998a;
    }

    public c0 o() {
        i iVar = new i(7);
        iVar.a(this.f95998a);
        iVar.a(this.f95999b);
        iVar.a(this.f96000c);
        h0 h0Var = this.f96001d;
        if (h0Var != null) {
            iVar.a(new n2(false, 0, (h) h0Var));
        }
        iVar.a(this.f96002e);
        iVar.a(this.f96003f);
        h0 h0Var2 = this.f96004g;
        if (h0Var2 != null) {
            iVar.a(new n2(false, 1, (h) h0Var2));
        }
        return new j2(iVar);
    }
}
