package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.y;

public class m1 {

    /* renamed from: a  reason: collision with root package name */
    private t f97400a = new t(1);

    /* renamed from: b  reason: collision with root package name */
    private f0 f97401b;

    /* renamed from: c  reason: collision with root package name */
    private c f97402c;

    /* renamed from: d  reason: collision with root package name */
    private b f97403d;

    /* renamed from: e  reason: collision with root package name */
    private t f97404e;

    /* renamed from: f  reason: collision with root package name */
    private i f97405f = new i();

    /* renamed from: g  reason: collision with root package name */
    private u1 f97406g;

    /* renamed from: h  reason: collision with root package name */
    private z f97407h;

    /* renamed from: i  reason: collision with root package name */
    private o f97408i;

    /* renamed from: j  reason: collision with root package name */
    private o f97409j;

    public void a(String str, h hVar) {
        this.f97405f.a(new e(new y(str), new l2(hVar)));
    }

    public void b(e eVar) {
        this.f97405f.a(eVar);
    }

    public g c() {
        if (this.f97404e == null || this.f97403d == null || this.f97402c == null || this.f97408i == null || this.f97409j == null || this.f97401b == null || this.f97405f == null) {
            throw new IllegalStateException("not all mandatory fields set in V2 AttributeCertificateInfo generator");
        }
        i iVar = new i(9);
        iVar.a(this.f97400a);
        iVar.a(this.f97401b);
        iVar.a(this.f97402c);
        iVar.a(this.f97403d);
        iVar.a(this.f97404e);
        iVar.a(new d(this.f97408i, this.f97409j));
        iVar.a(new j2(this.f97405f));
        u1 u1Var = this.f97406g;
        if (u1Var != null) {
            iVar.a(u1Var);
        }
        z zVar = this.f97407h;
        if (zVar != null) {
            iVar.a(zVar);
        }
        return g.S(new j2(iVar));
    }

    public void d(o oVar) {
        this.f97409j = oVar;
    }

    public void e(z zVar) {
        this.f97407h = zVar;
    }

    public void f(u1 u1Var) {
        this.f97407h = z.X(u1Var.o());
    }

    public void g(f0 f0Var) {
        this.f97401b = f0Var;
    }

    public void h(c cVar) {
        this.f97402c = cVar;
    }

    public void i(u1 u1Var) {
        this.f97406g = u1Var;
    }

    public void j(t tVar) {
        this.f97404e = tVar;
    }

    public void k(b bVar) {
        this.f97403d = bVar;
    }

    public void l(o oVar) {
        this.f97408i = oVar;
    }
}
