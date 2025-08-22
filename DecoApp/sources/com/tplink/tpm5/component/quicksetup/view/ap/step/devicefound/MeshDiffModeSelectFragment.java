package com.tplink.tpm5.component.quicksetup.view.ap.step.devicefound;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.adapter.f1;
import com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.hb;
import gk.zq;
import java.util.ArrayList;
import java.util.List;
import sb.c;

public class MeshDiffModeSelectFragment extends MeshOnboardingBaseFragment<hb, a> {

    /* renamed from: s  reason: collision with root package name */
    private static c f76747s;

    /* renamed from: r  reason: collision with root package name */
    private c f76748r;

    private void H1(EnumOperationMode enumOperationMode) {
        this.f77875o.e3(MeshDiffModeSelectFragment.class.getName());
        this.f77875o.M3(enumOperationMode);
        p.t().t3(enumOperationMode);
        S1(enumOperationMode);
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    private void I1() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).f(R.layout.sheet_onboarding_mode_tip).A(R.drawable.mp_svg_nav_info).z(false).m(R.drawable.mp_svg_cross_circle).j(R.string.talkback_close).g(new i(this)).L(getChildFragmentManager(), "OnboardingModeTipPage");
    }

    private void J1() {
        g.g(((hb) this.f21616j).f82399c).g();
        T t10 = this.f21616j;
        g.x(((hb) t10).f82401e.f22378b, ((hb) t10).f82400d);
    }

    private boolean K1() {
        List<ConfigBackupBean> f10 = this.f77875o.b0().f();
        if (f10 == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f77875o.o1()) {
            arrayList.addAll(f10);
        } else {
            for (ConfigBackupBean configBackupBean : f10) {
                if (!configBackupBean.isGenerateFromDevice()) {
                    arrayList.add(configBackupBean);
                }
            }
        }
        return !arrayList.isEmpty();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void L1(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f76747s == null) {
            f76747s = new c();
        }
        if (!f76747s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/devicefound/MeshDiffModeSelectFragment", "lambda$gotoOnboardingModeTipPage$2", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(TPModalBottomSheet tPModalBottomSheet, View view) {
        zq a10 = zq.a(view);
        String string = getString(this.f77873m.getSupportedOperationMode().contains(EnumOperationMode.MODE_MOBILE_5G) ? R.string.common_4g_5g : R.string.common_3g_4g);
        a10.f86948d.setText(getString(R.string.onboarding_optimize_cpe_mode_backup_content, string, string));
        a10.f86946b.setOnClickListener(new f(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f86948d);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(View view) {
        if (this.f76748r == null) {
            this.f76748r = new c();
        }
        if (!this.f76748r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/devicefound/MeshDiffModeSelectFragment", "lambda$initView$0", new Object[]{view}))) {
            I1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(View view) {
        if (this.f76748r == null) {
            this.f76748r = new c();
        }
        if (!this.f76748r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/devicefound/MeshDiffModeSelectFragment", "lambda$initView$1", new Object[]{view}))) {
            H1((EnumOperationMode) view.getTag());
        }
    }

    @NonNull
    public static MeshDiffModeSelectFragment P1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshDiffModeSelectFragment meshDiffModeSelectFragment = new MeshDiffModeSelectFragment();
        meshDiffModeSelectFragment.setArguments(bundle);
        return meshDiffModeSelectFragment;
    }

    private void Q1() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.G(new com.tplink.tpm5.component.quicksetup.view.ap.flow.b());
        }
    }

    private void R1() {
        com.tplink.tpm5.component.quicksetup.view.ap.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.ap.flow.b();
        bVar.n(bVar.b().indexOf(OnboardingStep.DEVICE_FOUND) + 1, OnboardingStep.BACKUP_SETTING);
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.G(bVar);
        }
    }

    private void S1(EnumOperationMode enumOperationMode) {
        this.f77876p.b().setAppOnboardingMode(enumOperationMode);
        MeshInfoBean A0 = this.f77875o.A0();
        if (A0 != null) {
            if (EnumOperationMode.MODE_ROUTER != enumOperationMode) {
                this.f77875o.c3(false);
            } else if (A0.isIspOnBoarding()) {
                this.f77875o.c3(true);
                T1(A0);
                return;
            } else {
                this.f77875o.c3(false);
                if (K1() && !A0.isVodafoneCoBrand()) {
                    R1();
                    return;
                }
            }
            Q1();
        }
    }

    private void T1(MeshInfoBean meshInfoBean) {
        OnboardingStep onboardingStep;
        OnboardingStep onboardingStep2;
        com.tplink.tpm5.component.quicksetup.view.ap.flow.c cVar = new com.tplink.tpm5.component.quicksetup.view.ap.flow.c();
        if (this.f77876p.b().getIspInfoBean() == null) {
            cVar.n(OnboardingStep.DEVICE_FOUND);
            cVar.n(OnboardingStep.INSTALL_GUIDE);
        }
        if (meshInfoBean.getDeviceVersion() >= 1) {
            cVar.n(OnboardingStep.DEVICE_SETTING);
        }
        if (meshInfoBean.getWanVersion() < 1) {
            cVar.n(OnboardingStep.WIFI_SETTING);
            if (meshInfoBean.getWirelessVersion() >= 1) {
                cVar.n(OnboardingStep.WIFI_CONNECT);
                cVar.n(OnboardingStep.WAN_DIAL_STATUS_DETECT);
            }
            if (meshInfoBean.isAvsSupport()) {
                onboardingStep2 = OnboardingStep.ALEXA_SETUP;
            } else if (!meshInfoBean.isTelephonySupport() || !meshInfoBean.isDectSupport()) {
                if (meshInfoBean.isTelephonySupport()) {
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
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: G1 */
    public hb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return hb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        OnboardingDeviceModel onboardingDeviceModel = this.f77873m;
        if (onboardingDeviceModel == null) {
            return a.d.U;
        }
        List<EnumOperationMode> supportedOperationMode = onboardingDeviceModel.getSupportedOperationMode();
        return (supportedOperationMode == null || !supportedOperationMode.contains(EnumOperationMode.MODE_DSL_MODEM)) ? (supportedOperationMode == null || (!supportedOperationMode.contains(EnumOperationMode.MODE_LTE) && !supportedOperationMode.contains(EnumOperationMode.MODE_MOBILE_5G))) ? a.d.U : a.d.f59569n4 : a.d.f59587q4;
    }

    /* access modifiers changed from: protected */
    public void g1() {
        j1(((hb) this.f21616j).f82401e.f22378b);
        if (S0()) {
            J1();
        }
        super.g1();
    }

    public boolean m() {
        sk.c.k().v(a.b.f59268c, a.C0470a.f59102d0, a.c.f59417o2);
        p1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return com.tplink.tpm5.component.quicksetup.viewmodel.common.a.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        String str;
        List<EnumOperationMode> supportedOperationMode = this.f77873m.getSupportedOperationMode();
        if (supportedOperationMode != null) {
            EnumOperationMode enumOperationMode = EnumOperationMode.MODE_MOBILE_5G;
            if (supportedOperationMode.contains(enumOperationMode) || supportedOperationMode.contains(EnumOperationMode.MODE_LTE)) {
                TPUnderlineButton tPUnderlineButton = ((hb) this.f21616j).f82399c;
                if (supportedOperationMode.contains(enumOperationMode)) {
                    str = getString(R.string.onboarding_optimize_use_as_cpe_router_and_wifi_router, getString(R.string.common_4g_5g));
                } else {
                    str = getString(R.string.onboarding_optimize_use_as_cpe_router_and_wifi_router, getString(R.string.common_3g_4g));
                }
                tPUnderlineButton.setText(str);
                ((hb) this.f21616j).f82399c.setVisibility(0);
                ((hb) this.f21616j).f82399c.setOnClickListener(new g(this));
                f1 f1Var = new f1(this.f77873m);
                f1Var.g(new h(this));
                ((hb) this.f21616j).f82398b.setAdapter(f1Var);
            }
        }
        ((hb) this.f21616j).f82399c.setVisibility(8);
        f1 f1Var2 = new f1(this.f77873m);
        f1Var2.g(new h(this));
        ((hb) this.f21616j).f82398b.setAdapter(f1Var2);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
