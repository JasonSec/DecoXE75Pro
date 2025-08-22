package com.tplink.tpm5.component.quicksetup.view.easymesh.step.installguide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.easymesh.flow.b;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.o;
import gk.o9;
import sb.c;
import sb.d;

public class EasyMeshAgentGuideFragment extends MeshOnboardingBaseFragment<o9, o> {

    /* renamed from: s  reason: collision with root package name */
    private static final int f78087s = 4;

    /* renamed from: r  reason: collision with root package name */
    private c f78088r;

    private void F1(boolean z10) {
        if (this.f77877q != null) {
            b bVar = new b();
            if (!z10) {
                bVar.n(4, OnboardingStep.EASY_MESH_CONTROLLER_PREPARE_WPS);
            }
            if (this.f77876p.b().getMeshInfoBean().isEnableAutoUpdate()) {
                bVar.n(4, OnboardingStep.EASY_MESH_AGENT_CONFIG);
            }
            this.f77877q.G(bVar);
            this.f77877q.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f78088r == null) {
            this.f78088r = new c();
        }
        if (!this.f78088r.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/installguide/EasyMeshAgentGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            ((o) this.f77872l).z();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(Boolean bool) {
        ((o9) this.f21616j).f84157i.O();
        F1(Boolean.TRUE.equals(bool));
    }

    @NonNull
    public static EasyMeshAgentGuideFragment I1(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshAgentGuideFragment easyMeshAgentGuideFragment = new EasyMeshAgentGuideFragment();
        easyMeshAgentGuideFragment.setArguments(bundle);
        return easyMeshAgentGuideFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: E1 */
    public o9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return o9.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return a.d.C1;
    }

    /* access modifiers changed from: protected */
    public Class<o> r1() {
        return o.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f77875o.r3();
        this.f77875o.S();
        this.f77875o.Y2(true);
        ((o) this.f77872l).T(this.f77875o.U0());
        ((o) this.f77872l).D(this.f77875o.B0());
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((o9) this.f21616j).f84158j.f22378b);
        ((o9) this.f21616j).f84158j.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((o9) this.f21616j).f84158j.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        String displayDeviceModel = OnboardingDeviceModel.getDisplayDeviceModel(this.f77876p.b().getRealDeviceModel());
        ((o9) this.f21616j).f84155g.setText(getString(R.string.quicksetup_no_support_m3m4_title, displayDeviceModel));
        ((o9) this.f21616j).f84150b.setImageResource(this.f77873m.getCategoryImageResource(this.f77876p.b().getMeshInfoBean().getExtraInfoBean().getDeviceColor()));
        ((o9) this.f21616j).f84151c.setImageResource(this.f77873m.getDeviceLedColorSolidBlueResource(this.f77876p.b().getMeshInfoBean().getExtraInfoBean().getDeviceColor()));
        ((o9) this.f21616j).f84152d.setText(displayDeviceModel);
        ((o9) this.f21616j).f84153e.setText(getString(R.string.common_deco_ssid_format, this.f77875o.U0()));
        ((o9) this.f21616j).f84157i.setOnClickListener(new b(this));
        g.g(((o9) this.f21616j).f84155g).t();
        T t10 = this.f21616j;
        g.x(((o9) t10).f84158j.f22378b, ((o9) t10).f84155g);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((o) this.f77872l).y().j(this, new a(this));
    }
}
