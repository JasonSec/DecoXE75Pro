package org.bouncycastle.asn1.tsp;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cmp.b0;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class l extends w {

    /* renamed from: a  reason: collision with root package name */
    b0 f97074a;

    /* renamed from: b  reason: collision with root package name */
    n f97075b;

    public l(b0 b0Var, n nVar) {
        this.f97074a = b0Var;
        this.f97075b = nVar;
    }

    private l(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f97074a = b0.K(d02.nextElement());
        if (d02.hasMoreElements()) {
            this.f97075b = n.L(d02.nextElement());
        }
    }

    public static l J(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(f0.a0(obj));
        }
        return null;
    }

    public b0 K() {
        return this.f97074a;
    }

    public n L() {
        return this.f97075b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97074a);
        n nVar = this.f97075b;
        if (nVar != null) {
            iVar.a(nVar);
        }
        return new j2(iVar);
    }
}
