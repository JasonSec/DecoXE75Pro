package com.tplink.libtpanalytics.core;

import android.app.Application;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.tplink.libtpanalytics.core.define.TAException;
import com.tplink.libtpanalytics.net.TPCloudManager;
import com.tplink.libtpanalytics.utils.a;
import com.tplink.libtpanalytics.utils.e;
import com.tplink.libtpanalytics.utils.encrypt.d;
import com.tplink.libtpanalytics.utils.encrypt.g;
import com.tplink.libtpanalytics.utils.h;
import com.tplink.libtpanalytics.utils.i;
import com.tplink.libtpanalytics.utils.j;
import com.tplink.libtpanalytics.utils.l;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import pc.k;
import qc.c;
import qc.d;
import uc.f;

public class e implements xc.a {

    /* renamed from: v  reason: collision with root package name */
    private static xc.a f55140v;

    /* renamed from: a  reason: collision with root package name */
    private qc.e f55141a;

    /* renamed from: b  reason: collision with root package name */
    private com.tplink.libtpanalytics.core.exceptionmodule.b f55142b;

    /* renamed from: c  reason: collision with root package name */
    private oc.a f55143c;

    /* renamed from: d  reason: collision with root package name */
    private rc.b f55144d;

    /* renamed from: e  reason: collision with root package name */
    private com.tplink.libtpanalytics.core.applaunchmodule.a f55145e;

    /* renamed from: f  reason: collision with root package name */
    private tc.a f55146f;

    /* renamed from: g  reason: collision with root package name */
    private sc.a f55147g;

    /* renamed from: h  reason: collision with root package name */
    private k f55148h;

    /* renamed from: i  reason: collision with root package name */
    private xc.b f55149i;

    /* renamed from: j  reason: collision with root package name */
    private TPCloudManager f55150j;

    /* renamed from: k  reason: collision with root package name */
    private volatile boolean f55151k = false;

    /* renamed from: l  reason: collision with root package name */
    private Application f55152l;

    /* renamed from: m  reason: collision with root package name */
    private String f55153m;

    /* renamed from: n  reason: collision with root package name */
    private String f55154n;

    /* renamed from: o  reason: collision with root package name */
    private String f55155o;

    /* renamed from: p  reason: collision with root package name */
    private final List<a> f55156p = new ArrayList();

    /* renamed from: q  reason: collision with root package name */
    private final a.b f55157q = new a();

    /* renamed from: r  reason: collision with root package name */
    private final e.b f55158r = new b();

    /* renamed from: s  reason: collision with root package name */
    private final a.c f55159s = new b(this);

    /* renamed from: t  reason: collision with root package name */
    private final xc.e f55160t = new c(this);

    /* renamed from: u  reason: collision with root package name */
    private final xc.e f55161u = new d(this);

    class a implements a.b {
        a() {
        }

        public void a() {
            e.this.C();
        }

        public void b() {
            e.this.D();
        }
    }

    class b implements e.b {
        b() {
        }

        public void a(Fragment fragment, Fragment fragment2) {
            String str = "";
            String simpleName = fragment != null ? fragment.getClass().getSimpleName() : str;
            if (fragment2 != null) {
                str = fragment2.getClass().getSimpleName();
            }
            e.this.G(simpleName, str);
        }

        public void b(Fragment fragment) {
        }
    }

    private e() {
    }

    private void A() {
        if (!this.f55151k) {
            com.tplink.libtpanalytics.utils.a.g().e(this.f55157q, this.f55159s);
            com.tplink.libtpanalytics.utils.e.w().B(this.f55158r);
            this.f55144d.p(true);
            this.f55148h.z(true);
            for (a a10 : this.f55156p) {
                a10.a(true);
            }
            f.n().a();
            f.n().e(this.f55160t);
            uc.b.n().a();
            uc.b.n().e(this.f55161u);
            this.f55151k = true;
        }
    }

    /* access modifiers changed from: private */
    public void B() {
        this.f55143c.i();
    }

    /* access modifiers changed from: private */
    public void C() {
        this.f55143c.h();
        this.f55146f.c();
        this.f55147g.e();
    }

    /* access modifiers changed from: private */
    public void D() {
        this.f55143c.l();
        this.f55146f.f();
        this.f55147g.g();
    }

    private void E() {
        this.f55145e.e();
    }

    /* access modifiers changed from: private */
    public void F(String str) {
        this.f55146f.d(str);
    }

    /* access modifiers changed from: private */
    public void G(String str, String str2) {
        this.f55146f.e(str2, str);
    }

    /* access modifiers changed from: private */
    public void H() {
        vc.b b10 = wc.a.b(new wc.b(f.f55178j, this.f55141a));
        if (b10 != null) {
            this.f55144d.k(b10);
        }
    }

    private void I(c cVar) {
        String A = l.y(this.f55152l).A();
        if (TextUtils.isEmpty(A)) {
            A = com.tplink.libtpanalytics.utils.f.e(this.f55152l);
            if (!TextUtils.isEmpty(A)) {
                l.y(this.f55152l).H(A);
            }
        }
        if (TextUtils.isEmpty(A)) {
            A = UUID.randomUUID().toString();
            if (!TextUtils.isEmpty(A)) {
                l.y(this.f55152l).H(A);
            }
        }
        cVar.C(A);
    }

    private void u() {
        this.f55143c.d();
    }

    public static xc.a v() {
        if (f55140v == null) {
            synchronized (e.class) {
                if (f55140v == null) {
                    f55140v = new e();
                }
            }
        }
        return f55140v;
    }

    private d w() {
        d dVar = new d();
        dVar.k(j.a());
        dVar.l(j.e());
        return dVar;
    }

    private c x(String str) {
        c cVar = new c();
        cVar.p(this.f55153m);
        cVar.B(this.f55154n);
        cVar.t(this.f55155o);
        cVar.s(i.c(this.f55152l));
        cVar.r(this.f55152l.getPackageName());
        cVar.w(j.c());
        cVar.A(j.b());
        cVar.z(j.f());
        cVar.v(true);
        cVar.x(w());
        String t10 = l.y(this.f55152l).t();
        if (!t10.isEmpty()) {
            cVar.q(t10);
        }
        if (!TextUtils.isEmpty(str)) {
            cVar.C(str);
            l.y(this.f55152l).H(str);
        } else {
            I(cVar);
        }
        return cVar;
    }

    private qc.e y(mb.d dVar) {
        qc.e eVar = new qc.e();
        eVar.h(this.f55152l);
        eVar.f(dVar);
        eVar.i(new d.b().j(com.tplink.libtpanalytics.utils.encrypt.e.a(this.f55152l, f.f55169a)).k(com.tplink.libtpanalytics.utils.encrypt.e.b(this.f55152l, f.f55169a)).a());
        eVar.g(new g());
        eVar.j(x(dVar.i().v()));
        String q10 = dVar.i().q();
        if (!TextUtils.isEmpty(q10)) {
            eVar.e().y(q10);
        }
        return eVar;
    }

    private void z() {
        ApplicationInfo applicationInfo;
        try {
            applicationInfo = this.f55152l.getPackageManager().getApplicationInfo(this.f55152l.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            applicationInfo = null;
        }
        if (applicationInfo != null) {
            String string = applicationInfo.metaData.getString("ANALYTICS_URL");
            this.f55155o = string;
            if (!TextUtils.isEmpty(string)) {
                this.f55154n = applicationInfo.metaData.getString("SECRET");
                this.f55153m = applicationInfo.metaData.getString("ACCESS_KEY");
                if (TextUtils.isEmpty(this.f55154n)) {
                    throw new TAException("please configure secret in build.gradle");
                } else if (!TextUtils.isEmpty(this.f55153m)) {
                    com.tplink.libtpanalytics.utils.k.c("ANALYTICS_URL:" + this.f55155o + "\nSECRET:" + this.f55154n + "\nACCESS_KEY:" + this.f55153m);
                } else {
                    throw new TAException("please configure accessKey in build.gradle");
                }
            } else {
                throw new TAException("please configure ANALYTICS_URL");
            }
        }
    }

    public void a(String str) {
        this.f55141a.e().q(str);
        l.y(this.f55152l).B(str);
    }

    public void b(qc.e eVar) {
        this.f55141a = eVar;
        com.tplink.libtpanalytics.database.d dVar = new com.tplink.libtpanalytics.database.d();
        this.f55149i = dVar;
        dVar.c(eVar.c());
        this.f55141a.b().l(this.f55149i);
        this.f55141a.b().m(eVar.d());
        this.f55141a.b().g(eVar.c());
        TPCloudManager tPCloudManager = (TPCloudManager) com.tplink.cloud.repository.f.a(eVar.a(), TPCloudManager.class);
        this.f55150j = tPCloudManager;
        tPCloudManager.s2(this.f55141a.e(), eVar.c());
        this.f55148h = new k(this.f55149i, this.f55150j, eVar.e(), eVar.b());
        rc.b bVar = new rc.b(this.f55149i, eVar.b());
        this.f55144d = bVar;
        this.f55143c = new oc.a(eVar, bVar);
        this.f55142b = new com.tplink.libtpanalytics.core.exceptionmodule.b(eVar, this.f55144d);
        this.f55145e = new com.tplink.libtpanalytics.core.applaunchmodule.a(eVar, this.f55144d);
        this.f55146f = new tc.a(eVar, this.f55144d);
        this.f55147g = new sc.a(eVar, this.f55144d);
        this.f55156p.add(this.f55143c);
        this.f55156p.add(this.f55142b);
        this.f55156p.add(this.f55145e);
        this.f55156p.add(this.f55146f);
        this.f55156p.add(this.f55147g);
        com.tplink.libtpanalytics.utils.a.g().i(eVar.c());
        if (eVar.e().o()) {
            A();
        } else {
            e();
        }
    }

    public void c() {
        pc.a.a().b(f.f55189u);
    }

    public void d(String str) {
        this.f55141a.e().u(str);
    }

    public void e() {
        if (this.f55151k) {
            com.tplink.libtpanalytics.utils.a.g().d();
            com.tplink.libtpanalytics.utils.e.w().D(this.f55158r);
            this.f55144d.p(false);
            this.f55148h.z(false);
            for (a a10 : this.f55156p) {
                a10.a(false);
            }
            f.n().c();
            f.n().b(this.f55160t);
            uc.b.n().c();
            uc.b.n().b(this.f55161u);
            this.f55151k = false;
        }
    }

    public void f(@NonNull String str, @NonNull Bundle bundle) {
        this.f55147g.b(str, bundle);
    }

    public void g() {
        h.f55323a = true;
    }

    public void h(@NonNull String str, @NonNull Bundle bundle) {
        this.f55147g.c(str, bundle);
    }

    public void i(@NonNull List<String> list) {
        this.f55147g.f(list);
    }

    public void j(String str) {
        this.f55141a.e().C(str);
        l.y(this.f55141a.c()).H(str);
    }

    public void k() {
        if (!this.f55151k) {
            A();
            u();
        }
    }

    public void l() {
        l.y(this.f55152l).s();
    }

    public void m(@NonNull String str, @NonNull Bundle bundle, @NonNull String str2) {
        this.f55147g.d(str, bundle, str2);
    }

    public void n(Application application, mb.d dVar, boolean z10) {
        this.f55152l = application;
        z();
        b(y(dVar));
        com.tplink.libtpanalytics.utils.k.f55324a = z10;
        E();
    }
}
