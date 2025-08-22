package com.tplink.tpm5.component.more.wan.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.wan.repository.bo.CellularWanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanDialStatus;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.WanIspResult;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.InternetStatusBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.CellularWanResult;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import td.a;

public class m0 extends p0<IPv6InfoBean> {

    /* renamed from: j  reason: collision with root package name */
    private final int f70815j = 10;

    /* renamed from: k  reason: collision with root package name */
    private final int f70816k = 40;

    /* renamed from: l  reason: collision with root package name */
    private final int f70817l = 15;

    /* renamed from: m  reason: collision with root package name */
    private final f0<Boolean> f70818m = new f0<>();

    /* renamed from: n  reason: collision with root package name */
    private final f0<Boolean> f70819n = new f0<>();

    /* renamed from: o  reason: collision with root package name */
    private final f0<Boolean> f70820o = new f0<>();

    /* renamed from: p  reason: collision with root package name */
    private final f0<IPv6InfoBean> f70821p = new f0<>();

    /* renamed from: q  reason: collision with root package name */
    private final f0<Boolean> f70822q = new f0<>();

    /* renamed from: r  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f70823r = new SingleLiveEvent2<>();

    /* renamed from: s  reason: collision with root package name */
    private b f70824s;

    /* renamed from: t  reason: collision with root package name */
    private b f70825t;

    /* renamed from: u  reason: collision with root package name */
    private b f70826u;

    /* renamed from: v  reason: collision with root package name */
    private b f70827v = null;

    public m0(@NonNull Application application, androidx.lifecycle.m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        g0 g0Var;
        LiveData liveData;
        d0<T> d0Var;
        if (l()) {
            d0Var = this.f70836g;
            liveData = this.f70834e.B();
            g0Var = new h0(this);
        } else {
            d0Var = this.f70836g;
            liveData = this.f70834e.J();
            g0Var = new i0(this);
        }
        d0Var.r(liveData, g0Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A0(boolean z10, IPv6InfoBean iPv6InfoBean) throws Exception {
        IPv6InfoBean iPv6InfoBean2 = (IPv6InfoBean) this.f70836g.f();
        if (iPv6InfoBean2 != null) {
            iPv6InfoBean2.setEnable(z10);
            this.f70836g.n(iPv6InfoBean2);
        }
        if (l() && this.f70834e.B().f() != null) {
            CellularWanBean cellularWanBean = (CellularWanBean) this.f70834e.B().f().c();
            if (!(cellularWanBean == null || cellularWanBean.getEthernetWan() == null || cellularWanBean.getEthernetWan().getIpv6Info() == null)) {
                cellularWanBean.getEthernetWan().getIpv6Info().setEnableIPv6(z10);
                this.f70834e.I0(cellularWanBean);
            }
            this.f70834e.A().subscribe();
        }
        this.f70818m.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B0(Throwable th2) throws Exception {
        this.f70818m.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C0(Long l10) throws Exception {
        b bVar = this.f70824s;
        if (bVar != null && !bVar.isDisposed()) {
            this.f70824s.dispose();
            a.k("IPv6 open/close timeout");
            this.f70822q.n(Boolean.TRUE);
        }
    }

    private b W() {
        return this.f70834e.H().repeatWhen(new b0(this)).subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 n0(z zVar) throws Exception {
        return zVar.delay(15, TimeUnit.SECONDS);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 p0(Long l10) throws Exception {
        return this.f70834e.H();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 q0(InternetStatusBean internetStatusBean) throws Exception {
        return EnumWanDialStatus.CONNECTED == internetStatusBean.getDialStatus() ? z.timer(5, TimeUnit.SECONDS).flatMap(new g0(this)) : z.error((Throwable) new Exception());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r0() throws Exception {
        this.f70819n.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0(Throwable th2) throws Exception {
        this.f70819n.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 t0(Long l10) throws Exception {
        return this.f70834e.K();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 u0(InternetStatusBean internetStatusBean) throws Exception {
        return (EnumWanDialStatus.CONNECTED == internetStatusBean.getDialStatus() || EnumWanDialStatus.DISCONNECTED == internetStatusBean.getDialStatus()) ? z.just(internetStatusBean) : z.error((Throwable) new Exception("retry"));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 v0(Throwable th2) throws Exception {
        return Objects.equals(th2.getMessage(), "retry") ? z.just(1) : z.error(th2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean w0(GenericNetwork genericNetwork) {
        return Boolean.valueOf(!this.f60585c.G());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x0(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.f70823r.n(Boolean.TRUE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y0(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.f70836g.n((IPv6InfoBean) kVar.c());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 z0(Long l10) throws Exception {
        a.k("get ipv6 info");
        return this.f70834e.H();
    }

    public void D0(boolean z10) {
        IPv6WanBean iPv6WanBean;
        Boolean bool;
        b bVar = this.f70824s;
        if (bVar != null && !bVar.isDisposed()) {
            this.f70824s.dispose();
        }
        if (z10) {
            IPv6InfoBean I = this.f70834e.I();
            if (I == null || I.getIPv6WanBean() == null) {
                iPv6WanBean = new IPv6WanBean();
                iPv6WanBean.setWanConnectType(EnumWanConnectType.DYNAMIC_IPV6);
                iPv6WanBean.setAddressType(EnumIPv6AddressType.STATEFUL);
                bool = Boolean.TRUE;
            } else {
                iPv6WanBean = new IPv6WanBean();
                iPv6WanBean.setWanConnectType(I.getIPv6WanBean().getWanConnectType());
                iPv6WanBean.setAddressType(I.getIPv6WanBean().getAddressType());
                bool = Boolean.valueOf(I.getIPv6WanBean().isAutoDNS());
            }
            iPv6WanBean.setEnableAutoDNS(bool);
        } else {
            iPv6WanBean = null;
        }
        io.reactivex.a D0 = this.f70834e.D0(z10, iPv6WanBean);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f70824s = D0.o(z.timer(5, timeUnit).flatMap(new w(this))).doOnNext(new d0(this, z10)).doOnError(new e0(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        z.timer(30, timeUnit).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new f0(this));
    }

    public void E0(IPv6InfoBean iPv6InfoBean) {
        this.f70821p.n(iPv6InfoBean);
    }

    public void F0() {
        G0();
        this.f70825t = W();
    }

    public void G0() {
        b bVar = this.f70825t;
        if (bVar != null && !bVar.isDisposed()) {
            this.f70825t.dispose();
            this.f70825t = null;
        }
    }

    public void H0() {
        b bVar = this.f70827v;
        if (bVar != null && !bVar.isDisposed()) {
            this.f70827v.dispose();
            this.f70827v = null;
        }
    }

    public void X(boolean z10) {
        k f10 = this.f70834e.B().f();
        if (f10 != null && f10.c() != null) {
            CellularWanBean cellularWanBean = (CellularWanBean) f10.c();
            CellularWanResult ethernetWan = z10 ? cellularWanBean.getEthernetWan() : cellularWanBean.getCellularWan();
            this.f70836g.n(ethernetWan == null ? null : ethernetWan.getIPv6InfoBean());
        }
    }

    public LiveData<Boolean> Y() {
        return this.f70823r;
    }

    public InternetStatusBean Z() {
        return this.f70834e.L();
    }

    public IPv6InfoBean a0() {
        return this.f70834e.I();
    }

    public LiveData<Boolean> b0() {
        return this.f70818m;
    }

    public void c0() {
        H0();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f70827v = z.timer(8, timeUnit).flatMap(new k0(this)).flatMap(new l0()).retryWhen(new x()).flatMap(new y(this)).timeout(40, timeUnit).doFinally(new z(this)).doOnError(new a0(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public LiveData<Boolean> d0() {
        return this.f70819n;
    }

    public LiveData<Boolean> e0() {
        return this.f70820o;
    }

    public LiveData<IPv6InfoBean> f0() {
        return this.f70821p;
    }

    public LiveData<Boolean> g0() {
        return r0.b(this.f60585c.w(), new c0(this));
    }

    public LiveData<Boolean> h0() {
        return this.f70822q;
    }

    public WanIspResult i0() {
        return this.f70834e.V();
    }

    public void j0() {
        this.f70834e.W().subscribe();
    }

    public void k0() {
        this.f70820o.n(Boolean.TRUE);
    }

    public boolean l0() {
        if (z()) {
            return s() || this.f60585c.G();
        }
        return false;
    }

    public boolean m0() {
        return !z() && this.f60585c.d6() && s();
    }
}
