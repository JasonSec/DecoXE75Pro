package com.tplink.apps.feature.security.homeshield.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.security.homeshield.model.AntivirusModel;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.data.security.homeshield.model.c;
import com.tplink.apps.data.security.homeshield.model.g;
import com.tplink.apps.data.security.homeshield.model.j;
import com.tplink.apps.data.security.homeshield.model.o;
import com.tplink.apps.data.security.homeshield.repository.l0;
import com.tplink.apps.data.security.homeshield.repository.n0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.security.homeshield.bean.analysis.SecurityAnalysisBean;
import com.tplink.apps.feature.security.homeshield.c;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import javax.inject.Inject;
import q4.a;

@HiltViewModel
public class AntivirusScanScaffoldViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private final l0 f39497c;

    /* renamed from: d  reason: collision with root package name */
    private final a f39498d;

    /* renamed from: e  reason: collision with root package name */
    private final n0 f39499e;

    /* renamed from: f  reason: collision with root package name */
    private String f39500f = null;

    /* renamed from: g  reason: collision with root package name */
    private boolean f39501g = false;

    /* renamed from: h  reason: collision with root package name */
    private final io.reactivex.disposables.a f39502h = new io.reactivex.disposables.a();

    /* renamed from: i  reason: collision with root package name */
    private final d0<Boolean> f39503i = new d0<>();

    /* renamed from: j  reason: collision with root package name */
    private final d0<Void> f39504j = new d0<>();

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent2<String> f39505k = new SingleLiveEvent2<>();

    @Inject
    public AntivirusScanScaffoldViewModel(@NonNull m0 m0Var, l0 l0Var, a aVar, n0 n0Var) {
        super(m0Var);
        this.f39497c = l0Var;
        this.f39498d = aVar;
        this.f39499e = n0Var;
    }

    private void C0() {
        this.f39499e.g().K0(new x(this));
    }

    private void D0(String str) {
        this.f39502h.e();
        this.f39502h.b(this.f39499e.i(str, "client_security".equals(str) ? 2000 : 500).subscribe());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ c j0(o oVar) {
        if (oVar == null) {
            return null;
        }
        return oVar.e();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ g k0(o oVar) {
        if (oVar == null) {
            return null;
        }
        return oVar.f();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0() throws Exception {
        this.f39504j.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0() throws Exception {
        this.f39504j.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0() throws Exception {
        this.f39503i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(Throwable th2) throws Exception {
        this.f39503i.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0() throws Exception {
        this.f39503i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(Throwable th2) throws Exception {
        this.f39503i.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r0() throws Exception {
        D0("client_security");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0() throws Exception {
        D0("network_security");
    }

    public int A() {
        return this.f39497c.m();
    }

    public void A0(boolean z10, boolean z11) {
        this.f39497c.U(z10, z11);
    }

    public boolean B() {
        return this.f39497c.F();
    }

    public void B0() {
        if (Z() && !this.f39501g) {
            this.f39499e.e(this.f39498d.v()).N0(b.d()).K0(new t(this));
        }
    }

    public LiveData<o> C() {
        return this.f39499e.b();
    }

    public void D() {
        this.f39502h.e();
        C0();
    }

    public String E() {
        return (this.f39497c.t() == null || !Boolean.TRUE.equals(Boolean.valueOf(this.f39497c.t().l()))) ? this.f39497c.b() ? "pkgmgr" : "pkgmgr/networkProtection" : "trial";
    }

    public void E0() {
        this.f39499e.j("network_security").subscribe();
        if (Z()) {
            this.f39499e.j("client_security").subscribe();
        }
    }

    public LiveData<Integer> F() {
        return this.f39497c.w();
    }

    public SecurityAnalysisBean F0(int i10, int i11, o oVar) {
        SecurityAnalysisBean securityAnalysisBean = new SecurityAnalysisBean();
        securityAnalysisBean.setTime(System.currentTimeMillis());
        Boolean bool = Boolean.TRUE;
        securityAnalysisBean.setComplete(bool);
        securityAnalysisBean.setAutoScan(bool);
        securityAnalysisBean.setRiskCount(String.valueOf(i10));
        securityAnalysisBean.setTipsCount(String.valueOf(i11));
        g f10 = oVar.f();
        if (f10 != null) {
            securityAnalysisBean.setNetworkSecurity(new SecurityAnalysisBean.NetworkSecurityAnalysisBean(n8.c.r(f10, this.f39499e.f(), this.f39497c.q0(), this.f39497c.C()), n8.c.A(f10, this.f39499e.h(), this.f39497c.j0(), this.f39497c.n0(), this.f39497c.K())));
        }
        AntivirusModel f11 = z().f();
        if (f11 != null) {
            securityAnalysisBean.setAntivirus(new SecurityAnalysisBean.AntivirusAnalysisBean(h0(), f11));
        }
        return securityAnalysisBean;
    }

    public LiveData<Boolean> G() {
        return this.f39503i;
    }

    public LiveData<Integer> H() {
        return this.f39497c.Q();
    }

    public LiveData<c> I() {
        return r0.b(C(), new o());
    }

    public String J() {
        return this.f39500f;
    }

    public LiveData<String> K() {
        return this.f39505k;
    }

    public String L() {
        return this.f39497c.c0();
    }

    public LiveData<g> M() {
        return r0.b(C(), new w());
    }

    public LiveData<Boolean> N() {
        return this.f39497c.u();
    }

    public LiveData<Integer> O() {
        return this.f39497c.B();
    }

    public int P() {
        return this.f39497c.b() ? c.f.security_antivirus_not_protected : c.f.security_antivirus_not_protected_new;
    }

    public int Q(int i10) {
        return this.f39497c.b() ? i10 == 1 ? c.f.security_antivirus_protected_time_singular : c.f.security_antivirus_protected_time_plural : i10 == 1 ? c.f.security_antivirus_protected_time_singular_new : c.f.security_antivirus_protected_time_plural_new;
    }

    public int R() {
        return this.f39497c.b() ? c.f.home_shield_pro : c.f.subscribe_success_option_security;
    }

    public int S() {
        return this.f39497c.b() ? c.f.home_shield_pro : c.f.subscribe_success_option_security;
    }

    public LiveData<Void> T() {
        return this.f39504j;
    }

    public String U() {
        return this.f39497c.a();
    }

    public int V(o oVar) {
        if (oVar == null) {
            return 0;
        }
        return oVar.g(h0(), this.f39499e.f(), this.f39499e.h());
    }

    public boolean W() {
        return this.f39497c.I() || c0();
    }

    public boolean X() {
        return this.f39497c.f();
    }

    public boolean Y() {
        return this.f39497c.c();
    }

    public boolean Z() {
        return h0() && a0();
    }

    public boolean a0() {
        return this.f39497c.o();
    }

    public boolean b0() {
        return this.f39497c.h0();
    }

    public boolean c0() {
        return this.f39497c.i();
    }

    public boolean d0() {
        return !h0() && c0() && !this.f39497c.h();
    }

    public boolean e0() {
        return this.f39497c.w0();
    }

    public boolean f0() {
        return Boolean.TRUE.equals(N().f());
    }

    public boolean g0() {
        return this.f39497c.k0();
    }

    public boolean h0() {
        return this.f39497c.e();
    }

    public boolean i0() {
        return this.f39497c.i0();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f39502h.e();
    }

    public void q() {
        if (c0()) {
            this.f39497c.j().J0();
        }
    }

    public void r() {
        this.f39502h.e();
    }

    public void s() {
        if (e0()) {
            z0("network_security");
            D();
        }
    }

    public int t() {
        j t10 = this.f39497c.t();
        if (t10 == null || t10.h() == null) {
            return c.f.subscribe_free_trial_tips;
        }
        int abTestFreeTrialDate = t10.h().getAbTestFreeTrialDate();
        return abTestFreeTrialDate != 0 ? abTestFreeTrialDate != 1 ? c.f.subscribe_free_trial_tips : c.f.hs_security_ab_test_trial_six_month_trial : c.f.hs_security_ab_test_trial_one_year_trial;
    }

    public void t0() {
        ol.a aVar;
        z zVar;
        ArrayList arrayList = new ArrayList();
        if (W() || c0()) {
            zVar = this.f39497c.V();
            aVar = new r(this);
        } else {
            zVar = this.f39497c.S();
            aVar = new s(this);
        }
        arrayList.add(zVar.doFinally(aVar));
        arrayList.addAll(this.f39497c.r());
        z.mergeDelayError(arrayList, 2).subscribe();
    }

    public LiveData<String> u() {
        return this.f39497c.n();
    }

    public void u0(String str) {
        z0(str);
        this.f39505k.n(str);
    }

    public LiveData<Boolean> v() {
        return this.f39497c.g0();
    }

    public void v0(boolean z10) {
        this.f39497c.d0(z10).L0(new p(this), new q(this));
    }

    public boolean w() {
        return this.f39497c.v0();
    }

    public void w0(AntivirusSecurityType antivirusSecurityType, boolean z10) {
        this.f39497c.k(antivirusSecurityType, z10).L0(new u(this), new v(this));
    }

    public boolean x() {
        return this.f39497c.s();
    }

    public void x0(AntivirusSecurityType antivirusSecurityType) {
        if (W() || c0()) {
            w0(antivirusSecurityType, true);
        } else {
            v0(true);
        }
    }

    public AntivirusModel y() {
        return this.f39497c.N();
    }

    public void y0(boolean z10) {
        this.f39501g = z10;
    }

    public LiveData<AntivirusModel> z() {
        return this.f39497c.g();
    }

    public void z0(String str) {
        this.f39500f = str;
    }
}
