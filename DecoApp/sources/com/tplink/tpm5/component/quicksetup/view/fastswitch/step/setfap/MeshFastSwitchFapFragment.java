package com.tplink.tpm5.component.quicksetup.view.fastswitch.step.setfap;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.quicksetup.adapter.p0;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch.v;
import gk.cb;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class MeshFastSwitchFapFragment extends MeshOnboardingBaseFragment<cb, v> {
    private static final long A = 10;
    private static final long B = 60;
    private static final long C = 90;
    private static final long D = 120;

    /* renamed from: z  reason: collision with root package name */
    private static final int f78167z = 5;

    /* renamed from: r  reason: collision with root package name */
    private final List<Integer> f78168r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    private final List<Integer> f78169s = new ArrayList();

    /* renamed from: t  reason: collision with root package name */
    private float f78170t = 0.0f;

    /* renamed from: u  reason: collision with root package name */
    private Runnable f78171u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public Runnable f78172v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f78173w = false;

    /* renamed from: x  reason: collision with root package name */
    private DiscoveredDeviceAliasBean f78174x;

    /* renamed from: y  reason: collision with root package name */
    private c f78175y;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        public void onGlobalLayout() {
            ((cb) MeshFastSwitchFapFragment.this.f21616j).f80994e.requestFocus();
            ((cb) MeshFastSwitchFapFragment.this.f21616j).f80994e.sendAccessibilityEvent(8);
            ((cb) MeshFastSwitchFapFragment.this.f21616j).f80994e.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    class b extends ViewPager2.OnPageChangeCallback {
        b() {
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            MeshFastSwitchFapFragment.this.f21617k.removeCallbacks(MeshFastSwitchFapFragment.this.f78172v);
            MeshFastSwitchFapFragment.this.f21617k.postDelayed(MeshFastSwitchFapFragment.this.f78172v, 10000);
        }
    }

    /* access modifiers changed from: private */
    public void S1(Boolean bool) {
        if (bool == null) {
            V1();
        } else if (bool.booleanValue()) {
            p.t().y0(this.f77876p.b().getDeviceModel().getModel(), this.f77875o.x0(), this.f77875o.y0(), ((v) this.f77872l).j1(), this.f77875o.H0(), ((v) this.f77872l).K().size());
            ((v) this.f77872l).X1();
        } else {
            X1(true, false, false);
        }
    }

    private void T1() {
        if (this.f77877q != null) {
            p.t().V0((int) ((System.currentTimeMillis() - this.f77876p.b().getStartProgressTime()) / 1000), this.f77875o.G1());
            this.f77877q.l();
        }
    }

    private void W1() {
        if (this.f78170t >= 1.0f) {
            ((cb) this.f21616j).f80991b.setProgress(1.0f);
            ((cb) this.f21616j).f80991b.setProgressText((CharSequence) getString(R.string.common_percent_format, 100));
            T1();
            return;
        }
        this.f21617k.removeCallbacks(this.f78171u);
        t2();
        this.f21617k.postDelayed(this.f78171u, 1000);
    }

    /* access modifiers changed from: private */
    public void Y1(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            W1();
        } else {
            X1(false, false, true);
        }
    }

    /* access modifiers changed from: private */
    public void Z1(Boolean bool) {
        if (!Boolean.TRUE.equals(bool)) {
            if (((v) this.f77872l).isWiFiConnected()) {
                X1(false, false, false);
                return;
            }
            r2();
        }
        W1();
    }

    /* access modifiers changed from: private */
    public void b2(Integer num) {
        if (num.intValue() <= -1) {
            X1(false, true, false);
            return;
        }
        q2();
        long intValue = num.intValue() > 0 ? (long) num.intValue() : C;
        if (f2()) {
            ((v) this.f77872l).T1(intValue, true);
            return;
        }
        if (this.f77876p.b().getAppOnboardingMode() == EnumOperationMode.MODE_AP) {
            intValue += 120;
        }
        ((v) this.f77872l).T1(intValue, false);
    }

    private void c2() {
        this.f78170t = 0.0f;
        this.f78171u = new k(this);
    }

    private void d2() {
        this.f78169s.add(Integer.valueOf(R.drawable.svg_fast_switch_set_fap_1));
        this.f78169s.add(Integer.valueOf(R.drawable.svg_fast_switch_set_fap_2));
        this.f78169s.add(Integer.valueOf(R.drawable.svg_fast_switch_set_fap_3));
        this.f78169s.add(Integer.valueOf(R.drawable.svg_fast_switch_set_fap_4));
        this.f78169s.add(Integer.valueOf(R.drawable.svg_fast_switch_set_fap_5));
        this.f78168r.add(Integer.valueOf(R.string.fast_switch_set_fap_tip_1));
        this.f78168r.add(Integer.valueOf(R.string.fast_switch_set_fap_tip_2));
        this.f78168r.add(Integer.valueOf(R.string.fast_switch_set_fap_tip_3));
        this.f78168r.add(Integer.valueOf(R.string.fast_switch_set_fap_tip_4));
        this.f78168r.add(Integer.valueOf(R.string.fast_switch_set_fap_tip_5));
        ((cb) this.f21616j).f80995f.setAdapter(new p0(this.f78169s, this.f78168r));
        T t10 = this.f21616j;
        ((cb) t10).f80993d.setViewPager(((cb) t10).f80995f);
        this.f78172v = new j(this);
        ((cb) this.f21616j).f80995f.registerOnPageChangeCallback(new b());
    }

    private boolean g2(DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        String l12 = ((v) this.f77872l).l1();
        if (((v) this.f77872l).w1() && !i2(discoveredDeviceAliasBean)) {
            return !EnumDeviceNicknameType.GARDEN.getName().equals(l12) && !EnumDeviceNicknameType.GARAGE.getName().equals(l12) && !EnumDeviceNicknameType.FRONT_DOOR.getName().equals(l12) && !EnumDeviceNicknameType.BACK_YARD.getName().equals(l12);
        }
        if (((v) this.f77872l).w1() || !i2(discoveredDeviceAliasBean)) {
            return true;
        }
        return !EnumDeviceNicknameType.STUDY.getName().equals(l12) && !EnumDeviceNicknameType.OFFICE.getName().equals(l12) && !EnumDeviceNicknameType.KITCHEN.getName().equals(l12) && !EnumDeviceNicknameType.MASTER_BEDROOM.getName().equals(l12);
    }

    private boolean h2(EnumOperationMode enumOperationMode, EnumOperationMode enumOperationMode2) {
        EnumOperationMode enumOperationMode3 = EnumOperationMode.MODE_LTE;
        if (enumOperationMode == enumOperationMode3 || enumOperationMode == EnumOperationMode.MODE_MOBILE_5G) {
            return enumOperationMode2 == enumOperationMode3 || enumOperationMode2 == EnumOperationMode.MODE_MOBILE_5G;
        }
        return false;
    }

    private boolean i2(DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        if (discoveredDeviceAliasBean == null) {
            return false;
        }
        if (discoveredDeviceAliasBean.getNicknameCategory() == 1) {
            return true;
        }
        return OnboardingDeviceModel.fromModelOrDefault(discoveredDeviceAliasBean.getDeviceModel()).isOutdoor();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2() {
        float f10 = this.f78170t + 0.005f;
        this.f78170t = f10;
        if (f10 >= 1.0f) {
            ((cb) this.f21616j).f80991b.setProgressText((CharSequence) getString(R.string.common_percent_format, 99));
            ((cb) this.f21616j).f80991b.setProgress(0.99f);
            this.f21617k.removeCallbacks(this.f78171u);
            return;
        }
        ((cb) this.f21616j).f80991b.setProgressText((CharSequence) getString(R.string.common_percent_format, Integer.valueOf((int) (f10 * 100.0f))));
        ((cb) this.f21616j).f80991b.setProgress(this.f78170t);
        this.f21617k.postDelayed(this.f78171u, 1000);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(View view) {
        if (this.f78175y == null) {
            this.f78175y = new c();
        }
        if (!this.f78175y.b(d.b("com/tplink/tpm5/component/quicksetup/view/fastswitch/step/setfap/MeshFastSwitchFapFragment", "lambda$initView$1", new Object[]{view}))) {
            this.f21617k.postDelayed(this.f78171u, 1000);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2() {
        ((cb) this.f21616j).f80995f.setCurrentItem(((cb) this.f21616j).f80995f.getCurrentItem() == 4 ? 0 : ((cb) this.f21616j).f80995f.getCurrentItem() + 1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(Boolean bool) {
        this.f78170t = 0.0f;
        ((cb) this.f21616j).f80991b.setProgress(0.0f);
        ((cb) this.f21616j).f80991b.setProgressText((CharSequence) getString(R.string.common_percent_format, 0));
        this.f21617k.postDelayed(this.f78171u, 1000);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(float f10) {
        float f11 = this.f78170t + f10;
        this.f78170t = f11;
        if (f11 >= 1.0f) {
            this.f21617k.removeCallbacks(this.f78171u);
            ((cb) this.f21616j).f80991b.setProgress(1.0f);
            ((cb) this.f21616j).f80991b.setProgressText((CharSequence) getString(R.string.common_percent_format, 100));
            T1();
            return;
        }
        ((cb) this.f21616j).f80991b.setProgressText((CharSequence) getString(R.string.common_percent_format, Integer.valueOf((int) (f11 * 100.0f))));
        ((cb) this.f21616j).f80991b.setProgress(this.f78170t);
        this.f21617k.postDelayed(this.f78171u, 500);
    }

    @NonNull
    public static MeshFastSwitchFapFragment o2(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshFastSwitchFapFragment meshFastSwitchFapFragment = new MeshFastSwitchFapFragment();
        meshFastSwitchFapFragment.setArguments(bundle);
        return meshFastSwitchFapFragment;
    }

    private void t2() {
        this.f78171u = new l(this, (1.0f - this.f78170t) / 3.0f);
    }

    /* access modifiers changed from: protected */
    /* renamed from: R1 */
    public cb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return cb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String U1() {
        return this.f78174x.getDeviceModel();
    }

    /* access modifiers changed from: protected */
    public void V1() {
        p2();
        if (this.f77877q != null) {
            this.f77877q.g(MeshFastSwitchReplaceErrorFragment.J1(this.f77876p), MeshFastSwitchReplaceErrorFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: protected */
    public void X1(boolean z10, boolean z11, boolean z12) {
        p2();
        if (this.f77877q != null) {
            this.f77877q.g(MeshFastSwitchFapErrorFragment.K1(z10, z11, z12, this.f77876p), MeshFastSwitchFapErrorFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: protected */
    public void a2(Boolean bool) {
        v vVar;
        long j10;
        if (Boolean.TRUE.equals(bool) || !e2()) {
            this.f77875o.S();
            if (this.f77876p.b().getAppOnboardingMode() == EnumOperationMode.MODE_AP) {
                vVar = (v) this.f77872l;
                j10 = 60;
            } else {
                vVar = (v) this.f77872l;
                j10 = A;
            }
            vVar.c1(j10);
            return;
        }
        X1(false, false, false);
    }

    /* access modifiers changed from: protected */
    public boolean e2() {
        for (DiscoveredDeviceAliasBean deviceId : ((v) this.f77872l).C()) {
            if (deviceId.getDeviceId().equals(this.f78174x.getDeviceId())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean f2() {
        return this.f78173w;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f21617k.removeCallbacks(this.f78171u);
        this.f21617k.removeCallbacks(this.f78172v);
    }

    /* access modifiers changed from: protected */
    public void p2() {
        this.f21617k.removeCallbacks(this.f78171u);
    }

    /* access modifiers changed from: protected */
    public void q2() {
        if (this.f77877q != null) {
            s2();
            QsMasterResult masterResult = this.f77876p.b().getMasterResult();
            masterResult.setMasterDeviceId(this.f78174x.getDeviceId());
            masterResult.setDeviceColor(this.f78174x.getDeviceColor());
            this.f77876p.b().setMasterResult(masterResult);
            this.f77876p.b().setDeviceModel(OnboardingDeviceModel.fromModelOrDefault(this.f78174x.getDeviceModel()));
            this.f77877q.Z(this.f77876p);
            this.f77875o.q3();
            this.f77875o.r3();
            this.f77875o.h3(this.f77876p.b().getMasterResult());
        }
    }

    /* access modifiers changed from: protected */
    public Class<v> r1() {
        return v.class;
    }

    /* access modifiers changed from: protected */
    public void r2() {
        if (this.f77877q != null) {
            com.tplink.tpm5.component.quicksetup.view.fastswitch.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.fastswitch.flow.b();
            bVar.l(5, OnboardingStep.WIFI_CONNECT);
            this.f77877q.G(bVar);
        }
    }

    /* access modifiers changed from: protected */
    public void s2() {
        EnumOperationMode recommendOperationMode;
        EnumOperationMode appOnboardingMode = this.f77876p.b().getAppOnboardingMode();
        if (appOnboardingMode != EnumOperationMode.MODE_ROUTER && appOnboardingMode != EnumOperationMode.MODE_AP && (recommendOperationMode = OnboardingDeviceModel.fromModelOrDefault(U1()).getRecommendOperationMode()) != appOnboardingMode) {
            if (!h2(appOnboardingMode, recommendOperationMode)) {
                this.f78173w = true;
            }
            this.f77876p.b().setAppOnboardingMode(recommendOperationMode);
        }
    }

    /* access modifiers changed from: protected */
    public void t1() {
        ((v) this.f77872l).V(this.f77876p.b());
        this.f78174x = this.f77876p.b().getNewFap();
        String k12 = ((v) this.f77872l).k1();
        List<DiscoveredDeviceAliasBean> deviceAliasList = this.f77876p.b().getDeviceAliasList();
        for (DiscoveredDeviceAliasBean next : deviceAliasList) {
            QsNickNameBean qsNickNameBean = new QsNickNameBean();
            qsNickNameBean.setDeviceId(next.getDeviceId());
            if (g2(next)) {
                EnumDeviceNicknameType enumDeviceNicknameType = EnumDeviceNicknameType.CUSTOM;
                if (enumDeviceNicknameType.getName().equals(((v) this.f77872l).l1())) {
                    qsNickNameBean.setNickname(enumDeviceNicknameType.getName());
                    qsNickNameBean.setCustomNickname(k12);
                } else {
                    qsNickNameBean.setNickname(((v) this.f77872l).l1());
                }
            } else {
                qsNickNameBean.setNickname(EnumDeviceNicknameType.CUSTOM.getName());
                qsNickNameBean.setCustomNickname(com.tplink.tpm5.component.quicksetup.view.common.d.c(next.getMac()));
            }
            next.setNickname(qsNickNameBean);
        }
        ((v) this.f77872l).u1(this.f78174x.getDeviceId(), (QsNickNameBean) null);
        ((v) this.f77872l).B0(deviceAliasList);
        ((v) this.f77872l).y0();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        d2();
        c2();
        ((cb) this.f21616j).f80991b.setProgressText((CharSequence) getString(R.string.common_percent_format, 0));
        ((cb) this.f21616j).f80991b.setOnClickListener(new i(this));
        ((cb) this.f21616j).f80991b.performClick();
        ((cb) this.f21616j).f80991b.setClickable(false);
        if (g.q(((cb) this.f21616j).f80994e.getContext())) {
            ((cb) this.f21616j).f80994e.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((v) this.f77872l).w().j(getViewLifecycleOwner(), new c(this));
        ((v) this.f77872l).i1().j(getViewLifecycleOwner(), new d(this));
        ((v) this.f77872l).h1().j(getViewLifecycleOwner(), new e(this));
        ((v) this.f77872l).n1().j(getViewLifecycleOwner(), new f(this));
        ((v) this.f77872l).m1().j(getViewLifecycleOwner(), new g(this));
        ((v) this.f77872l).p1().j(getViewLifecycleOwner(), new h(this));
    }
}
