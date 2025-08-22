package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.q0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x500.d;

public class p1 {

    /* renamed from: a  reason: collision with root package name */
    n2 f97442a = new n2(true, 0, (h) new t(2));

    /* renamed from: b  reason: collision with root package name */
    t f97443b;

    /* renamed from: c  reason: collision with root package name */
    b f97444c;

    /* renamed from: d  reason: collision with root package name */
    d f97445d;

    /* renamed from: e  reason: collision with root package name */
    j1 f97446e;

    /* renamed from: f  reason: collision with root package name */
    j1 f97447f;

    /* renamed from: g  reason: collision with root package name */
    d f97448g;

    /* renamed from: h  reason: collision with root package name */
    c1 f97449h;

    /* renamed from: i  reason: collision with root package name */
    z f97450i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f97451j;

    /* renamed from: k  reason: collision with root package name */
    private u1 f97452k;

    /* renamed from: l  reason: collision with root package name */
    private u1 f97453l;

    public e1 a() {
        if (this.f97443b == null || this.f97444c == null || this.f97445d == null || this.f97446e == null || this.f97447f == null || ((this.f97448g == null && !this.f97451j) || this.f97449h == null)) {
            throw new IllegalStateException("not all mandatory fields set in V3 TBScertificate generator");
        }
        i iVar = new i(10);
        iVar.a(this.f97442a);
        iVar.a(this.f97443b);
        iVar.a(this.f97444c);
        iVar.a(this.f97445d);
        i iVar2 = new i(2);
        iVar2.a(this.f97446e);
        iVar2.a(this.f97447f);
        iVar.a(new j2(iVar2));
        h hVar = this.f97448g;
        if (hVar == null) {
            hVar = new j2();
        }
        iVar.a(hVar);
        iVar.a(this.f97449h);
        u1 u1Var = this.f97452k;
        if (u1Var != null) {
            iVar.a(new n2(false, 1, (h) u1Var));
        }
        u1 u1Var2 = this.f97453l;
        if (u1Var2 != null) {
            iVar.a(new n2(false, 2, (h) u1Var2));
        }
        z zVar = this.f97450i;
        if (zVar != null) {
            iVar.a(new n2(true, 3, (h) zVar));
        }
        return e1.L(new j2(iVar));
    }

    public void b(q0 q0Var) {
        this.f97447f = new j1((c0) q0Var);
    }

    public void c(j1 j1Var) {
        this.f97447f = j1Var;
    }

    public void d(z zVar) {
        y L;
        this.f97450i = zVar;
        if (zVar != null && (L = zVar.L(y.f97630h)) != null && L.V()) {
            this.f97451j = true;
        }
    }

    public void e(u1 u1Var) {
        d(z.X(u1Var));
    }

    public void f(d dVar) {
        this.f97445d = dVar;
    }

    public void g(w1 w1Var) {
        this.f97445d = d.L(w1Var);
    }

    public void h(u1 u1Var) {
        this.f97452k = u1Var;
    }

    public void i(t tVar) {
        this.f97443b = tVar;
    }

    public void j(b bVar) {
        this.f97444c = bVar;
    }

    public void k(q0 q0Var) {
        this.f97446e = new j1((c0) q0Var);
    }

    public void l(j1 j1Var) {
        this.f97446e = j1Var;
    }

    public void m(d dVar) {
        this.f97448g = dVar;
    }

    public void n(w1 w1Var) {
        this.f97448g = d.L(w1Var.o());
    }

    public void o(c1 c1Var) {
        this.f97449h = c1Var;
    }

    public void p(u1 u1Var) {
        this.f97453l = u1Var;
    }
}
