package com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.tip;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.flow.c;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.re.step.installguide.MeshReOnboardingInstallGuideFragment;
import com.tplink.tpm5.component.quicksetup.view.re.step.installguide.tip.MeshReOnboardingWifiInterferFragment;
import gk.gr;

public class PlacementGuideContainerFragment extends BaseMvvmModalSheet<gr> {

    /* renamed from: b2  reason: collision with root package name */
    public static final String f76908b2 = "device_placement_guide";
    private b<MeshOnboardingCriteria> V1;

    class a implements d<MeshOnboardingCriteria> {
        a() {
        }

        public void G(c<MeshOnboardingCriteria> cVar) {
        }

        public void Z(b<MeshOnboardingCriteria> bVar) {
        }

        public void d() {
            PlacementGuideContainerFragment.this.dismiss();
        }

        public void e() {
        }

        public void g(Fragment fragment, String str) {
            new MeshReOnboardingWifiInterferFragment().show(PlacementGuideContainerFragment.this.getChildFragmentManager(), MeshReOnboardingWifiInterferFragment.class.getSimpleName());
        }

        public void l() {
            PlacementGuideContainerFragment.this.dismiss();
        }

        public void s() {
            PlacementGuideContainerFragment.this.dismiss();
        }

        public void t() {
            PlacementGuideContainerFragment.this.dismiss();
        }
    }

    private void t3() {
        MeshReOnboardingInstallGuideFragment u12 = (getArguments() == null || !getArguments().getBoolean(f76908b2, false)) ? MeshReOnboardingInstallGuideFragment.u1(this.V1, true) : MeshReOnboardingInstallGuideFragment.v1(true, this.V1);
        getChildFragmentManager().u().C(R.id.fragment_container, u12).r();
        u12.k0(new a());
    }

    @NonNull
    public static PlacementGuideContainerFragment u3(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        PlacementGuideContainerFragment placementGuideContainerFragment = new PlacementGuideContainerFragment();
        placementGuideContainerFragment.setArguments(bundle);
        return placementGuideContainerFragment;
    }

    @NonNull
    public static PlacementGuideContainerFragment v3(String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f76908b2, true);
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, new b(new MeshOnboardingCriteria(OnboardingDeviceModel.fromCloudModelOrDefault(str)), (OnboardingStep) null));
        PlacementGuideContainerFragment placementGuideContainerFragment = new PlacementGuideContainerFragment();
        placementGuideContainerFragment.setArguments(bundle);
        return placementGuideContainerFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        X1(false);
        S1(Integer.valueOf(R.layout.sheet_placement_guide));
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        MeshReOnboardingInstallGuideFragment meshReOnboardingInstallGuideFragment = (MeshReOnboardingInstallGuideFragment) getChildFragmentManager().s0(MeshReOnboardingInstallGuideFragment.class.getSimpleName());
        if (meshReOnboardingInstallGuideFragment == null) {
            return true;
        }
        meshReOnboardingInstallGuideFragment.m();
        return true;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = com.tplink.tpm5.component.onboarding.content.b.e(getArguments(), MeshOnboardingCriteria.class);
        t3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: s3 */
    public gr G2(@NonNull View view, @Nullable Bundle bundle) {
        return gr.a(view);
    }
}
