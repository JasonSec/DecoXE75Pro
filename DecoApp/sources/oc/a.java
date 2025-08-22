package oc;

import com.tplink.libtpanalytics.core.f;
import qc.e;
import rc.b;

public class a extends com.tplink.libtpanalytics.core.a {

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f67421b = true;

    /* renamed from: c  reason: collision with root package name */
    private b f67422c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f67423d = true;

    public a(e eVar, b bVar) {
        super(eVar);
        this.f67422c = bVar;
    }

    private void b() {
        vc.b b10 = wc.a.b(new wc.b(f.f55175g, this.f55134a));
        if (b10 != null) {
            this.f67422c.e(b10);
        }
    }

    private void c() {
        vc.b b10 = wc.a.b(new wc.b(f.f55174f, this.f55134a));
        if (b10 != null) {
            this.f67422c.f(b10);
        }
    }

    private void e() {
        uc.b.n().c();
    }

    private void f() {
        uc.f.n().c();
    }

    private void g() {
        if ((System.currentTimeMillis() - this.f67422c.m()) / 1000 > 1800) {
            d();
        }
    }

    private void j() {
        uc.b.n().d();
    }

    private void k() {
        uc.f.n().d();
    }

    public void d() {
        qc.f.a().d();
        vc.b b10 = wc.a.b(new wc.b(f.f55177i, this.f55134a));
        if (b10 != null) {
            this.f67422c.j(b10);
        }
    }

    public void h() {
        this.f67421b = false;
        this.f67423d = true;
        b();
        pc.a.a().b(f.f55187s);
        f();
        e();
    }

    public void i() {
        if (!this.f67423d) {
            pc.a.a().b(f.f55188t);
        }
    }

    public void l() {
        this.f67423d = false;
        if (!this.f67421b) {
            g();
            c();
            k();
            j();
        }
    }
}
