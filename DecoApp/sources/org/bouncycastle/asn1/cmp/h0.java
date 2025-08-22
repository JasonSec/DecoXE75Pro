package org.bouncycastle.asn1.cmp;

import gn.c;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.z;

public class h0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private a0 f95720a;

    /* renamed from: b  reason: collision with root package name */
    private c f95721b;

    /* renamed from: c  reason: collision with root package name */
    private o f95722c;

    /* renamed from: d  reason: collision with root package name */
    private o f95723d;

    /* renamed from: e  reason: collision with root package name */
    private z f95724e;

    private h0(f0 f0Var) {
        this.f95720a = a0.J(f0Var.c0(0));
        this.f95721b = c.J(f0Var.c0(1));
        this.f95722c = o.d0(f0Var.c0(2));
        this.f95723d = o.d0(f0Var.c0(3));
        if (f0Var.size() > 4) {
            this.f95724e = z.X(f0Var.c0(4));
        }
    }

    public static h0 Q(Object obj) {
        if (obj instanceof h0) {
            return (h0) obj;
        }
        if (obj != null) {
            return new h0(f0.a0(obj));
        }
        return null;
    }

    public o J() {
        return this.f95723d;
    }

    public c K() {
        return this.f95721b;
    }

    public z L() {
        return this.f95724e;
    }

    public a0 S() {
        return this.f95720a;
    }

    public o T() {
        return this.f95722c;
    }

    public c0 o() {
        i iVar = new i(5);
        iVar.a(this.f95720a);
        iVar.a(this.f95721b);
        iVar.a(this.f95722c);
        iVar.a(this.f95723d);
        z zVar = this.f95724e;
        if (zVar != null) {
            iVar.a(zVar);
        }
        return new j2(iVar);
    }
}
