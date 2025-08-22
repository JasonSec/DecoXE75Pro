package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.z;

public class i extends w {

    /* renamed from: a  reason: collision with root package name */
    b f96660a;

    /* renamed from: b  reason: collision with root package name */
    z f96661b;

    private i(f0 f0Var) {
        this.f96660a = b.K(f0Var.c0(0));
        if (f0Var.size() == 2) {
            this.f96661b = z.Y((n0) f0Var.c0(1), true);
        }
    }

    public i(b bVar, z zVar) {
        this.f96660a = bVar;
        this.f96661b = zVar;
    }

    public static i J(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(f0.a0(obj));
        }
        return null;
    }

    public static i K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public b L() {
        return this.f96660a;
    }

    public z Q() {
        return this.f96661b;
    }

    public c0 o() {
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i(2);
        iVar.a(this.f96660a);
        z zVar = this.f96661b;
        if (zVar != null) {
            iVar.a(new n2(true, 0, (h) zVar));
        }
        return new j2(iVar);
    }
}
