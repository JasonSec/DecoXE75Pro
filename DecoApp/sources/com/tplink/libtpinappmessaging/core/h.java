package com.tplink.libtpinappmessaging.core;

import ad.a0;
import ad.j0;
import ad.s0;
import ad.v0;
import ad.x;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.repository.f;
import com.tplink.libtpinappmessaging.cloud.b;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserStatus;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import com.tplink.libtpinappmessaging.model.d;
import com.tplink.libtpinappmessaging.utils.g;
import com.tplink.libtpinappmessaging.utils.j;
import com.tplink.libtpinappmessaging.utils.u;
import dd.c;
import dd.i;
import dd.k;
import dd.l;
import dd.m;
import dd.n;
import io.reactivex.z;
import java.util.List;

public final class h implements k {

    /* renamed from: m  reason: collision with root package name */
    private static final String f55420m = "h";

    /* renamed from: n  reason: collision with root package name */
    private static k f55421n = null;

    /* renamed from: o  reason: collision with root package name */
    private static volatile boolean f55422o = false;

    /* renamed from: a  reason: collision with root package name */
    private s0 f55423a;

    /* renamed from: b  reason: collision with root package name */
    private v0 f55424b;

    /* renamed from: c  reason: collision with root package name */
    private a0 f55425c;

    /* renamed from: d  reason: collision with root package name */
    private ad.k f55426d;

    /* renamed from: e  reason: collision with root package name */
    private x f55427e;

    /* renamed from: f  reason: collision with root package name */
    private j0 f55428f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public IAMRepository f55429g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public i f55430h;

    /* renamed from: i  reason: collision with root package name */
    private ViewGroup f55431i;

    /* renamed from: j  reason: collision with root package name */
    private ViewGroup f55432j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public d f55433k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public long f55434l;

    class a implements dd.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f55435a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f55436b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f55437c;

        a(ViewGroup viewGroup, String str, c cVar) {
            this.f55435a = viewGroup;
            this.f55436b = str;
            this.f55437c = cVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void f(ViewGroup viewGroup, String str) throws Exception {
            i Y = h.this.f55430h;
            Y.m(viewGroup, h.this.f55429g.l4() + str + h.this.c0());
        }

        public void a(boolean z10) {
            c cVar = this.f55437c;
            if (cVar != null) {
                cVar.a(z10);
            }
        }

        public void b(boolean z10) {
            c cVar = this.f55437c;
            if (cVar != null) {
                cVar.b(z10);
            }
        }

        public void c(boolean z10) {
            c cVar = this.f55437c;
            if (cVar != null) {
                cVar.c(z10);
            }
        }

        public void d() {
            String countryCode = h.this.f55433k.j().d().getCountryCode();
            if (countryCode == null) {
                countryCode = "US";
            }
            h.this.f55429g.C5(countryCode, h.this.f55434l, h.this.f55433k.d(), (String) null).doOnError(new b()).doOnComplete(new g(this, this.f55435a, this.f55436b)).subscribe();
        }
    }

    static {
        d0();
        io.reactivex.plugins.a.k0(new b());
    }

    private h() {
    }

    private boolean Z() {
        if (!f55422o) {
            j.a("please call init(...) method first!!");
        }
        return f55422o;
    }

    private boolean a0(d dVar) {
        StringBuilder sb2;
        String str;
        if (dVar == null) {
            sb2 = new StringBuilder();
            sb2.append(f55420m);
            str = " iamContext is null!!";
        } else if (dVar.c() == null) {
            sb2 = new StringBuilder();
            sb2.append(f55420m);
            str = " application is null!!";
        } else if (dVar.e() == null) {
            sb2 = new StringBuilder();
            sb2.append(f55420m);
            str = " iamLogEventHandler is null!!";
        } else if (dVar.j() == null) {
            sb2 = new StringBuilder();
            sb2.append(f55420m);
            str = " tcAccountContext is null!!";
        } else if (TextUtils.isEmpty(dVar.b())) {
            sb2 = new StringBuilder();
            sb2.append(f55420m);
            str = " appType is empty!!";
        } else if (!TextUtils.isEmpty(dVar.a())) {
            return true;
        } else {
            j.a(f55420m + " appEnvironment is empty!!");
            return true;
        }
        sb2.append(str);
        j.a(sb2.toString());
        return false;
    }

    public static k b0() {
        if (f55421n == null) {
            synchronized (h.class) {
                if (f55421n == null) {
                    f55421n = new h();
                }
            }
        }
        return f55421n;
    }

    /* access modifiers changed from: private */
    public String c0() {
        return "&testUser=" + this.f55429g.v4();
    }

    private static void d0() {
        System.setProperty("rx2.purge-enabled", ok.a.f87262g);
        System.setProperty("rx2.purge-period-seconds", "6000");
    }

    private boolean e0() {
        return this.f55433k.d() != 1;
    }

    private boolean f0(mb.d dVar) {
        mb.d j10 = this.f55433k.j();
        return (j10 == null || dVar == null || j10.hashCode() != dVar.hashCode()) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(dd.b bVar) throws Exception {
        if (bVar != null) {
            bVar.a(this.f55429g.A4(), this.f55429g.B4(), this.f55429g.q4(), this.f55429g.r4());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0() throws Exception {
        this.f55426d.l();
        ViewGroup viewGroup = this.f55431i;
        if (viewGroup != null) {
            this.f55430h.d(viewGroup);
        }
        this.f55429g.J5();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(Boolean bool) throws Exception {
        this.f55426d.l();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0() throws Exception {
        this.f55429g.J5();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0() throws Exception {
        this.f55426d.l();
        ViewGroup viewGroup = this.f55431i;
        if (viewGroup != null) {
            this.f55430h.d(viewGroup);
        }
        this.f55429g.J5();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0() throws Exception {
        this.f55426d.l();
        ViewGroup viewGroup = this.f55431i;
        if (viewGroup != null) {
            this.f55430h.d(viewGroup);
        }
        this.f55429g.J5();
    }

    private void m0(dd.b bVar, long j10, int i10) {
        this.f55434l = j10;
        String countryCode = this.f55433k.j().d().getCountryCode();
        String token = this.f55433k.j().d().getToken();
        if (countryCode == null) {
            countryCode = "US";
        }
        this.f55429g.C5(countryCode, j10, i10, token).doOnError(new b()).subscribeOn(io.reactivex.schedulers.b.b(cd.a.a())).observeOn(com.tplink.libtpinappmessaging.utils.c.a()).doOnComplete(new a(this, bVar)).subscribe();
    }

    private void n0() {
        this.f55423a.v();
        this.f55429g.F5().doOnError(new b()).subscribeOn(io.reactivex.schedulers.b.b(cd.a.a())).observeOn(com.tplink.libtpinappmessaging.utils.c.a()).doOnComplete(new f(this)).subscribe();
    }

    private void o0() {
        if (!TextUtils.isEmpty(this.f55429g.b4())) {
            this.f55429g.F5().doOnError(new b()).doOnNext(new d(this)).doOnComplete(new e(this)).subscribe();
        }
    }

    private void p0(mb.d dVar) {
        this.f55433k.y(dVar);
        IAMRepository iAMRepository = (IAMRepository) f.c(this.f55433k.j()).a(IAMRepository.class);
        this.f55429g = iAMRepository;
        iAMRepository.S5(this.f55433k.c(), this.f55433k.a(), this.f55433k.g(), this.f55433k.j().d().getToken(), this.f55433k.j().i().v());
        this.f55423a = new s0(this.f55429g, this.f55433k.i());
        this.f55424b = new v0(this.f55429g);
        this.f55425c = new a0(this.f55429g);
        this.f55426d = new ad.k(this.f55429g);
        this.f55427e = new x(this.f55429g);
    }

    public void A(n nVar) {
        if (Z()) {
            if (nVar == null) {
                j.a(f55420m + " splashMessageListener is null!!");
                return;
            }
            this.f55430h.n(nVar);
        } else if (nVar != null) {
            nVar.onFinish();
        }
    }

    public void B() {
        if (Z()) {
            u.f55706b.d(this.f55433k.c());
        }
    }

    public void C(String str, ViewGroup viewGroup) {
        StringBuilder sb2 = new StringBuilder();
        String str2 = f55420m;
        sb2.append(str2);
        sb2.append(" setRateContainer!!");
        j.a(sb2.toString());
        if (!Z()) {
            return;
        }
        if (viewGroup == null) {
            j.a(str2 + " viewGroup is null!!");
            return;
        }
        this.f55432j = viewGroup;
        this.f55428f.m(str);
        this.f55430h.j(viewGroup);
    }

    public void D(int i10) {
        if (Z()) {
            this.f55427e.u(i10);
        }
    }

    public void E(String str, boolean z10) {
        if (!Z()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            j.a(f55420m + " taskId is empty!!");
            return;
        }
        this.f55425c.f(str, z10);
    }

    public void F(mb.d dVar) {
        StringBuilder sb2;
        if (Z()) {
            if (dVar == null || dVar.d() == null) {
                sb2 = new StringBuilder();
                sb2.append(f55420m);
                sb2.append(" accountContext or account is null");
            } else {
                TCAccountBean d10 = dVar.d();
                if (f0(dVar)) {
                    String accountId = d10.getAccountId();
                    if (TextUtils.isEmpty(accountId)) {
                        sb2 = new StringBuilder();
                    } else if (accountId.equals(this.f55429g.b4())) {
                        String token = d10.getToken();
                        if (!TextUtils.isEmpty(token) && !TextUtils.equals(token, this.f55429g.k4())) {
                            this.f55429g.N5(accountId);
                            this.f55429g.P5(token);
                            n0();
                            return;
                        }
                        return;
                    } else {
                        j.a(f55420m + "updateAccountContextAndRefresh setAccountId!!!");
                        a(accountId);
                        return;
                    }
                } else {
                    String accountId2 = dVar.d().getAccountId();
                    if (TextUtils.isEmpty(accountId2)) {
                        sb2 = new StringBuilder();
                    } else {
                        p0(dVar);
                        com.tplink.libtpinappmessaging.utils.i.g().p(accountId2);
                        this.f55429g.N5(accountId2);
                        n0();
                        return;
                    }
                }
                sb2.append(f55420m);
                sb2.append(" accountId is empty!!");
            }
            j.a(sb2.toString());
        }
    }

    public void G(dd.f fVar) {
        if (Z() && fVar != null) {
            this.f55429g.L5(fVar);
        }
    }

    public void H(String str, ViewGroup viewGroup) {
        e(str, viewGroup, 3000L);
    }

    public void I(String str) {
        if (!Z()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            j.a(f55420m + " taskId is empty!!");
            return;
        }
        this.f55425c.e(str);
    }

    public void J(String str) {
        if (!Z()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            j.a(f55420m + " pageId is empty!!");
            return;
        }
        this.f55428f.l(str);
    }

    public z<CanaryUserStatus> K(String str) {
        if (!Z() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f55429g.h4(str);
    }

    public void L(String str, String str2) {
        com.tplink.libtpinappmessaging.utils.i.g().h(str, str2);
    }

    @Deprecated
    public void M(mb.d dVar) {
        d dVar2;
        if (Z() && (dVar2 = this.f55433k) != null) {
            dVar2.y(dVar);
            q(this.f55433k);
            j.b("updateAccountContext init");
        }
    }

    public void N(String str) {
        if (!Z()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            j.a(f55420m + " appEnvironment is empty!!");
            return;
        }
        this.f55433k.n(str);
        this.f55429g.O5(str);
        this.f55423a.v();
        this.f55429g.F5().doOnError(new b()).subscribeOn(io.reactivex.schedulers.b.b(cd.a.a())).observeOn(com.tplink.libtpinappmessaging.utils.c.a()).doOnComplete(new c(this)).subscribe();
    }

    @Deprecated
    public void a(String str) {
        if (!Z()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            j.a(f55420m + " accountId is empty!!");
        } else if (!str.equals(this.f55429g.b4())) {
            com.tplink.libtpinappmessaging.utils.i.g().p(str);
            this.f55429g.N5(str);
            this.f55423a.v();
            this.f55429g.F5().doOnError(new b()).subscribeOn(io.reactivex.schedulers.b.b(cd.a.a())).observeOn(com.tplink.libtpinappmessaging.utils.c.a()).doOnComplete(new b(this)).subscribe();
        }
    }

    public void b() {
        if (Z()) {
            this.f55430h.b();
        }
    }

    public boolean c() {
        return this.f55430h.c();
    }

    public void clear() {
        if (Z()) {
            this.f55429g.clear();
            this.f55426d.j();
            this.f55427e.i();
            com.tplink.libtpinappmessaging.utils.i.g().e();
        }
    }

    @Deprecated
    public void d(ViewGroup viewGroup) {
        StringBuilder sb2 = new StringBuilder();
        String str = f55420m;
        sb2.append(str);
        sb2.append(" setBannerContainer!!");
        j.a(sb2.toString());
        if (!Z()) {
            return;
        }
        if (viewGroup == null) {
            j.a(str + " viewGroup is null!!");
            return;
        }
        this.f55431i = viewGroup;
        this.f55430h.d(viewGroup);
    }

    public void e(String str, ViewGroup viewGroup, Long l10) {
        if (!Z()) {
            return;
        }
        if (viewGroup == null) {
            j.a(f55420m + " viewGroup is null!!");
            return;
        }
        this.f55430h.e(str, viewGroup, l10);
        this.f55426d.l();
    }

    public void f(l lVar) {
        if (!Z()) {
            return;
        }
        if (lVar == null) {
            j.a(f55420m + " splashMessageListener is null!!");
            return;
        }
        this.f55430h.f(lVar);
    }

    public void g(String str, ViewGroup viewGroup, dd.a aVar) {
        if (!Z()) {
            return;
        }
        if (viewGroup == null) {
            j.a(f55420m + " viewGroup is null!!");
            return;
        }
        this.f55430h.g(str, viewGroup, aVar);
        this.f55426d.l();
    }

    public void h(m mVar) {
        if (!Z()) {
            return;
        }
        if (mVar == null) {
            j.a(f55420m + " splashMessageListener is null!!");
            return;
        }
        this.f55430h.h(mVar);
    }

    public void i(ViewGroup viewGroup, c cVar) {
        if (!Z()) {
            return;
        }
        if (viewGroup == null) {
            j.a(f55420m + " viewGroup is null!!");
            return;
        }
        if (this.f55433k == null) {
            j.a(f55420m + "iamContext is null");
        }
        String a10 = g.f55641a.a(this.f55433k, this.f55429g.w4());
        this.f55430h.i(new a(viewGroup, a10, cVar));
        i iVar = this.f55430h;
        iVar.m(viewGroup, this.f55429g.l4() + a10 + c0());
    }

    public void j() {
        if (Z()) {
            this.f55429g.K5();
        }
    }

    public void k(String str) {
        if (!Z()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            j.a(f55420m + " pageId is empty!!");
            return;
        }
        this.f55427e.m(str);
    }

    public void l(int i10) {
        if (Z()) {
            this.f55433k.q(i10);
            com.tplink.libtpinappmessaging.utils.i.g().r(i10);
        }
    }

    public void m(Activity activity) {
        if (!Z()) {
            return;
        }
        if (activity == null) {
            j.a(f55420m + " context is null!!");
            return;
        }
        this.f55430h.l(activity);
    }

    public void n(RemoteMessage remoteMessage) {
        if (Z()) {
            this.f55425c.d(remoteMessage);
        }
    }

    public void o(boolean z10) {
        com.tplink.libtpinappmessaging.accessibility.a.f55353a.b(z10);
        if (Z()) {
            this.f55433k.s(z10);
        }
    }

    public void p(int i10) {
        if (Z()) {
            this.f55424b.i(i10);
        }
    }

    public void q(d dVar) {
        if (a0(dVar)) {
            this.f55433k = dVar;
            com.tplink.libtpinappmessaging.utils.a.b().d(dVar.c());
            com.tplink.libtpinappmessaging.utils.i.g().t(dVar.e());
            com.tplink.libtpinappmessaging.utils.i.g().q(dVar.b());
            IAMRepository iAMRepository = (IAMRepository) f.c(dVar.j()).a(IAMRepository.class);
            this.f55429g = iAMRepository;
            iAMRepository.S5(dVar.c(), dVar.a(), dVar.g(), dVar.j().d().getToken(), dVar.j().i().v());
            this.f55430h = new com.tplink.libtpinappmessaging.dispaly.h(dVar.c(), dVar.l(), dVar.b(), this.f55429g);
            this.f55423a = new s0(this.f55429g, dVar.i());
            this.f55424b = new v0(this.f55429g);
            this.f55425c = new a0(this.f55429g);
            this.f55426d = new ad.k(this.f55429g);
            this.f55427e = new x(this.f55429g);
            this.f55428f = new j0(this.f55429g);
            this.f55423a.k();
            o0();
            f55422o = true;
        }
    }

    public z<CanaryUserStatus> r(String str, String str2, String str3) {
        if (!Z() || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return null;
        }
        return this.f55429g.i4(str, str2, str3);
    }

    public void s(String str) {
        if (!Z()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            j.a(f55420m + " pageId is empty!!");
            return;
        }
        this.f55424b.e(str);
    }

    public void t(String str) {
        if (Z()) {
            this.f55433k.u(str);
        }
    }

    public void u(dd.b bVar, long j10, int i10) {
        m0(bVar, j10, i10);
    }

    public void v(int i10) {
        if (Z()) {
            this.f55433k.w(i10);
        }
    }

    public boolean w() {
        return this.f55429g.z4();
    }

    public z<CanaryUserStatus> x(List<String> list) {
        if (!Z() || list == null || list.isEmpty()) {
            return null;
        }
        return this.f55429g.j4(list);
    }

    public boolean y(String str) {
        return e0() && this.f55429g.L3(str);
    }

    public void z(dd.f fVar) {
        if (Z() && fVar != null) {
            this.f55429g.F3(fVar);
        }
    }
}
