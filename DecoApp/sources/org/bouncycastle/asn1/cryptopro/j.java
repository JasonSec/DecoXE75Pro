package org.bouncycastle.asn1.cryptopro;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class j extends w {

    /* renamed from: a  reason: collision with root package name */
    private final h f96078a;

    /* renamed from: b  reason: collision with root package name */
    private final k f96079b;

    public j(h hVar, k kVar) {
        this.f96078a = hVar;
        this.f96079b = kVar;
    }

    private j(f0 f0Var) {
        this.f96078a = h.K(f0Var.c0(0));
        this.f96079b = k.Q(n0.k0(f0Var.c0(1)), false);
    }

    public static j J(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(f0.a0(obj));
        }
        return null;
    }

    public h K() {
        return this.f96078a;
    }

    public k L() {
        return this.f96079b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96078a);
        k kVar = this.f96079b;
        if (kVar != null) {
            iVar.a(new n2(false, 0, (h) kVar));
        }
        return new j2(iVar);
    }
}
