package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.h;

public class n extends w {

    /* renamed from: a  reason: collision with root package name */
    private final d f96674a;

    /* renamed from: b  reason: collision with root package name */
    private final h f96675b;

    private n(f0 f0Var) {
        this.f96674a = d.L(f0Var.c0(0));
        this.f96675b = f0Var.size() == 2 ? h.Q(f0Var.c0(1)) : null;
    }

    public static n J(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(f0.a0(obj));
        }
        return null;
    }

    public d K() {
        return this.f96674a;
    }

    public h L() {
        return this.f96675b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96674a);
        h hVar = this.f96675b;
        if (hVar != null) {
            iVar.a(hVar);
        }
        return new j2(iVar);
    }
}
