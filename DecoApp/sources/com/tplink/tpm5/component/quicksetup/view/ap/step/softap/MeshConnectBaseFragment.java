package com.tplink.tpm5.component.quicksetup.view.ap.step.softap;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.bean.OnBoardingAnalysisBean;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.ComponentExtraInfoBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsNegotiationResult;
import com.tplink.tpm5.component.quicksetup.view.ap.flow.c;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingNetBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.hd;
import java.math.BigDecimal;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.libpag.PAGView;

public abstract class MeshConnectBaseFragment extends MeshOnboardingNetBaseFragment<hd, com.tplink.tpm5.component.quicksetup.viewmodel.common.a> {

    /* renamed from: u  reason: collision with root package name */
    private static final String f77163u = "pag/onboarding/softap/mesh_onboarding_look_for_deco.pag";

    /* renamed from: v  reason: collision with root package name */
    private static final String f77164v = "pag/onboarding/softap/mesh_onboarding_found_deco.pag";

    /* renamed from: w  reason: collision with root package name */
    private static final long f77165w = 2500;

    /* renamed from: t  reason: collision with root package name */
    private MeshInfoBean f77166t;

    class a implements PAGView.PAGViewListener {
        a() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
        }

        public void onAnimationRepeat(PAGView pAGView) {
            ((hd) MeshConnectBaseFragment.this.f21616j).f82410g.removeListener(this);
            MeshConnectBaseFragment.this.k3(MeshConnectBaseFragment.f77164v, 1);
            MeshConnectBaseFragment.this.p3();
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    class b implements PAGView.PAGViewListener {
        b() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
            ((hd) MeshConnectBaseFragment.this.f21616j).f82410g.removeListener(this);
            ((hd) MeshConnectBaseFragment.this.f21616j).f82410g.freeCache();
            ((hd) MeshConnectBaseFragment.this.f21616j).f82410g.stop();
            MeshConnectBaseFragment.this.b3();
        }

        public void onAnimationRepeat(PAGView pAGView) {
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    private void a3() {
        OnboardingStep onboardingStep;
        OnboardingStep onboardingStep2;
        c cVar = new c();
        if (this.f77876p.b().getIspInfoBean() == null) {
            cVar.n(OnboardingStep.DEVICE_FOUND);
            cVar.n(OnboardingStep.INSTALL_GUIDE);
        }
        if (this.f77166t.getDeviceVersion() >= 1) {
            cVar.n(OnboardingStep.DEVICE_SETTING);
        }
        if (this.f77166t.getWanVersion() < 1) {
            cVar.n(OnboardingStep.WIFI_SETTING);
            if (this.f77166t.getWirelessVersion() >= 1) {
                cVar.n(OnboardingStep.WIFI_CONNECT);
                cVar.n(OnboardingStep.WAN_DIAL_STATUS_DETECT);
            }
            if (this.f77166t.isAvsSupport()) {
                onboardingStep2 = OnboardingStep.ALEXA_SETUP;
            } else if (!this.f77166t.isTelephonySupport() || !this.f77166t.isDectSupport()) {
                if (this.f77166t.isTelephonySupport()) {
                    onboardingStep2 = OnboardingStep.TELEPHONY_SETUP;
                }
                onboardingStep = OnboardingStep.SUCCESSFUL_SETUP;
            } else {
                cVar.n(OnboardingStep.TELEPHONY_SETUP);
                onboardingStep2 = OnboardingStep.DECT_SETUP;
            }
            cVar.n(onboardingStep2);
            onboardingStep = OnboardingStep.SUCCESSFUL_SETUP;
        } else {
            onboardingStep = OnboardingStep.INTERNET_DETECT;
        }
        cVar.n(onboardingStep);
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.G(cVar);
        }
        Z2();
    }

    private void d3() {
        if (this.f77875o.M1()) {
            this.f77875o.Z0();
            return;
        }
        this.f77875o.V();
        c3(com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75237j);
    }

    /* access modifiers changed from: private */
    public void e3(k<QsNegotiationResult> kVar) {
        if (kVar != null) {
            if (!kVar.j() || kVar.c() == null) {
                d3();
            } else if (kVar.c().getComponentVersion(EnumComponent.QUICK_SETUP) < 1) {
                n3();
            } else {
                j3(kVar.c());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3() {
        ((hd) this.f21616j).f82408e.setText(R.string.quicksetup_search_device_connect_aria);
    }

    private void l3() {
        ((hd) this.f21616j).f82410g.addListener(new b());
    }

    private void n3() {
        this.f77875o.V();
        A1(new MeshTemplateErrorPageFragment.a().x(String.format(getString(R.string.quicksetup_no_support_m3m4_title), new Object[]{this.f77873m.getModelDisplay()})).e(String.format(getString(R.string.quicksetup_no_support_m3m4_device), new Object[]{this.f77873m.getModelDisplay(), this.f77873m.getModelDisplay()})).z(getString(R.string.common_try_again), new f(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new g(this)).a());
    }

    /* access modifiers changed from: private */
    public void p3() {
        ((hd) this.f21616j).f82409f.setVisibility(8);
        ((hd) this.f21616j).f82408e.setText(R.string.quicksetup_no_bluetooth_found_m5);
        this.f21617k.postDelayed(new h(this), f77165w);
    }

    /* access modifiers changed from: protected */
    /* renamed from: X2 */
    public hd q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return hd.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void Y2() {
        this.f77875o.T();
    }

    /* access modifiers changed from: protected */
    public void Z2() {
        m3();
        l3();
    }

    /* access modifiers changed from: protected */
    public void b3() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
        this.f77875o.d3(true);
    }

    /* access modifiers changed from: protected */
    public abstract void c3(String str);

    /* access modifiers changed from: protected */
    public void f3() {
        g.g(((hd) this.f21616j).f82408e).t();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        if (S0()) {
            f3();
            this.f77875o.n3(System.currentTimeMillis());
        }
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
        }
    }

    /* access modifiers changed from: protected */
    public void j3(QsNegotiationResult qsNegotiationResult) {
        MeshInfoBean A0 = this.f77875o.A0();
        this.f77166t = A0;
        A0.setNegotiationResult(qsNegotiationResult);
        t0 t0Var = this.f77875o;
        EnumOperationMode enumOperationMode = EnumOperationMode.MODE_ROUTER;
        t0Var.K3(enumOperationMode, qsNegotiationResult);
        if (this.f77166t.getOnBoardingVersion() >= 2) {
            this.f77875o.u3();
        }
        ComponentExtraInfoBean extraInfoBean = this.f77166t.getExtraInfoBean();
        if (extraInfoBean == null || TextUtils.isEmpty(extraInfoBean.getDeviceModel())) {
            d3();
            return;
        }
        this.f77166t.setDetectDeviceModel(OnboardingDeviceModel.fromModelOrDefault(extraInfoBean.getDeviceModel()));
        if (this.f77166t.isDefaultApModeSetup()) {
            this.f77166t.setDetectDeviceOnBoardingMode(EnumOperationMode.MODE_AP);
        } else {
            this.f77166t.setDetectDeviceOnBoardingMode(enumOperationMode);
        }
        if (this.f77877q != null) {
            this.f77876p.b().setMeshInfoBean(this.f77166t);
            this.f77876p.b().setDeviceModel(this.f77166t.getDetectDeviceModel());
            this.f77876p.b().setAppOnboardingMode(this.f77166t.getDetectDeviceOnBoardingMode());
            this.f77877q.Z(this.f77876p);
        }
        if (this.f77875o.A1() || this.f77166t.isIspOnBoarding()) {
            this.f77875o.c3(this.f77166t.isIspOnBoarding());
            if (this.f77166t.isIspOnBoarding()) {
                a3();
                return;
            }
        }
        o3();
        Z2();
    }

    /* access modifiers changed from: protected */
    public void k3(String str, int i10) {
        if (getContext() != null) {
            ((hd) this.f21616j).f82410g.setComposition(ExtensionsKt.R(getContext(), str));
            ((hd) this.f21616j).f82410g.setRepeatCount(i10);
            g7.b bVar = this.f21617k;
            PAGView pAGView = ((hd) this.f21616j).f82410g;
            Objects.requireNonNull(pAGView);
            bVar.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
        }
    }

    /* access modifiers changed from: protected */
    public void m3() {
        if (BigDecimal.valueOf((double) ((hd) this.f21616j).f82410g.getAnimationScale(getContext())).compareTo(BigDecimal.ZERO) == 0) {
            k3(f77164v, 1);
            p3();
            return;
        }
        ((hd) this.f21616j).f82410g.addListener(new a());
    }

    /* access modifiers changed from: protected */
    public void o3() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.G(this.f77876p.b().isEasyMeshAgentSetup() ? new com.tplink.tpm5.component.quicksetup.view.easymesh.flow.b() : new com.tplink.tpm5.component.quicksetup.view.ap.flow.b());
        }
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return com.tplink.tpm5.component.quicksetup.viewmodel.common.a.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        String str;
        t0 t0Var;
        this.f77875o.J2();
        if (this.f77876p.b().isSwitchBle()) {
            this.f77875o.P2();
            t0Var = this.f77875o;
            str = OnBoardingAnalysisBean.APEntry.BLUETOOTH;
        } else {
            this.f77875o.r3();
            t0Var = this.f77875o;
            str = "auto";
        }
        t0Var.L2(str);
    }

    /* access modifiers changed from: protected */
    public void u1() {
        TPTextView tPTextView;
        j1(((hd) this.f21616j).f82415l.f22378b);
        ((hd) this.f21616j).f82415l.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((hd) this.f21616j).f82415l.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        boolean u12 = this.f77875o.u1();
        int i10 = R.string.onboarding_optimize_connect_to_deco_tip;
        if (u12) {
            tPTextView = ((hd) this.f21616j).f82408e;
        } else {
            tPTextView = ((hd) this.f21616j).f82408e;
            if (TextUtils.isEmpty(this.f77876p.b().getPreScanAddress())) {
                i10 = R.string.quicksetup_add_new_device_looking_for_m5;
            }
        }
        tPTextView.setText(i10);
        if (this.f77875o.M1()) {
            ((hd) this.f21616j).f82409f.setVisibility(0);
        } else {
            ((hd) this.f21616j).f82409f.setVisibility(8);
        }
        k3(f77163u, 0);
        Y2();
        T t10 = this.f21616j;
        g.x(((hd) t10).f82415l.f22378b, ((hd) t10).f82408e);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        this.f77875o.p0().j(getViewLifecycleOwner(), new i(this));
        this.f77875o.i0().j(getViewLifecycleOwner(), new j(this));
    }
}
