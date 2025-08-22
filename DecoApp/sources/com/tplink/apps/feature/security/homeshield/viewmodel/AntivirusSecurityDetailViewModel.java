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
import com.tplink.apps.data.security.homeshield.model.i;
import com.tplink.apps.data.security.homeshield.model.j;
import com.tplink.apps.data.security.homeshield.model.o;
import com.tplink.apps.data.security.homeshield.repository.l0;
import com.tplink.apps.data.security.homeshield.repository.n0;
import com.tplink.apps.feature.security.homeshield.bean.analysis.SecurityAnalysisBean;
import com.tplink.apps.feature.security.homeshield.bean.analysis.SecurityProtectionTypeAnalysisBean;
import com.tplink.apps.feature.security.homeshield.c;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.schedulers.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
import q4.a;

@HiltViewModel
public class AntivirusSecurityDetailViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private final n0 f39506c;

    /* renamed from: d  reason: collision with root package name */
    private final a f39507d;

    /* renamed from: e  reason: collision with root package name */
    private final l0 f39508e;

    /* renamed from: f  reason: collision with root package name */
    private final io.reactivex.disposables.a f39509f = new io.reactivex.disposables.a();

    /* renamed from: g  reason: collision with root package name */
    private final List<String> f39510g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final List<String> f39511h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private final d0<Boolean> f39512i = new d0<>();

    @Inject
    public AntivirusSecurityDetailViewModel(@NonNull m0 m0Var, l0 l0Var, a aVar, n0 n0Var) {
        super(m0Var);
        this.f39508e = l0Var;
        this.f39507d = aVar;
        this.f39506c = n0Var;
        M();
        N();
    }

    private void M() {
        this.f39510g.clear();
        this.f39510g.addAll(this.f39506c.f());
    }

    private void N() {
        this.f39511h.clear();
        this.f39511h.addAll(this.f39506c.h());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ c c0(o oVar) {
        if (oVar == null) {
            return null;
        }
        return oVar.e();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int d0(n8.c cVar, n8.c cVar2) {
        return cVar.d() == cVar2.d() ? cVar.h().compareToIgnoreCase(cVar2.h()) : cVar.d() - cVar2.d();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ g e0(o oVar) {
        if (oVar == null) {
            return null;
        }
        return oVar.f();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0() throws Exception {
        this.f39512i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(Throwable th2) throws Exception {
        this.f39512i.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0() throws Exception {
        this.f39512i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(Throwable th2) throws Exception {
        this.f39512i.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0() throws Exception {
        v0("client_security");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0() throws Exception {
        v0("network_security");
    }

    private void s0(n8.c cVar) {
        String r10 = this.f39507d.r(cVar.u().i());
        if (r10 != null) {
            cVar.F(r10);
        }
        String u10 = this.f39507d.u(cVar.u().i());
        if (u10 != null) {
            cVar.G(u10);
        }
    }

    private void u0() {
        this.f39506c.g().K0(new i0(this));
    }

    private void v0(String str) {
        this.f39509f.e();
        this.f39509f.b(this.f39506c.i(str, "client_security".equals(str) ? 2000 : 500).subscribe());
    }

    public LiveData<Boolean> A() {
        return this.f39512i;
    }

    public LiveData<c> B() {
        return r0.b(x(), new e0());
    }

    public List<n8.c> C(c cVar) {
        ArrayList arrayList = new ArrayList();
        if (!(cVar == null || cVar.e() == null)) {
            for (i cVar2 : new ArrayList(cVar.e())) {
                n8.c cVar3 = new n8.c(cVar2);
                s0(cVar3);
                arrayList.add(cVar3);
            }
        }
        Collections.sort(arrayList, new h0());
        return arrayList;
    }

    public LiveData<g> D() {
        return r0.b(x(), new d0());
    }

    public LiveData<Boolean> E() {
        return this.f39508e.u();
    }

    public int F() {
        j t10 = this.f39508e.t();
        if (t10 == null || t10.h() == null) {
            return c.f.security_scan_home_care_free_trial;
        }
        int abTestFreeTrialDate = t10.h().getAbTestFreeTrialDate();
        return abTestFreeTrialDate != 0 ? abTestFreeTrialDate != 1 ? c.f.security_scan_home_care_free_trial : c.f.hs_security_ab_test_trial_six_month_trial : c.f.hs_security_ab_test_trial_one_year_trial;
    }

    public List<n8.c> G(g gVar) {
        return n8.c.r(gVar, this.f39510g, this.f39508e.q0(), Y());
    }

    public List<String> H() {
        return this.f39510g;
    }

    public int I() {
        return this.f39508e.b() ? c.f.security_scan_homeshield_pro_upgrade : c.f.security_scan_homeshield_pro_upgrade_new;
    }

    public int J(o oVar) {
        if (oVar == null) {
            return 0;
        }
        return oVar.g(b0(), H(), L());
    }

    public List<n8.c> K(g gVar) {
        return n8.c.A(gVar, this.f39511h, W(), this.f39508e.n0(), this.f39508e.K());
    }

    public List<String> L() {
        return this.f39511h;
    }

    public boolean O() {
        return this.f39508e.I() || T();
    }

    public boolean P() {
        return this.f39508e.o();
    }

    public boolean Q() {
        return b0() && P();
    }

    public boolean R() {
        return this.f39508e.q0();
    }

    public boolean S() {
        return this.f39508e.h0();
    }

    public boolean T() {
        return this.f39508e.i();
    }

    public boolean U() {
        return !b0() && T() && !this.f39508e.h();
    }

    public boolean V() {
        return this.f39508e.w0();
    }

    public boolean W() {
        return this.f39508e.j0();
    }

    public boolean X() {
        return Boolean.TRUE.equals(E().f());
    }

    public boolean Y() {
        return this.f39508e.C();
    }

    public Boolean Z() {
        return Boolean.valueOf(this.f39506c.a());
    }

    public boolean a0() {
        return this.f39508e.k0();
    }

    public boolean b0() {
        return this.f39508e.e();
    }

    public void l0() {
        if (this.f39509f.g() == 0) {
            this.f39509f.e();
            this.f39509f.b(this.f39506c.i("network_security", 500).subscribe());
        }
    }

    public void m0(boolean z10) {
        this.f39508e.d0(z10).L0(new b0(this), new c0(this));
    }

    public void n0() {
        this.f39508e.P();
    }

    public void o0() {
        this.f39508e.L();
    }

    public SecurityAnalysisBean p(int i10, int i11, List<n8.c> list, List<n8.c> list2) {
        SecurityAnalysisBean securityAnalysisBean = new SecurityAnalysisBean();
        securityAnalysisBean.setTime(System.currentTimeMillis());
        securityAnalysisBean.setAutoScan(Boolean.FALSE);
        securityAnalysisBean.setRiskCount(String.valueOf(i10));
        securityAnalysisBean.setTipsCount(String.valueOf(i11));
        o f10 = x().f();
        g f11 = f10 != null ? f10.f() : null;
        if (f11 != null) {
            securityAnalysisBean.setComplete(Boolean.valueOf("idle".equals(f11.n())));
            securityAnalysisBean.setNetworkSecurity(new SecurityAnalysisBean.NetworkSecurityAnalysisBean(list, list2));
        }
        return securityAnalysisBean;
    }

    public void p0(AntivirusSecurityType antivirusSecurityType) {
        this.f39508e.k(antivirusSecurityType, true).L0(new f0(this), new g0(this));
    }

    public String q(String str) {
        j t10 = this.f39508e.t();
        return ((t10 == null || t10.h() == null || !Boolean.TRUE.equals(Boolean.valueOf(t10.h().isTracking()))) ? new SecurityProtectionTypeAnalysisBean(str) : new SecurityProtectionTypeAnalysisBean(str, t10)).toString();
    }

    public void q0(AntivirusSecurityType antivirusSecurityType) {
        if (O()) {
            p0(antivirusSecurityType);
        } else {
            m0(true);
        }
    }

    public void r() {
        if (T()) {
            this.f39508e.j().J0();
        }
    }

    public void r0() {
        this.f39508e.l0();
    }

    public void s() {
        this.f39509f.e();
    }

    public void stopScan() {
        s();
        this.f39506c.c().J0();
    }

    public boolean t() {
        return this.f39508e.v0();
    }

    public void t0() {
        if (Q()) {
            this.f39506c.e(this.f39507d.v()).N0(b.d()).K0(new j0(this));
        }
    }

    public boolean u() {
        return this.f39508e.s();
    }

    public LiveData<AntivirusModel> v() {
        return this.f39508e.g();
    }

    public boolean w() {
        return this.f39508e.F();
    }

    public LiveData<o> x() {
        return this.f39506c.b();
    }

    public void y() {
        s();
        u0();
    }

    public String z() {
        return (this.f39508e.t() == null || !Boolean.TRUE.equals(Boolean.valueOf(this.f39508e.t().l()))) ? this.f39508e.b() ? "pkgmgr" : "pkgmgr/networkProtection" : "trial";
    }
}
