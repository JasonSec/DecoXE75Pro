package gn;

import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.z;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private t f87701a;

    /* renamed from: b  reason: collision with root package name */
    private t f87702b;

    /* renamed from: c  reason: collision with root package name */
    private b f87703c;

    /* renamed from: d  reason: collision with root package name */
    private d f87704d;

    /* renamed from: e  reason: collision with root package name */
    private n f87705e;

    /* renamed from: f  reason: collision with root package name */
    private d f87706f;

    /* renamed from: g  reason: collision with root package name */
    private c1 f87707g;

    /* renamed from: h  reason: collision with root package name */
    private u1 f87708h;

    /* renamed from: i  reason: collision with root package name */
    private u1 f87709i;

    /* renamed from: j  reason: collision with root package name */
    private z f87710j;

    private void a(i iVar, int i10, boolean z10, org.bouncycastle.asn1.h hVar) {
        if (hVar != null) {
            iVar.a(new n2(z10, i10, hVar));
        }
    }

    public g b() {
        i iVar = new i(10);
        a(iVar, 0, false, this.f87701a);
        a(iVar, 1, false, this.f87702b);
        a(iVar, 2, false, this.f87703c);
        a(iVar, 3, true, this.f87704d);
        a(iVar, 4, false, this.f87705e);
        a(iVar, 5, true, this.f87706f);
        a(iVar, 6, false, this.f87707g);
        a(iVar, 7, false, this.f87708h);
        a(iVar, 8, false, this.f87709i);
        a(iVar, 9, false, this.f87710j);
        return g.K(new j2(iVar));
    }

    public h c(z zVar) {
        this.f87710j = zVar;
        return this;
    }

    public h d(org.bouncycastle.asn1.x509.u1 u1Var) {
        return c(z.X(u1Var));
    }

    public h e(d dVar) {
        this.f87704d = dVar;
        return this;
    }

    public h f(u1 u1Var) {
        this.f87708h = u1Var;
        return this;
    }

    public h g(c1 c1Var) {
        this.f87707g = c1Var;
        return this;
    }

    public h h(t tVar) {
        this.f87702b = tVar;
        return this;
    }

    public h i(b bVar) {
        this.f87703c = bVar;
        return this;
    }

    public h j(d dVar) {
        this.f87706f = dVar;
        return this;
    }

    public h k(u1 u1Var) {
        this.f87709i = u1Var;
        return this;
    }

    public h l(n nVar) {
        this.f87705e = nVar;
        return this;
    }

    public h m(int i10) {
        this.f87701a = new t((long) i10);
        return this;
    }
}
