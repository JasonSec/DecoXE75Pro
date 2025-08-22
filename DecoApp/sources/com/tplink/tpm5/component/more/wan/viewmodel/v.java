package com.tplink.tpm5.component.more.wan.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.wan.repository.bo.CellularWanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanDialStatus;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.WanIspResult;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.InternetStatusBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.CellularWanResult;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class v extends p0<IPv4WanBean> {

    /* renamed from: j  reason: collision with root package name */
    private final int f70850j = 10;

    /* renamed from: k  reason: collision with root package name */
    private final int f70851k = 40;

    /* renamed from: l  reason: collision with root package name */
    private final int f70852l = 15;

    /* renamed from: m  reason: collision with root package name */
    private b f70853m;

    /* renamed from: n  reason: collision with root package name */
    private final f0<Boolean> f70854n = new f0<>();

    /* renamed from: o  reason: collision with root package name */
    private final f0<Boolean> f70855o = new f0<>();

    /* renamed from: p  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f70856p = new SingleLiveEvent2<>();

    /* renamed from: q  reason: collision with root package name */
    private final f0<Boolean> f70857q = new f0<>();

    /* renamed from: r  reason: collision with root package name */
    private final f0<IPv4WanBean> f70858r = new f0<>();

    /* renamed from: s  reason: collision with root package name */
    private b f70859s = null;

    public v(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        g0 g0Var;
        LiveData liveData;
        d0<T> d0Var;
        if (l()) {
            d0Var = this.f70836g;
            liveData = this.f70834e.B();
            g0Var = new n(this);
        } else {
            this.f70836g.r(this.f70834e.E(), new o(this));
            d0Var = this.f70836g;
            liveData = this.f70834e.J();
            g0Var = new p(this);
        }
        d0Var.r(liveData, g0Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A0(k kVar) {
        if (kVar != null && kVar.c() != null && this.f70836g.f() != null) {
            d0<T> d0Var = this.f70836g;
            d0Var.q((IPv4WanBean) d0Var.f());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B0() throws Exception {
        p.t().O2(true);
        this.f70854n.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C0(Throwable th2) throws Exception {
        p.t().O2(false);
        this.f70854n.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D0(b bVar) throws Exception {
        J0();
        K0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E0(boolean z10) throws Exception {
        p.t().O2(true);
        if (l()) {
            IPv4WanBean iPv4WanBean = (IPv4WanBean) this.f70836g.f();
            if (iPv4WanBean != null) {
                iPv4WanBean.setEnablePing(Boolean.valueOf(z10));
            }
            this.f70836g.n(iPv4WanBean);
        }
        this.f70854n.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F0(Throwable th2) throws Exception {
        p.t().O2(false);
        this.f70854n.n(Boolean.FALSE);
    }

    private b Y() {
        f0();
        return (p() ? this.f70834e.W() : l() ? this.f70834e.A() : this.f70834e.C()).repeatWhen(new l(this)).subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 o0(z zVar) throws Exception {
        return zVar.delay(15, TimeUnit.SECONDS);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 p0(Throwable th2) throws Exception {
        return Objects.equals(th2.getMessage(), "retry") ? z.just(1) : z.error(th2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 r0(Long l10) throws Exception {
        return this.f70834e.C();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 s0(InternetStatusBean internetStatusBean) throws Exception {
        return EnumWanDialStatus.CONNECTED == internetStatusBean.getDialStatus() ? z.timer(5, TimeUnit.SECONDS).flatMap(new q(this)) : z.error((Throwable) new Exception());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0() throws Exception {
        this.f70855o.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u0(Throwable th2) throws Exception {
        this.f70855o.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 v0(Long l10) throws Exception {
        return this.f70834e.F();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 w0(InternetStatusBean internetStatusBean) throws Exception {
        return (EnumWanDialStatus.CONNECTED == internetStatusBean.getDialStatus() || EnumWanDialStatus.DISCONNECTED == internetStatusBean.getDialStatus()) ? z.just(internetStatusBean) : z.error((Throwable) new Exception("retry"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean x0(GenericNetwork genericNetwork) {
        return Boolean.valueOf(!this.f60585c.G());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y0(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.f70856p.n(Boolean.TRUE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z0(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.f70836g.q(((IPv4InfoBean) kVar.c()).getIPv4WanBean());
        }
    }

    public void G0(boolean z10) {
        IPv4WanBean iPv4WanBean = new IPv4WanBean();
        iPv4WanBean.setEnablePing(Boolean.valueOf(z10));
        if (p()) {
            this.f70834e.G0(new WanIspResult(iPv4WanBean)).L0(new r(this), new s(this));
            return;
        }
        this.f70834e.C0(iPv4WanBean).R(new t(this)).L(new u(this)).L0(new d(this, z10), new e(this));
    }

    public void H0(IPv4WanBean iPv4WanBean) {
        this.f70858r.n(iPv4WanBean);
    }

    public void I0() {
        J0();
        this.f70853m = Y();
    }

    public void J0() {
        b bVar = this.f70853m;
        if (bVar != null && !bVar.isDisposed()) {
            this.f70853m.dispose();
            this.f70853m = null;
        }
    }

    public void K0() {
        b bVar = this.f70859s;
        if (bVar != null && !bVar.isDisposed()) {
            this.f70859s.dispose();
            this.f70859s = null;
        }
    }

    public void Z(boolean z10) {
        k f10 = this.f70834e.B().f();
        if (f10 != null && f10.c() != null) {
            CellularWanBean cellularWanBean = (CellularWanBean) f10.c();
            CellularWanResult ethernetWan = z10 ? cellularWanBean.getEthernetWan() : cellularWanBean.getCellularWan();
            this.f70836g.n(ethernetWan == null ? null : ethernetWan.getIPv4WanBean());
        }
    }

    public LiveData<Boolean> a0() {
        return this.f70856p;
    }

    public LiveData<Boolean> b0() {
        return this.f70855o;
    }

    public void c0() {
        K0();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f70859s = z.timer(5, timeUnit).flatMap(new f(this)).flatMap(new g()).retryWhen(new h()).flatMap(new i(this)).timeout(40, timeUnit).doFinally(new j(this)).doOnError(new k(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public InternetStatusBean d0() {
        return this.f70834e.G();
    }

    public LiveData<Boolean> e0() {
        return this.f70854n;
    }

    public void f0() {
        this.f70834e.H().subscribe();
    }

    public LiveData<Boolean> g0() {
        return this.f70857q;
    }

    public LiveData<IPv4WanBean> h0() {
        return this.f70858r;
    }

    public LiveData<Boolean> i0() {
        return r0.b(this.f60585c.w(), new m(this));
    }

    public WanIspResult j0() {
        return this.f70834e.V();
    }

    public void k0() {
        this.f70834e.W().subscribe();
    }

    public void l0() {
        this.f70857q.n(Boolean.TRUE);
    }

    public boolean m0() {
        return !z() || r() || this.f60585c.G();
    }

    public boolean n0() {
        return !z() && this.f60585c.d6() && r();
    }
}
