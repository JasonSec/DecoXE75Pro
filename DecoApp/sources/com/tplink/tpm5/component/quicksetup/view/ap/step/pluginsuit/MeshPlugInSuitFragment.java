package com.tplink.tpm5.component.quicksetup.view.ap.step.pluginsuit;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.tip.PlacementGuideContainerFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.sb;
import java.util.List;
import sb.c;
import sb.d;

public class MeshPlugInSuitFragment extends MeshOnboardingBaseFragment<sb, a> {

    /* renamed from: u  reason: collision with root package name */
    private static final String f77140u = "is_ap_onboarding";

    /* renamed from: r  reason: collision with root package name */
    private int f77141r = -1;

    /* renamed from: s  reason: collision with root package name */
    private boolean f77142s;

    /* renamed from: t  reason: collision with root package name */
    private c f77143t;

    private void F1() {
        int i10 = this.f77141r + 1;
        this.f77141r = i10;
        if (i10 == 0 && !this.f77142s && J1()) {
            this.f77141r++;
        }
        if (this.f77141r == 1 && this.f77142s && this.f77873m.isOutdoor()) {
            this.f77141r++;
        }
        if (this.f77141r > 2) {
            this.f77141r = 2;
        }
        K1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f77143t == null) {
            this.f77143t = new c();
        }
        if (!this.f77143t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/pluginsuit/MeshPlugInSuitFragment", "lambda$initView$0", new Object[]{view}))) {
            PlacementGuideContainerFragment.u3(this.f77876p).show(getChildFragmentManager(), PlacementGuideContainerFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        if (this.f77143t == null) {
            this.f77143t = new c();
        }
        if (!this.f77143t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/pluginsuit/MeshPlugInSuitFragment", "lambda$initView$1", new Object[]{view}))) {
            F1();
        }
    }

    @NonNull
    public static MeshPlugInSuitFragment I1(b<MeshOnboardingCriteria> bVar, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_ap_onboarding", z10);
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshPlugInSuitFragment meshPlugInSuitFragment = new MeshPlugInSuitFragment();
        meshPlugInSuitFragment.setArguments(bundle);
        return meshPlugInSuitFragment;
    }

    private boolean J1() {
        List<DiscoveredDeviceAliasBean> deviceAliasList = this.f77876p.b().getDeviceAliasList();
        if (deviceAliasList == null) {
            return false;
        }
        for (DiscoveredDeviceAliasBean deviceModel : deviceAliasList) {
            OnboardingDeviceModel fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(deviceModel.getDeviceModel());
            if (fromModelOrDefault != null && fromModelOrDefault.isOutdoor()) {
                return true;
            }
        }
        return false;
    }

    private void K1() {
        int i10 = this.f77141r;
        if (i10 == -1) {
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.s();
                F1();
            }
        } else if (i10 == 0) {
            L1();
        } else if (i10 != 1) {
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar2 = this.f77877q;
            if (dVar2 != null) {
                dVar2.l();
            }
        } else {
            M1();
        }
    }

    private void L1() {
        ((sb) this.f21616j).f85263k.setText(this.f77873m.isOutdoor() ? R.string.onboarding_plug_in_the_indoor_decos_title : R.string.onboarding_plug_in_the_other_indoor_decos_title);
        ((sb) this.f21616j).f85256d.setText(this.f77873m.isOutdoor() ? R.string.onboarding_plug_in_the_indoor_decos_tip : R.string.onboarding_plug_in_the_other_indoor_decos_tip);
        ((sb) this.f21616j).f85255c.setImageResource(R.mipmap.ill_onboarding_replug_indoor);
        ((sb) this.f21616j).f85259g.setVisibility(0);
        ((sb) this.f21616j).f85258f.setVisibility(8);
        ((sb) this.f21616j).f85254b.setText(R.string.common_next);
        g.b(((sb) this.f21616j).f85263k);
    }

    private void M1() {
        ((sb) this.f21616j).f85263k.setText(R.string.onboarding_plug_in_and_mount_the_outdoor_deco_title);
        ((sb) this.f21616j).f85256d.setText(R.string.onboarding_plug_in_and_mount_the_outdoor_deco_tip);
        ((sb) this.f21616j).f85255c.setImageResource(R.mipmap.ill_onboarding_outdoor_mount_guide);
        ((sb) this.f21616j).f85259g.setVisibility(8);
        ((sb) this.f21616j).f85258f.setVisibility(0);
        ((sb) this.f21616j).f85260h.setText(R.string.sub_page_iot_detail_connect_type_wired);
        ((sb) this.f21616j).f85261i.setText(R.string.m6_automation_add_new_task_trigger_complete_or);
        ((sb) this.f21616j).f85262j.setText(R.string.onboarding_plug_in_outdoor_close_to);
        ((sb) this.f21616j).f85254b.setText(R.string.tss_mount_guide);
        g.b(((sb) this.f21616j).f85263k);
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public sb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return sb.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        int i10 = this.f77141r - 1;
        this.f77141r = i10;
        if (i10 == 1 && this.f77142s && this.f77873m.isOutdoor()) {
            this.f77141r--;
        }
        if (this.f77141r == 0 && !this.f77142s && J1()) {
            this.f77141r--;
        }
        if (this.f77141r < -1) {
            this.f77141r = -1;
        }
        K1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (getArguments() != null && getArguments().containsKey("is_ap_onboarding")) {
            this.f77142s = getArguments().getBoolean("is_ap_onboarding", true);
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((sb) this.f21616j).f85264l.f22378b);
        ((sb) this.f21616j).f85264l.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((sb) this.f21616j).f85264l.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((sb) this.f21616j).f85256d.setVisibility(0);
        ((sb) this.f21616j).f85258f.setVisibility(8);
        ((sb) this.f21616j).f85257e.setVisibility(8);
        ((sb) this.f21616j).f85259g.setOnClickListener(new a(this));
        ((sb) this.f21616j).f85254b.setOnClickListener(new b(this));
        F1();
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
