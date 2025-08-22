package com.tplink.libtpinappmessaging.model;

import android.app.Application;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import dd.j;
import java.util.Arrays;
import java.util.List;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private Application f55603a;

    /* renamed from: b  reason: collision with root package name */
    private String f55604b;

    /* renamed from: c  reason: collision with root package name */
    private mb.d f55605c;

    /* renamed from: d  reason: collision with root package name */
    private j f55606d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f55607e;

    /* renamed from: f  reason: collision with root package name */
    private int f55608f;

    /* renamed from: g  reason: collision with root package name */
    private String f55609g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f55610h;

    /* renamed from: i  reason: collision with root package name */
    private int f55611i;

    /* renamed from: j  reason: collision with root package name */
    private int f55612j;

    /* renamed from: k  reason: collision with root package name */
    private String f55613k;

    /* renamed from: l  reason: collision with root package name */
    private String f55614l;

    /* renamed from: m  reason: collision with root package name */
    private List<String> f55615m;

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private d f55616a = new d();

        public d a() {
            return this.f55616a;
        }

        public b b(String str) {
            this.f55616a.n(str);
            return this;
        }

        public b c(String str) {
            this.f55616a.o(str);
            return this;
        }

        public b d(Application application) {
            this.f55616a.p(application);
            return this;
        }

        public b e(int i10) {
            this.f55616a.q(i10);
            return this;
        }

        public b f(boolean z10) {
            this.f55616a.r(z10);
            return this;
        }

        public b g(j jVar) {
            this.f55616a.t(jVar);
            return this;
        }

        public b h(String str) {
            this.f55616a.u(str);
            return this;
        }

        public b i(List<String> list) {
            this.f55616a.v(list);
            return this;
        }

        public b j(int i10) {
            this.f55616a.x(i10);
            return this;
        }

        public b k(mb.d dVar) {
            this.f55616a.y(dVar);
            return this;
        }
    }

    private d() {
        this.f55607e = false;
        this.f55608f = 4;
        this.f55609g = "";
        this.f55610h = false;
        this.f55611i = 100;
        this.f55615m = Arrays.asList(new String[]{HitTask.PushType.SPLASH, HitTask.PushType.WEB_PAGE, HitTask.PushType.NOTIFICATION_WEB_PAGE, HitTask.PushType.MODAL, HitTask.PushType.NOTIFICATION_MODAL, HitTask.PushType.BANNER, HitTask.PushType.RATING});
    }

    public String a() {
        return this.f55614l;
    }

    public String b() {
        return this.f55613k;
    }

    public Application c() {
        return this.f55603a;
    }

    public int d() {
        return this.f55612j;
    }

    public j e() {
        return this.f55606d;
    }

    public String f() {
        return this.f55609g;
    }

    public List<String> g() {
        return this.f55615m;
    }

    public int h() {
        return this.f55611i;
    }

    public int i() {
        return this.f55608f;
    }

    public mb.d j() {
        return this.f55605c;
    }

    public String k() {
        return this.f55604b;
    }

    public boolean l() {
        return this.f55607e;
    }

    public boolean m() {
        return this.f55610h;
    }

    public void n(String str) {
        this.f55614l = str;
    }

    public void o(String str) {
        this.f55613k = str;
    }

    public void p(Application application) {
        this.f55603a = application;
    }

    public void q(int i10) {
        this.f55612j = i10;
    }

    public void r(boolean z10) {
        this.f55607e = z10;
    }

    public void s(boolean z10) {
        this.f55610h = z10;
    }

    public void t(j jVar) {
        this.f55606d = jVar;
    }

    public void u(String str) {
        this.f55609g = str;
    }

    public void v(List<String> list) {
        this.f55615m = list;
    }

    public void w(int i10) {
        this.f55611i = i10;
    }

    public void x(int i10) {
        this.f55608f = i10;
    }

    public void y(mb.d dVar) {
        this.f55605c = dVar;
    }

    public void z(String str) {
        this.f55604b = str;
    }
}
