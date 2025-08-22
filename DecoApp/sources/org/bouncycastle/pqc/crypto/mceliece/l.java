package org.bouncycastle.pqc.crypto.mceliece;

import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.pqc.math.linearalgebra.a0;
import org.bouncycastle.pqc.math.linearalgebra.e;
import org.bouncycastle.pqc.math.linearalgebra.h;
import org.bouncycastle.pqc.math.linearalgebra.s;
import org.bouncycastle.pqc.math.linearalgebra.x;
import org.bouncycastle.pqc.math.linearalgebra.y;

public class l implements d {

    /* renamed from: n  reason: collision with root package name */
    private static final String f101570n = "1.3.6.1.4.1.8301.3.1.3.4.1";

    /* renamed from: g  reason: collision with root package name */
    private k f101571g;

    /* renamed from: h  reason: collision with root package name */
    private int f101572h;

    /* renamed from: i  reason: collision with root package name */
    private int f101573i;

    /* renamed from: j  reason: collision with root package name */
    private int f101574j;

    /* renamed from: k  reason: collision with root package name */
    private int f101575k;

    /* renamed from: l  reason: collision with root package name */
    private SecureRandom f101576l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f101577m = false;

    private c c() {
        if (!this.f101577m) {
            e();
        }
        h hVar = new h(this.f101572h, this.f101575k);
        y yVar = new y(hVar, this.f101574j, 'I', this.f101576l);
        new a0(hVar, yVar).c();
        s.a a10 = s.a(s.b(hVar, yVar), this.f101576l);
        e c10 = a10.c();
        x b10 = a10.b();
        e eVar = (e) c10.p();
        e r10 = eVar.r();
        int d10 = eVar.d();
        e[] q10 = e.q(d10, this.f101576l);
        x xVar = new x(this.f101573i, this.f101576l);
        return new c((org.bouncycastle.crypto.params.c) new r(this.f101573i, this.f101574j, (e) ((e) q10[0].g(r10)).h(xVar)), (org.bouncycastle.crypto.params.c) new q(this.f101573i, d10, hVar, yVar, b10, xVar, q10[1]));
    }

    private void d(org.bouncycastle.crypto.y yVar) {
        this.f101571g = (k) yVar;
        this.f101576l = yVar.a();
        this.f101572h = this.f101571g.c().b();
        this.f101573i = this.f101571g.c().c();
        this.f101574j = this.f101571g.c().d();
        this.f101575k = this.f101571g.c().a();
        this.f101577m = true;
    }

    private void e() {
        d(new k((SecureRandom) null, new o()));
    }

    public void a(org.bouncycastle.crypto.y yVar) {
        d(yVar);
    }

    public c b() {
        return c();
    }
}
