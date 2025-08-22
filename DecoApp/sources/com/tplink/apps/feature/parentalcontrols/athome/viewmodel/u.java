package com.tplink.apps.feature.parentalcontrols.athome.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.google.gson.k;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.athome.repository.g0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlAviraProfileAnalysisBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlBlockAnalysisBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlBlockAnalysisFlexibleConfigBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.subscription.view.BillingPage;
import io.reactivex.disposables.b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import q4.d;

public abstract class u extends j2<a> {

    /* renamed from: n  reason: collision with root package name */
    public static final int f37434n = 0;

    /* renamed from: o  reason: collision with root package name */
    public static final int f37435o = 1;

    /* renamed from: p  reason: collision with root package name */
    public static final int f37436p = 2;

    /* renamed from: q  reason: collision with root package name */
    public static final int f37437q = 3;

    /* renamed from: c  reason: collision with root package name */
    protected final g0 f37438c;

    /* renamed from: d  reason: collision with root package name */
    protected final d f37439d;

    /* renamed from: e  reason: collision with root package name */
    protected final f0<Boolean> f37440e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    protected final SingleLiveEvent<String> f37441f = new SingleLiveEvent<>();

    /* renamed from: g  reason: collision with root package name */
    protected final SingleLiveEvent2<Boolean> f37442g = new SingleLiveEvent2<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<com.tplink.apps.feature.parentalcontrols.athome.bean.a> f37443h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f37444i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<HashSet<String>> f37445j;

    /* renamed from: k  reason: collision with root package name */
    private final f0<HashSet<String>> f37446k;

    /* renamed from: l  reason: collision with root package name */
    private final HashSet<String> f37447l;

    /* renamed from: m  reason: collision with root package name */
    private final HashSet<String> f37448m;

    public u(@NonNull m0 m0Var, g0 g0Var, d dVar) {
        super(m0Var);
        f0<HashSet<String>> f0Var = new f0<>();
        this.f37445j = f0Var;
        this.f37446k = new f0<>();
        HashSet<String> hashSet = new HashSet<>();
        this.f37447l = hashSet;
        this.f37448m = new HashSet<>();
        this.f37438c = g0Var;
        this.f37439d = dVar;
        f0Var.q(hashSet);
    }

    private boolean G0() {
        return this.f37438c.M0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L0(ProfileBasicInfoBean profileBasicInfoBean, a aVar, String str) throws Exception {
        i1(str, profileBasicInfoBean);
        this.f37441f.n(str);
        j1(aVar, profileBasicInfoBean, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M0(a aVar, ProfileBasicInfoBean profileBasicInfoBean, Throwable th2) throws Exception {
        this.f37441f.n(null);
        j1(aVar, profileBasicInfoBean, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N0(a aVar, boolean z10) throws Exception {
        s0(aVar.getName(), z10, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O0(a aVar, boolean z10, Throwable th2) throws Exception {
        s0(aVar.getName(), z10, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P0(a aVar) throws Exception {
        this.f37447l.remove(aVar.g0());
        this.f37445j.n(this.f37447l);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q0(a aVar, b bVar) throws Exception {
        this.f37447l.add(aVar.g0());
        this.f37445j.n(this.f37447l);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R0(a aVar) throws Exception {
        this.f37447l.remove(aVar.g0());
        this.f37445j.n(this.f37447l);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S0(a aVar, b bVar) throws Exception {
        this.f37447l.add(aVar.g0());
        this.f37445j.n(this.f37447l);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T0(a aVar, boolean z10, String str) throws Exception {
        t0(aVar.getName(), z10, true, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U0(a aVar, boolean z10, String str, Throwable th2) throws Exception {
        t0(aVar.getName(), z10, false, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V0(a aVar) throws Exception {
        this.f37442g.n(Boolean.TRUE);
        n1(aVar, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W0(a aVar, Throwable th2) throws Exception {
        this.f37442g.n(Boolean.FALSE);
        n1(aVar, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X0(a aVar) throws Exception {
        this.f37442g.n(Boolean.TRUE);
        n1(aVar, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y0(a aVar, Throwable th2) throws Exception {
        this.f37442g.n(Boolean.FALSE);
        n1(aVar, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z0() throws Exception {
        this.f37440e.n(Boolean.TRUE);
        o1(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a1(Throwable th2) throws Exception {
        this.f37440e.n(Boolean.FALSE);
        o1(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b1(String str) throws Exception {
        this.f37448m.remove(str);
        this.f37446k.n(this.f37448m);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c1(String str, b bVar) throws Exception {
        this.f37448m.add(str);
        this.f37446k.n(this.f37448m);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d1() throws Exception {
        this.f37444i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e1(Throwable th2) throws Exception {
        this.f37444i.n(Boolean.FALSE);
    }

    private void k1(boolean z10, boolean z11) {
        e("CategoryParentalControl", "ActionBlock", new ParentalControlBlockAnalysisBean(r0(), Boolean.valueOf(z10), z11).toString());
    }

    private void l1(boolean z10, boolean z11, String str) {
        e("CategoryParentalControl", "ActionBlock", new ParentalControlBlockAnalysisFlexibleConfigBean(r0(), str, z11).toString());
    }

    private void o1(boolean z10) {
        k kVar = new k();
        kVar.W("saveResult", z10 ? "success" : "failure");
        kVar.W("version", r0());
        e("CategoryParentalControl", "ActionDeleteProfile", kVar.toString());
    }

    private void s0(String str, boolean z10, boolean z11) {
        this.f37443h.n(new com.tplink.apps.feature.parentalcontrols.athome.bean.a(str, z10, z11));
        k1(z10, z11);
    }

    private void t0(String str, boolean z10, boolean z11, String str2) {
        this.f37443h.n(new com.tplink.apps.feature.parentalcontrols.athome.bean.a(str, z10, z11));
        l1(z10, z11, str2);
    }

    public boolean A0() {
        return this.f37438c.d1();
    }

    public boolean B0() {
        return this.f37438c.C1();
    }

    public boolean C0() {
        return !m() && D0();
    }

    public boolean D0() {
        return this.f37438c.c1();
    }

    public boolean E0() {
        return this.f37438c.J0();
    }

    public boolean F0() {
        return this.f37438c.p0();
    }

    public boolean H0() {
        return this.f37438c.e1();
    }

    public boolean I0() {
        return this.f37438c.E0();
    }

    public boolean J0() {
        return this.f37438c.x1();
    }

    public boolean K0() {
        return this.f37438c.z();
    }

    /* renamed from: M */
    public void g(a aVar, ProfileBasicInfoBean profileBasicInfoBean) {
        this.f37438c.O0(aVar).subscribe(new o(this, profileBasicInfoBean, aVar), new p(this, aVar, profileBasicInfoBean));
    }

    /* renamed from: N */
    public void h(a aVar, boolean z10) {
        this.f37438c.l0(aVar.g0(), z10).L(new q(this, aVar)).R(new r(this, aVar)).L0(new s(this, aVar, z10), new t(this, aVar, z10));
    }

    public void O(a aVar, boolean z10, String str) {
        this.f37438c.Q(aVar.g0(), z10, str).L(new d(this, aVar)).R(new e(this, aVar)).L0(new f(this, aVar, z10, str), new g(this, aVar, z10, str));
    }

    public void P() {
        this.f37442g.n(Boolean.TRUE);
    }

    public String Q(String str) {
        return this.f37438c.Q0(str);
    }

    public LiveData<String> R() {
        return this.f37441f;
    }

    public int S(String str) {
        return this.f37438c.s0(str);
    }

    public String T() {
        return this.f37438c.b() ? "pkgmgr" : D0() ? BillingPage.HOME_CARE_UPGRADE : "pkgmgr/familyCare";
    }

    public int U() {
        return this.f37438c.n1();
    }

    public Map<String, String> V(List<String> list) {
        HashMap hashMap = new HashMap();
        if (list == null) {
            return hashMap;
        }
        for (String next : list) {
            String u10 = this.f37439d.u(next);
            if (u10 != null) {
                hashMap.put(next, u10);
            }
        }
        return hashMap;
    }

    public String W(String str) {
        return h0(str).getCustomAvatarBase64();
    }

    public String X(String str) {
        return this.f37438c.j1(str);
    }

    public int Y() {
        return this.f37438c.t0();
    }

    public int Z() {
        return this.f37438c.b() ? c.h.home_shield_pro : c.h.subscribe_success_option_parent_control;
    }

    public LiveData<Boolean> a0() {
        return this.f37442g;
    }

    public int b0(List<String> list) {
        int i10 = 0;
        for (String contains : this.f37439d.v()) {
            if (list.contains(contains)) {
                i10++;
            }
        }
        return i10;
    }

    public a c0(String str) {
        return this.f37438c.y1(str);
    }

    public LiveData<List<a>> d0() {
        return this.f37438c.k();
    }

    public LiveData<com.tplink.apps.feature.parentalcontrols.athome.bean.a> e0() {
        return this.f37443h;
    }

    public LiveData<Boolean> f0() {
        return this.f37444i;
    }

    /* renamed from: f1 */
    public void n(a aVar) {
        this.f37438c.P0(aVar).L0(new b(this, aVar), new c(this, aVar));
    }

    public LiveData<HashSet<String>> g0() {
        return this.f37445j;
    }

    /* renamed from: g1 */
    public void o(a aVar) {
        this.f37438c.D1(aVar).L0(new m(this, aVar), new n(this, aVar));
    }

    public ProfileBasicInfoBean h0(String str) {
        ProfileBasicInfoBean profileBasicInfoBean = (ProfileBasicInfoBean) rd.b.a().n(this.f37438c.i(str), ProfileBasicInfoBean.class);
        return profileBasicInfoBean == null ? new ProfileBasicInfoBean() : profileBasicInfoBean;
    }

    /* renamed from: h1 */
    public void p(a aVar) {
        this.f37438c.T(aVar).L0(new a(this), new l(this));
    }

    public int i() {
        return this.f37438c.i1();
    }

    public LiveData<HashSet<String>> i0() {
        return this.f37446k;
    }

    public void i1(String str, ProfileBasicInfoBean profileBasicInfoBean) {
        this.f37438c.i0(str, rd.b.a().z(profileBasicInfoBean));
    }

    public boolean isFirstTimeApplyCameraPermission() {
        return this.f37438c.P();
    }

    public int j() {
        return this.f37438c.O();
    }

    public LiveData<Boolean> j0() {
        return this.f37440e;
    }

    /* access modifiers changed from: protected */
    public void j1(a aVar, ProfileBasicInfoBean profileBasicInfoBean, boolean z10) {
        if (aVar != null) {
            e("CategoryParentalControl", "ActionCreateProfile", new ParentalControlAviraProfileAnalysisBean(aVar, V(aVar.P()), r0(), G0(), profileBasicInfoBean.getAvatarType(), profileBasicInfoBean.getAgeWheelPosition(), z10).toString());
        }
    }

    public int k() {
        return this.f37438c.g0();
    }

    public int k0() {
        return this.f37438c.b() ? c.h.family_care_reward_subscribe_notice : c.h.family_care_reward_subscribe_notice_new;
    }

    public boolean l() {
        return this.f37438c.y0();
    }

    public int l0() {
        return this.f37438c.b() ? c.h.parent_control_bedtime_weekday_tip : c.h.parent_control_bedtime_weekday_tip_new;
    }

    public boolean m() {
        return this.f37438c.g();
    }

    public int m0() {
        return this.f37438c.b() ? c.h.home_care_upgrade_tip : c.h.home_care_upgrade_tip_parental_control;
    }

    /* access modifiers changed from: protected */
    public void m1(a aVar, List<Integer> list, boolean z10) {
        ParentalControlAviraProfileAnalysisBean parentalControlAviraProfileAnalysisBean = new ParentalControlAviraProfileAnalysisBean(c0(aVar.g0()), V(aVar.P()), r0(), G0(), Q(aVar.g0()), Integer.valueOf(S(aVar.g0())), z10);
        parentalControlAviraProfileAnalysisBean.setModifyContent(list);
        e("CategoryParentalControl", ParentalControlsAnalysis.ACTION_MODIFY_PROFILE, parentalControlAviraProfileAnalysisBean.toString());
    }

    public int n0() {
        return this.f37438c.b() ? c.h.homecare_report_describe_tips : c.h.homecare_report_describe_parent_control_tips;
    }

    /* access modifiers changed from: protected */
    public void n1(a aVar, boolean z10) {
        ParentalControlAviraProfileAnalysisBean parentalControlAviraProfileAnalysisBean = new ParentalControlAviraProfileAnalysisBean(c0(aVar.g0()), V(aVar.P()), r0(), G0(), Q(aVar.g0()), Integer.valueOf(S(aVar.g0())), z10);
        parentalControlAviraProfileAnalysisBean.setModifyContent(aVar);
        e("CategoryParentalControl", ParentalControlsAnalysis.ACTION_MODIFY_PROFILE, parentalControlAviraProfileAnalysisBean.toString());
    }

    public int o0() {
        return this.f37438c.b() ? c.h.parent_control_off_time_everyday_tip : c.h.parent_control_off_time_everyday_tip_new;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f37438c.a();
    }

    public int p0() {
        return this.f37438c.b() ? c.h.home_care_upgrade_tip : c.h.home_care_upgrade_tip_parental_control;
    }

    public int q0() {
        return this.f37438c.b() ? c.h.parent_control_time_limit_everyday_tip : c.h.parent_control_time_limit_everyday_tip_new;
    }

    public void r(String str, int i10) {
        this.f37438c.Y(str, i10).L(new h(this, str)).R(new i(this, str)).L0(new j(this), new k(this));
    }

    public String r0() {
        return xd.b.i(this.f37438c.j()) ? this.f37438c.c() : this.f37438c.j();
    }

    public void setCameraPermissionApply() {
        this.f37438c.F0();
    }

    public boolean u0() {
        return this.f37438c.q();
    }

    public boolean v0() {
        return this.f37438c.k0();
    }

    public boolean w0() {
        return this.f37438c.q0();
    }

    public boolean x0() {
        return this.f37438c.A0();
    }

    public boolean y0() {
        return this.f37438c.B();
    }

    public boolean z0() {
        return this.f37438c.f1();
    }
}
