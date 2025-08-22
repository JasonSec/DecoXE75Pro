package org.bouncycastle.asn1.ocsp;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class d extends w {

    /* renamed from: a  reason: collision with root package name */
    private r f96636a;

    /* renamed from: b  reason: collision with root package name */
    private t f96637b;

    /* renamed from: c  reason: collision with root package name */
    private o f96638c;

    private d(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            n0 n0Var = (n0) d02.nextElement();
            int n10 = n0Var.n();
            if (n10 == 0) {
                this.f96636a = r.a0(n0Var, true);
            } else if (n10 == 1) {
                this.f96637b = t.a0(n0Var, true);
            } else if (n10 == 2) {
                this.f96638c = o.e0(n0Var, true);
            } else {
                throw new IllegalArgumentException("unknown tag number: " + n0Var.n());
            }
        }
    }

    public static d S(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public t J() {
        return this.f96637b;
    }

    public o K() {
        return this.f96638c;
    }

    public c2 L() {
        r rVar = this.f96636a;
        return (rVar == null || (rVar instanceof c2)) ? (c2) rVar : new c2(this.f96636a.getString(), false);
    }

    public r Q() {
        return this.f96636a;
    }

    public c0 o() {
        i iVar = new i(3);
        r rVar = this.f96636a;
        if (rVar != null) {
            iVar.a(new n2(true, 0, (h) rVar));
        }
        t tVar = this.f96637b;
        if (tVar != null) {
            iVar.a(new n2(true, 1, (h) tVar));
        }
        o oVar = this.f96638c;
        if (oVar != null) {
            iVar.a(new n2(true, 2, (h) oVar));
        }
        return new j2(iVar);
    }
}
