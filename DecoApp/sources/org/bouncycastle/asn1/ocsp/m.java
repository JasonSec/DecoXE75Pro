package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.w;

public class m extends w {

    /* renamed from: a  reason: collision with root package name */
    private o f96672a;

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.asn1.x509.m f96673b;

    private m(f0 f0Var) {
        this.f96672a = o.d0(f0Var.c0(0));
        if (f0Var.size() > 1) {
            this.f96673b = org.bouncycastle.asn1.x509.m.J(k.a0((n0) f0Var.c0(1), true));
        }
    }

    public m(o oVar, org.bouncycastle.asn1.x509.m mVar) {
        this.f96672a = oVar;
        this.f96673b = mVar;
    }

    public static m J(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(f0.a0(obj));
        }
        return null;
    }

    public static m K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public org.bouncycastle.asn1.x509.m L() {
        return this.f96673b;
    }

    public o Q() {
        return this.f96672a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96672a);
        org.bouncycastle.asn1.x509.m mVar = this.f96673b;
        if (mVar != null) {
            iVar.a(new n2(true, 0, (h) mVar));
        }
        return new j2(iVar);
    }
}
