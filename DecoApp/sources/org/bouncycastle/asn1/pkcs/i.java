package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;

public class i extends w {

    /* renamed from: a  reason: collision with root package name */
    f0 f96770a;

    private i(f0 f0Var) {
        if (((t) f0Var.c0(0)).d0(0)) {
            this.f96770a = f0.a0(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("sequence not version 0");
    }

    public i(y yVar, b bVar, h hVar) {
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i(3);
        iVar.a(yVar);
        iVar.a(bVar.o());
        iVar.a(new n1(false, 0, hVar));
        this.f96770a = new i1(iVar);
    }

    public static i Q(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(f0.a0(obj));
        }
        return null;
    }

    public z J() {
        if (this.f96770a.size() == 3) {
            return z.a0(n0.k0(this.f96770a.c0(2)), false);
        }
        return null;
    }

    public y K() {
        return y.e0(this.f96770a.c0(0));
    }

    public b L() {
        return b.K(this.f96770a.c0(1));
    }

    public c0 o() {
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i(2);
        iVar.a(new t(0));
        iVar.a(this.f96770a);
        return new i1(iVar);
    }
}
