package com.tplink.tpm5.component.dashboard.viewmodel;

import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.network.manager.context.NetworkConnectionResult;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.repo.g;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuHomeCareCloudRepository;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuProviderRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBaseBean;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.nbu.bean.provider.DeviceBindBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.Norton360CanaryAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.dashboard.view.ForceUpgradeFragment;
import com.tplink.tpm5.component.dashboard.view.NetworkRebootFragment;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.more.firmware.repository.m;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.u0;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import xf.a;
import yf.b;
import yf.d;
import yf.e;

public class q extends h {

    /* renamed from: s  reason: collision with root package name */
    private static final String f61029s = "DashboardNetworkViewModel";

    /* renamed from: t  reason: collision with root package name */
    private static final int f61030t = 3;

    /* renamed from: u  reason: collision with root package name */
    private static final int f61031u = 60;

    /* renamed from: v  reason: collision with root package name */
    private static final int f61032v = 6;

    /* renamed from: w  reason: collision with root package name */
    private static final String f61033w = "";

    /* renamed from: x  reason: collision with root package name */
    private static final String f61034x = ForceUpgradeFragment.class.getName();

    /* renamed from: y  reason: collision with root package name */
    private static final String f61035y = NetworkRebootFragment.class.getName();

    /* renamed from: z  reason: collision with root package name */
    private static final Set<String> f61036z = new HashSet();

    /* renamed from: e  reason: collision with root package name */
    private final b f61037e;

    /* renamed from: f  reason: collision with root package name */
    private final d f61038f;

    /* renamed from: g  reason: collision with root package name */
    private final s1 f61039g;

    /* renamed from: h  reason: collision with root package name */
    private final c0 f61040h;

    /* renamed from: i  reason: collision with root package name */
    private final m f61041i;

    /* renamed from: j  reason: collision with root package name */
    private String f61042j = null;

    /* renamed from: k  reason: collision with root package name */
    private final d0<a> f61043k;

    /* renamed from: l  reason: collision with root package name */
    private final f0<Boolean> f61044l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f61045m;

    /* renamed from: n  reason: collision with root package name */
    private String f61046n;

    /* renamed from: o  reason: collision with root package name */
    private io.reactivex.disposables.b f61047o;

    /* renamed from: p  reason: collision with root package name */
    private io.reactivex.disposables.b f61048p;

    /* renamed from: q  reason: collision with root package name */
    private io.reactivex.disposables.b f61049q;

    /* renamed from: r  reason: collision with root package name */
    private io.reactivex.disposables.b f61050r;

    public q(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<a> d0Var = new d0<>();
        this.f61043k = d0Var;
        this.f61044l = new f0<>();
        this.f61045m = false;
        this.f61046n = null;
        this.f61047o = null;
        this.f61048p = null;
        this.f61049q = null;
        this.f61050r = null;
        this.f61037e = b.m();
        this.f61038f = d.l();
        this.f61039g = (s1) t.a(this.f60585c, s1.class);
        this.f61040h = (c0) t.a(this.f60585c, c0.class);
        this.f61041i = (m) t.a(this.f60585c, m.class);
        d0Var.r(this.f60585c.v(), new i(this));
    }

    private void A() {
        if (this.f61048p == null) {
            ArrayList arrayList = new ArrayList(8);
            g c10 = t.c(this.f60585c);
            if (this.f60585c.N6()) {
                Class cls = u0.class;
                arrayList.add(((u0) c10.a(this.f60585c, cls)).J0());
                arrayList.add(((u0) c10.a(this.f60585c, cls)).m2(getApplication(), true).d1());
            }
            if (this.f60585c.q1() || this.f60585c.p1()) {
                Class cls2 = com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0.class;
                arrayList.add(((com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0) c10.a(this.f60585c, cls2)).Z0());
                if (this.f60585c.W3()) {
                    arrayList.add(((com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0) c10.a(this.f60585c, cls2)).r0());
                }
            }
            if (this.f60585c.e4() || this.f60585c.d4()) {
                arrayList.add(((n0) c10.a(this.f60585c, n0.class)).G0());
            }
            this.f61048p = z.timer(6, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).flatMap(new a(arrayList)).doFinally(new h(this)).subscribe();
        }
    }

    private io.reactivex.a C() {
        return this.f61040h.G().retryWhen(new e()).ignoreElements();
    }

    private io.reactivex.a D() {
        return t().p0(C()).M(new f(this)).O(new g(this)).s0();
    }

    private void F() {
        if (this.f60585c.Y3()) {
            ((NbuHomeCareCloudRepository) com.tplink.apps.network.cloud.c.a(this.f60392b, NbuHomeCareCloudRepository.class)).M1(this.f60585c.B()).subscribe();
        }
    }

    private void L() {
        this.f61043k.n(u(f61034x));
    }

    /* access modifiers changed from: private */
    public void M() {
        String z10 = this.f60585c.z();
        List<TMPDeviceBaseBean> a02 = this.f61040h.a0();
        if (this.f61041i.I(a02)) {
            L();
        } else if (this.f61041i.P()) {
            this.f61038f.n(new yf.a(e.J0, Boolean.TRUE), e.f68373d0);
        } else {
            if (this.f61041i.K(a02)) {
                Set<String> set = f61036z;
                if (!set.contains(z10)) {
                    this.f61037e.n(new yf.a(e.f68394o, Collections.emptyMap(), 3), 1000);
                    set.add(z10);
                    return;
                }
            }
            if (this.f61041i.J()) {
                Map<String, Long> C = this.f61041i.C();
                if (C != null) {
                    this.f61041i.c0(false);
                    this.f61037e.n(new yf.a(e.f68394o, C, 2), 1000);
                } else if (!this.f61041i.O()) {
                    this.f61038f.n(new yf.a(e.G0, Collections.emptyMap(), 2), 0);
                }
            } else if (this.f61041i.N()) {
                Map<String, Long> C2 = this.f61041i.C();
                if (C2 != null) {
                    this.f61041i.c0(false);
                }
                if (!this.f61041i.O()) {
                    this.f61038f.n(new yf.a(e.G0, C2), 0);
                }
            } else {
                this.f61038f.k(new yf.a(e.G0, null), 0);
            }
        }
    }

    private boolean N() {
        return RegionCode.PH.getRegionCode().equals(RegionCode.getRegionString(getApplication()).toUpperCase());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean S() throws Exception {
        return Boolean.valueOf(this.f60585c.v8());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 T(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? z.merge(this.f61041i.s().doOnNext(new b(this)), (z<AutoUpdateBean>) this.f61041i.q()) : this.f61041i.q();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(Boolean bool) throws Exception {
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool)) {
            this.f61039g.f1();
            this.f61037e.n(new yf.a(e.S, bool2), e.Z);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ io.reactivex.g V(Long l10) throws Exception {
        return D();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 X(Throwable th2) throws Exception {
        return TMPException.isCancelException(th2) ? z.just(Boolean.TRUE).delay(5, TimeUnit.SECONDS, io.reactivex.schedulers.b.i()) : z.error(th2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(Throwable th2) throws Exception {
        M();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0() throws Exception {
        this.f61049q = null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(List list, k0 k0Var, com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0 u0Var) throws Exception {
        p.t().x1(this.f60585c, list, k0Var.d0(), u0Var.p0(), u0Var.j0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(List list, k0 k0Var, n0 n0Var) throws Exception {
        p.t().y1(this.f60585c, list, k0Var.d0(), n0Var.g0(), n0Var.c0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(List list, u0 u0Var) throws Exception {
        p.t().z1(this.f60585c, list, u0Var.m0(), u0Var.k0());
    }

    private void e0() {
        HashMap hashMap = new HashMap();
        for (GenericDevice next : this.f60585c.i()) {
            String deviceId = next.getDeviceId();
            if (!xd.b.i(deviceId) && !xd.b.i(next.getDeviceMac())) {
                hashMap.put(deviceId, new DeviceBindBean(deviceId, next.getDeviceMac()));
            }
        }
        if (this.f61049q == null && !hashMap.isEmpty()) {
            this.f61049q = ((NbuProviderRepository) com.tplink.apps.network.cloud.c.a(this.f60585c.g(), NbuProviderRepository.class)).i(hashMap).subscribeOn(io.reactivex.schedulers.b.d()).doFinally(new d(this)).subscribe();
        }
    }

    private void f0() {
        io.reactivex.disposables.b bVar = this.f61047o;
        if (bVar != null && !bVar.isDisposed()) {
            this.f61047o.dispose();
            this.f61047o = null;
        }
    }

    /* access modifiers changed from: private */
    public void n0(AutoUpdateBean autoUpdateBean) {
        p.t().R1(this.f60585c, this.f60392b.d().getCountryCode(), this.f60585c.r(), this.f60585c.l(), autoUpdateBean);
    }

    /* access modifiers changed from: private */
    public void o0() {
        g c10 = t.c(this.f60585c);
        if (this.f60585c.N6()) {
            s0(c10);
        }
        if (this.f60585c.q1() || this.f60585c.p1()) {
            q0(c10);
        }
        if (this.f60585c.e4() || this.f60585c.d4()) {
            r0(c10);
        }
    }

    private void r0(g gVar) {
        n0 n0Var = (n0) gVar.a(this.f60585c, n0.class);
        List<HomeCareOwnerBean> E0 = n0Var.E0();
        n0Var.y0(E0).M(new o(this, E0, (k0) gVar.a(this.f60585c, k0.class), n0Var)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    /* access modifiers changed from: private */
    public void s(NetworkConnectionResult networkConnectionResult) {
        a aVar;
        if (!O() && !f61034x.equals(this.f61042j)) {
            if (networkConnectionResult == NetworkConnectionResult.CONNECTED) {
                aVar = u("");
                if (this.f61045m) {
                    this.f61045m = false;
                    this.f61044l.q(Boolean.TRUE);
                } else if (((c) this.f61039g.getNetworkContext()).J()) {
                    w();
                    A();
                    F();
                    e0();
                    z();
                }
            } else {
                this.f61037e.k(new yf.a(e.f68386k, null), 0);
                aVar = null;
            }
            td.a.B(f61029s, this.f61042j + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + networkConnectionResult);
            if (aVar != null) {
                this.f61043k.q(aVar);
            }
            if (networkConnectionResult != NetworkConnectionResult.RESET && networkConnectionResult != NetworkConnectionResult.FORCED_OFFLINE) {
                v();
            }
        }
    }

    private void s0(g gVar) {
        u0 u0Var = (u0) gVar.a(this.f60585c, u0.class);
        List<OwnerBean> F0 = u0Var.F0();
        u0Var.C0(F0).M(new p(this, F0, u0Var)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    private io.reactivex.a t() {
        return z.fromCallable(new j(this)).flatMap(new k(this)).ignoreElements().s0();
    }

    private a u(@NonNull String str) {
        boolean z10 = !str.equals(this.f61042j);
        td.a.g("buildPageMetaData", str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f61042j + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + z10);
        this.f61042j = str;
        return new a(str, z10);
    }

    private void v() {
        Boolean T = this.f61039g.T();
        if (Boolean.TRUE.equals(T)) {
            this.f61039g.i1().subscribe(new n(this));
            return;
        }
        Boolean bool = Boolean.FALSE;
        if (bool.equals(T)) {
            String str = this.f61046n;
            if (str == null || !str.equals(this.f60585c.z())) {
                this.f61046n = this.f60585c.z();
                this.f61037e.n(new yf.a(e.S, bool), e.Z);
            }
        }
    }

    private void w() {
        f0();
        this.f61047o = z.intervalRange(0, 2, 3, 60, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).flatMapCompletable(new m(this)).J0();
    }

    private void z() {
        NbuProviderRepository nbuProviderRepository = (NbuProviderRepository) com.tplink.apps.network.cloud.c.a(this.f60585c.g(), NbuProviderRepository.class);
        if (!nbuProviderRepository.a() && this.f60585c.y0() != null && "other".equals(this.f60585c.y0().getProvider()) && this.f61050r == null) {
            this.f61050r = nbuProviderRepository.U1(this.f60585c.B(), this.f60585c.z()).N0(io.reactivex.schedulers.b.d()).J0();
        }
    }

    public void B() {
        this.f61043k.q(u(""));
    }

    public LiveData<Boolean> E() {
        return this.f61044l;
    }

    public LiveData<a> G() {
        return this.f61043k;
    }

    public LiveData<GenericNetwork> H() {
        return this.f60585c.w();
    }

    public LiveData<yf.a<?>> I() {
        return this.f61037e.l();
    }

    public int J() {
        return this.f60585c.u7() ? R.string.delta_device_reboot_to_ap_tips : R.string.delta_device_reboot_tips;
    }

    public void K(Bundle bundle) {
        String str = f61035y;
        this.f61042j = str;
        this.f61043k.q(new a(str, bundle));
    }

    public boolean O() {
        return f61035y.equals(this.f61042j);
    }

    public boolean P() {
        return (!this.f60585c.h1() || !this.f60585c.v1()) && !N() && !this.f60585c.a5() && !this.f60585c.Q0() && !this.f60585c.h6() && !this.f60585c.E7() && !this.f60585c.W3();
    }

    public boolean Q() {
        return this.f60585c.f1() && this.f60585c.t1();
    }

    public boolean R() {
        if (this.f60585c.a4() || this.f60585c.c4() || this.f60585c.n1() || this.f60585c.o1()) {
            return true;
        }
        return this.f60585c.J6();
    }

    public void g0() {
        this.f61039g.f1();
    }

    public void h0(boolean z10) {
        this.f61045m = z10;
    }

    public void i0(Map<String, Long> map) {
        if (map != null) {
            for (Map.Entry next : map.entrySet()) {
                this.f61041i.d0((String) next.getKey(), ((Long) next.getValue()).longValue());
            }
        }
    }

    public boolean j0() {
        return this.f60585c.q6() && this.f60585c.Z0();
    }

    public void k0(Map<String, Long> map) {
        this.f61037e.g();
        this.f61038f.n(new yf.a(e.G0, map), 0);
    }

    public void l0() {
        this.f61046n = this.f60585c.z();
    }

    public void m0() {
        this.f61037e.g();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        y();
        io.reactivex.disposables.b bVar = this.f61049q;
        if (bVar != null && !bVar.isDisposed()) {
            this.f61049q.dispose();
            this.f61049q = null;
        }
        io.reactivex.disposables.b bVar2 = this.f61050r;
        if (bVar2 != null && !bVar2.isDisposed()) {
            this.f61050r.dispose();
            this.f61050r = null;
        }
    }

    public void p0() {
        sk.c.k().v("N360", a.C0470a.U5, new Norton360CanaryAnalysisBean(this.f60392b.d().getCountryCode(), this.f60585c.r()).toString());
    }

    public void q0(g gVar) {
        com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0 u0Var = (com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0) gVar.a(this.f60585c, com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0.class);
        List<com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean> X0 = u0Var.X0();
        u0Var.Q0(X0).M(new c(this, X0, (k0) gVar.a(this.f60585c, k0.class), u0Var)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public void x() {
        this.f61046n = null;
    }

    public void y() {
        f0();
        io.reactivex.disposables.b bVar = this.f61048p;
        if (bVar != null && !bVar.isDisposed()) {
            this.f61048p.dispose();
            this.f61048p = null;
        }
    }
}
