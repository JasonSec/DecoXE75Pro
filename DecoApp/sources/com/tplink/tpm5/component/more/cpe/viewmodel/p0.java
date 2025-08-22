package com.tplink.tpm5.component.more.cpe.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.q;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import ta.a;

public class p0 extends h {

    /* renamed from: h  reason: collision with root package name */
    private static final int f62253h = 5;

    /* renamed from: i  reason: collision with root package name */
    private static final int f62254i = 10;

    /* renamed from: e  reason: collision with root package name */
    protected q f62255e = ((q) t.a(this.f60585c, w()));

    /* renamed from: f  reason: collision with root package name */
    private final f0<Boolean> f62256f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private b f62257g = null;

    public p0(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CpeInternetInfoBean H(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (CpeInternetInfoBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean I(GenericNetwork genericNetwork) {
        return Boolean.valueOf(!this.f60585c.G());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 L(Long l10) throws Exception {
        return this.f62255e.H();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 M(int i10, long j10, Throwable th2) throws Exception {
        return a.f(th2) ? z.error(th2) : z.just(Boolean.TRUE).delay(((long) i10) - j10, TimeUnit.SECONDS);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(b bVar) throws Exception {
        c0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(CpeInternetInfoBean cpeInternetInfoBean) throws Exception {
        this.f62256f.n(Boolean.TRUE);
        e0(cpeInternetInfoBean, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(CpeInternetInfoBean cpeInternetInfoBean, Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            this.f62256f.n(Boolean.FALSE);
            e0(cpeInternetInfoBean, false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(b bVar) throws Exception {
        c0();
        this.f62256f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(CpeInternetInfoBean cpeInternetInfoBean) throws Exception {
        this.f62256f.n(Boolean.TRUE);
        e0(cpeInternetInfoBean, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(CpeInternetInfoBean cpeInternetInfoBean, Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            this.f62256f.n(Boolean.FALSE);
            e0(cpeInternetInfoBean, false);
        }
    }

    private void T(long j10) {
        c0();
        int i10 = this.f60585c.G() ? 10 : 5;
        this.f62257g = z.timer(j10, TimeUnit.SECONDS).flatMap(new k0(this)).retryWhen(new l0(i10, j10)).repeatWhen(new m0(i10, j10)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    private void e0(CpeInternetInfoBean cpeInternetInfoBean, boolean z10) {
        if (cpeInternetInfoBean.getMobileData() != null) {
            p.t().R2(cpeInternetInfoBean.getMobileData().booleanValue(), z10);
        }
        if (cpeInternetInfoBean.getDataRoaming() != null) {
            p.t().Q2(cpeInternetInfoBean.getDataRoaming().booleanValue(), z10);
        }
    }

    private CpeInternetInfoBean o(boolean z10) {
        CpeInternetInfoBean cpeInternetInfoBean = new CpeInternetInfoBean();
        cpeInternetInfoBean.setDataRoaming(Boolean.valueOf(z10));
        return cpeInternetInfoBean;
    }

    private CpeInternetInfoBean p(boolean z10) {
        CpeInternetInfoBean cpeInternetInfoBean = new CpeInternetInfoBean();
        cpeInternetInfoBean.setEnablePing(Boolean.valueOf(z10));
        return cpeInternetInfoBean;
    }

    private CpeInternetInfoBean q(boolean z10) {
        CpeInternetInfoBean cpeInternetInfoBean = new CpeInternetInfoBean();
        cpeInternetInfoBean.setMobileData(Boolean.valueOf(z10));
        return cpeInternetInfoBean;
    }

    private CpeInternetInfoBean r(String str) {
        CpeInternetInfoBean cpeInternetInfoBean = new CpeInternetInfoBean();
        cpeInternetInfoBean.setNetworkMode(str);
        return cpeInternetInfoBean;
    }

    private CpeInternetInfoBean s(String str) {
        CpeInternetInfoBean cpeInternetInfoBean = new CpeInternetInfoBean();
        cpeInternetInfoBean.setNetworkNrModeType(str);
        return cpeInternetInfoBean;
    }

    public boolean A() {
        return this.f60585c.U1();
    }

    public boolean B() {
        return this.f60585c.T1() || this.f60585c.i6();
    }

    public boolean C() {
        return this.f60585c.o0();
    }

    public boolean D() {
        return this.f60585c.v6();
    }

    public boolean E() {
        return this.f60585c.h7();
    }

    public boolean F() {
        return this.f60585c.P();
    }

    public boolean G() {
        return this.f60585c.U8();
    }

    public void U(CpeInternetInfoBean cpeInternetInfoBean) {
        this.f62255e.R0(cpeInternetInfoBean).R(new c0(this)).L(new g0(this)).L0(new h0(this, cpeInternetInfoBean), new i0(this, cpeInternetInfoBean));
    }

    public void V(boolean z10) {
        U(o(z10));
    }

    public void W(boolean z10) {
        U(p(z10));
    }

    public void X(boolean z10) {
        U(q(z10));
    }

    public void Y(String str) {
        Z(r(str));
    }

    public void Z(CpeInternetInfoBean cpeInternetInfoBean) {
        this.f62255e.R0(cpeInternetInfoBean).R(new o0(this)).L(new g0(this)).L0(new d0(this, cpeInternetInfoBean), new e0(this, cpeInternetInfoBean));
    }

    public void a0(String str) {
        Z(s(str));
    }

    public void b0() {
        T(0);
    }

    public void c0() {
        b bVar = this.f62257g;
        if (bVar != null) {
            bVar.dispose();
            this.f62257g = null;
        }
    }

    public void d0() {
        if (this.f62255e.J() != null) {
            p.t().q2(this.f62255e.J());
        }
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        c0();
    }

    public LiveData<CpeInternetInfoBean> t() {
        return r0.b(this.f62255e.G(), new f0());
    }

    public LiveData<Boolean> u() {
        return this.f62256f;
    }

    public LiveData<Boolean> v() {
        return r0.b(this.f60585c.w(), new j0(this));
    }

    /* access modifiers changed from: protected */
    public Class<? extends q> w() {
        return q.class;
    }

    public String x() {
        return (this.f62255e.G() == null || this.f62255e.G().f() == null || this.f62255e.G().f().c() == null) ? "" : ((CpeInternetInfoBean) this.f62255e.G().f().c()).getNetworkNrModeType();
    }

    public boolean y() {
        return this.f60585c.y1();
    }

    public boolean z() {
        return this.f60585c.Q1();
    }
}
