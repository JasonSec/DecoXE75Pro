package com.tplink.tpm5.component.quicksetup.view.ap.step.devicefound;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.ap.flow.b;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.ya;
import java.util.ArrayList;
import java.util.List;
import sb.c;

public class MeshDeviceFoundFragment extends MeshOnboardingBaseFragment<ya, a> {

    /* renamed from: r  reason: collision with root package name */
    private c f76746r;

    private void H1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshDiffModeSelectFragment.P1(this.f77876p), MeshDiffModeSelectFragment.class.getName());
        }
    }

    private void I1() {
        this.f77875o.s3();
        this.f77875o.e3(MeshDeviceFoundFragment.class.getName());
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    private void J1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshPoeSwitchSelectFragment.K1(this.f77876p), MeshPoeSwitchSelectFragment.class.getName());
        }
    }

    private void K1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshUnplugOutdoorSuitFragment.L1(this.f77876p), MeshUnplugOutdoorSuitFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public void L1(List<ConfigBackupBean> list) {
        ((ya) this.f21616j).f86653l.setEnabled(list != null);
        if (!this.f77876p.b().isDefaultApModeSetup() && !this.f77875o.A0().isIspOnBoarding() && !this.f77875o.A0().isVodafoneCoBrand() && P1() && O1(list)) {
            b bVar = new b();
            bVar.n(bVar.b().indexOf(OnboardingStep.DEVICE_FOUND) + 1, OnboardingStep.BACKUP_SETTING);
            this.f77877q.G(bVar);
        }
    }

    private void M1() {
        if (!this.f77876p.b().isDefaultApModeSetup()) {
            if (this.f77873m.isSupportPoESwitch()) {
                J1();
                return;
            } else if (this.f77873m.getSupportedOperationMode() != null) {
                H1();
                return;
            }
        }
        I1();
    }

    private void N1() {
        g.g(((ya) this.f21616j).f86643b).r(new b(this));
        T t10 = this.f21616j;
        g.x(((ya) t10).f86655n.f22378b, ((ya) t10).f86649h);
    }

    private boolean O1(List<ConfigBackupBean> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f77875o.o1()) {
            arrayList.addAll(list);
        } else {
            for (ConfigBackupBean next : list) {
                if (!next.isGenerateFromDevice()) {
                    arrayList.add(next);
                }
            }
        }
        return !arrayList.isEmpty();
    }

    private boolean P1() {
        return this.f77875o.o1() || this.f77873m.getSupportedOperationMode() == null || this.f77873m.getRecommendOperationMode() == EnumOperationMode.MODE_ROUTER;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Q1() {
        if (!this.f77875o.M1()) {
            return (String) ((ya) this.f21616j).f86646e.getText();
        }
        return g.s((String) ((ya) this.f21616j).f86646e.getText(), (String) ((ya) this.f21616j).f86647f.getText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(View view) {
        if (this.f76746r == null) {
            this.f76746r = new c();
        }
        if (!this.f76746r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/devicefound/MeshDeviceFoundFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.f77873m.isOutdoor()) {
                K1();
            } else {
                M1();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.f76746r == null) {
            this.f76746r = new c();
        }
        if (!this.f76746r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/devicefound/MeshDeviceFoundFragment", "lambda$initView$1", new Object[]{view}))) {
            M1();
        }
    }

    @NonNull
    public static MeshDeviceFoundFragment T1(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshDeviceFoundFragment meshDeviceFoundFragment = new MeshDeviceFoundFragment();
        meshDeviceFoundFragment.setArguments(bundle);
        return meshDeviceFoundFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: G1 */
    public ya q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ya.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        j1(((ya) this.f21616j).f86655n.f22378b);
        if (S0()) {
            N1();
        }
        super.g1();
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return a.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        View.OnClickListener onClickListener;
        Button button;
        ((ya) this.f21616j).f86655n.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((ya) this.f21616j).f86655n.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        if (this.f77873m.isIndoorOutdoorSuit()) {
            OnboardingDeviceModel onboardingDeviceModel = this.f77873m;
            if (onboardingDeviceModel.isOutdoor()) {
                onboardingDeviceModel = this.f77873m.getIndoorModel();
            }
            ((ya) this.f21616j).f86649h.setText(getString(R.string.onboarding_optimize_indoor_outdoor_suit_found, onboardingDeviceModel.getFullModelDisplay()));
            ((ya) this.f21616j).f86648g.setText(R.string.onboarding_optimize_indoor_outdoor_suit_tips);
            ((ya) this.f21616j).f86644c.setImageResource(R.drawable.svg_indoor_outdoor_suit);
            ((ya) this.f21616j).f86645d.setVisibility(8);
            ((ya) this.f21616j).f86646e.setText(getString(R.string.onboarding_optimize_indoor_outdoor_suit_tip, onboardingDeviceModel.getFullModelDisplay()));
            ((ya) this.f21616j).f86653l.setText(R.string.onboarding_optimize_setup_indoor_outdoor_suit);
            button = ((ya) this.f21616j).f86653l;
            onClickListener = new d(this);
        } else {
            String displayDeviceModel = OnboardingDeviceModel.getDisplayDeviceModel(this.f77876p.b().getRealDeviceModel());
            ((ya) this.f21616j).f86649h.setText(getString(R.string.quicksetup_no_support_m3m4_title, displayDeviceModel));
            ((ya) this.f21616j).f86644c.setImageResource(this.f77873m.getDeviceLargeImageResource(this.f77876p.b().getMeshInfoBean().getExtraInfoBean().getDeviceColor()));
            ((ya) this.f21616j).f86645d.setImageResource(this.f77873m.getDeviceLedColorSolidBlueResource(this.f77876p.b().getMeshInfoBean().getExtraInfoBean().getDeviceColor()));
            ((ya) this.f21616j).f86646e.setText(displayDeviceModel);
            ((ya) this.f21616j).f86653l.setText(R.string.onboarding_optimize_setup_the_deco);
            button = ((ya) this.f21616j).f86653l;
            onClickListener = new e(this);
        }
        button.setOnClickListener(onClickListener);
        if (this.f77875o.M1()) {
            ((ya) this.f21616j).f86647f.setText(getString(R.string.common_deco_ssid_format, this.f77875o.U0()));
        } else {
            ((ya) this.f21616j).f86647f.setVisibility(4);
            if (this.f77875o.m1()) {
                ((ya) this.f21616j).f86648g.setVisibility(8);
                ((ya) this.f21616j).f86651j.setVisibility(0);
                ((ya) this.f21616j).f86652k.setVisibility(0);
            }
        }
        if (MeshPoeSwitchSelectFragment.class.getName().equals(this.f77875o.t0()) || MeshApModeSelectFragment.class.getName().equals(this.f77875o.t0())) {
            J1();
            return;
        }
        if (MeshDiffModeSelectFragment.class.getName().equals(this.f77875o.t0())) {
            H1();
        }
        this.f77875o.e3((String) null);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        this.f77875o.b0().j(getViewLifecycleOwner(), new c(this));
    }
}
