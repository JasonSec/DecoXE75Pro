package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.q0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x500.d;

public class l1 {

    /* renamed from: a  reason: collision with root package name */
    n2 f97367a = new n2(true, 0, (h) new t(0));

    /* renamed from: b  reason: collision with root package name */
    t f97368b;

    /* renamed from: c  reason: collision with root package name */
    b f97369c;

    /* renamed from: d  reason: collision with root package name */
    d f97370d;

    /* renamed from: e  reason: collision with root package name */
    j1 f97371e;

    /* renamed from: f  reason: collision with root package name */
    j1 f97372f;

    /* renamed from: g  reason: collision with root package name */
    d f97373g;

    /* renamed from: h  reason: collision with root package name */
    c1 f97374h;

    public e1 a() {
        if (this.f97368b == null || this.f97369c == null || this.f97370d == null || this.f97371e == null || this.f97372f == null || this.f97373g == null || this.f97374h == null) {
            throw new IllegalStateException("not all mandatory fields set in V1 TBScertificate generator");
        }
        i iVar = new i(6);
        iVar.a(this.f97368b);
        iVar.a(this.f97369c);
        iVar.a(this.f97370d);
        i iVar2 = new i(2);
        iVar2.a(this.f97371e);
        iVar2.a(this.f97372f);
        iVar.a(new j2(iVar2));
        iVar.a(this.f97373g);
        iVar.a(this.f97374h);
        return e1.L(new j2(iVar));
    }

    public void b(q0 q0Var) {
        this.f97372f = new j1((c0) q0Var);
    }

    public void c(j1 j1Var) {
        this.f97372f = j1Var;
    }

    public void d(d dVar) {
        this.f97370d = dVar;
    }

    public void e(w1 w1Var) {
        this.f97370d = d.L(w1Var.o());
    }

    public void f(t tVar) {
        this.f97368b = tVar;
    }

    public void g(b bVar) {
        this.f97369c = bVar;
    }

    public void h(q0 q0Var) {
        this.f97371e = new j1((c0) q0Var);
    }

    public void i(j1 j1Var) {
        this.f97371e = j1Var;
    }

    public void j(d dVar) {
        this.f97373g = dVar;
    }

    public void k(w1 w1Var) {
        this.f97373g = d.L(w1Var.o());
    }

    public void l(c1 c1Var) {
        this.f97374h = c1Var;
    }
}
