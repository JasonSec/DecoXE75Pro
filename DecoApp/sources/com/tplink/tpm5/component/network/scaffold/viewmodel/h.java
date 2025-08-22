package com.tplink.tpm5.component.network.scaffold.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.nbu.repo.abtest.NbuAbTestIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.abtest.m;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.subscription.n;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.core.repository.b;
import com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.nbu.bean.abtest.AbTestInfoResult;
import com.tplink.tpm5.component.account.subscription.repository.e;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.e0;
import io.reactivex.z;

public class h extends com.tplink.tpm5.component.core.h {

    /* renamed from: e  reason: collision with root package name */
    private final m f75042e;

    /* renamed from: f  reason: collision with root package name */
    private final n f75043f;

    /* renamed from: g  reason: collision with root package name */
    private final TCDeviceRepository f75044g;

    /* renamed from: h  reason: collision with root package name */
    private final MeshNetworkManager f75045h;

    /* renamed from: i  reason: collision with root package name */
    private final s1 f75046i;

    /* renamed from: j  reason: collision with root package name */
    private final d0<Boolean> f75047j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f75048k = false;

    /* renamed from: l  reason: collision with root package name */
    private boolean f75049l = false;

    /* renamed from: m  reason: collision with root package name */
    private boolean f75050m = false;

    public h(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<Boolean> d0Var = new d0<>();
        this.f75047j = d0Var;
        b c10 = com.tplink.apps.network.cloud.c.c(this.f60585c.g());
        n nVar = (n) c10.a(NbuBillingIntegratedRepository.class);
        this.f75043f = nVar;
        m mVar = (m) c10.a(NbuAbTestIntegratedRepository.class);
        this.f75042e = mVar;
        this.f75044g = (TCDeviceRepository) c10.a(TCDeviceRepository.class);
        this.f75045h = (MeshNetworkManager) c10.a(MeshNetworkManager.class);
        s1 s1Var = (s1) t.c(this.f60585c).a(this.f60585c, s1.class);
        this.f75046i = s1Var;
        d0Var.r(mVar.g2(), new c(this));
        d0Var.r(nVar.e(), new d(this));
        d0Var.r(s1Var.e0(), new e(this));
        k();
    }

    private void j() {
        if (this.f75043f.e().f() != null && this.f75046i.e0().f() != null && !this.f75049l) {
            this.f75049l = true;
            this.f75044g.I(this.f60585c.B()).flatMap(new a(this)).doFinally(new b(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    private void k() {
        this.f75042e.b().subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new g(this)).subscribe();
    }

    private boolean n() {
        String p10 = this.f75042e.p();
        AbTestInfoResult l12 = this.f75042e.l1();
        return m() && p10 != null && p10.equals(this.f60585c.B()) && l12 != null && l12.isSupportFreeTrial();
    }

    private boolean o(AbTestInfoResult abTestInfoResult) {
        boolean z10 = n() && this.f75048k && this.f75050m;
        if (z10 && abTestInfoResult.isTracking()) {
            y();
        }
        return z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 p(CloudResult cloudResult) throws Exception {
        if (cloudResult.getErrorCode() == 0) {
            this.f75050m = true;
            return this.f75042e.R(this.f60585c.B(), ExtensionsKt.h(this.f60585c));
        }
        this.f75050m = false;
        return z.empty();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q() throws Exception {
        if (this.f75047j.f() == null && !n()) {
            this.f75047j.n(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(Boolean bool) throws Exception {
        this.f75048k = !bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(AbTestInfoResult abTestInfoResult) {
        if (this.f75049l) {
            this.f75047j.n(Boolean.valueOf(o(abTestInfoResult)));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(k kVar) {
        j();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(k kVar) {
        j();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(AbTestInfoResult abTestInfoResult, Boolean bool) throws Exception {
        if (!bool.booleanValue()) {
            p.t().O(e.c(abTestInfoResult, ExtensionsKt.h(this.f60585c)), this.f60585c.g().d().getCountryCode(), this.f60585c.r());
            this.f75042e.Z0();
        }
    }

    private void y() {
        AbTestInfoResult f10 = this.f75042e.g2().f();
        if (f10 != null) {
            this.f75042e.g1().doOnNext(new f(this, f10)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    public LiveData<Boolean> l() {
        return this.f75047j;
    }

    public boolean m() {
        return this.f75045h.V2() && ExtensionsKt.A(this.f60585c);
    }

    public void w() {
        this.f75042e.p1();
        this.f75048k = false;
    }

    public void x() {
        AbTestInfoResult f10 = this.f75042e.g2().f();
        if (f10 != null) {
            this.f75047j.n(Boolean.FALSE);
            p.t().N(e.c(f10, ExtensionsKt.h(this.f60585c)), this.f60585c.g().d().getCountryCode(), this.f60585c.r());
        }
    }
}
