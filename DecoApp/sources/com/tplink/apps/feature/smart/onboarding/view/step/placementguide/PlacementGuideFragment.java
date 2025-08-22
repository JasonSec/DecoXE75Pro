package com.tplink.apps.feature.smart.onboarding.view.step.placementguide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import com.tplink.apps.architecture.f;
import com.tplink.apps.design.view.flow.a;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTOnboardingFlowBaseViewModel;
import y8.b;

public class PlacementGuideFragment extends IoTBaseFragment<b, IoTOnboardingFlowBaseViewModel> implements e<IoTOnboardingCriteria, OnboardingStep> {

    /* renamed from: o  reason: collision with root package name */
    private static final String f41427o = "is_from_onboarding";

    /* renamed from: n  reason: collision with root package name */
    private boolean f41428n = false;

    public static PlacementGuideFragment x1(c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        return y1(cVar, true);
    }

    public static PlacementGuideFragment y1(c<IoTOnboardingCriteria, OnboardingStep> cVar, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f41427o, z10);
        com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
        PlacementGuideFragment placementGuideFragment = new PlacementGuideFragment();
        placementGuideFragment.setArguments(bundle);
        return placementGuideFragment;
    }

    public void V(c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.V(cVar);
        }
    }

    public void d() {
    }

    public void e() {
        if (getChildFragmentManager().B0() > 0) {
            getChildFragmentManager().r1();
        }
    }

    public void g(Fragment fragment, String str) {
        f0 u10 = getChildFragmentManager().u();
        FragmentManager childFragmentManager = getChildFragmentManager();
        int i10 = c.d.content;
        Fragment r02 = childFragmentManager.r0(i10);
        if (r02 != null && r02.isAdded() && r02.isVisible()) {
            u10.y(r02);
        }
        (fragment.isAdded() ? u10.T(fragment) : u10.g(i10, fragment, str).o(str)).r();
    }

    public void l() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.l();
        }
    }

    public boolean m() {
        return f.a(this);
    }

    public void m0(a<IoTOnboardingCriteria, OnboardingStep> aVar) {
    }

    /* access modifiers changed from: protected */
    public Class<IoTOnboardingFlowBaseViewModel> p1() {
        return IoTOnboardingFlowBaseViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        if (getArguments() != null && getArguments().containsKey(f41427o)) {
            this.f41428n = getArguments().getBoolean(f41427o, false);
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        Class cls;
        SmartPlacementGuidePlugFragment smartPlacementGuidePlugFragment;
        if (AddDeviceType.ADD_DEVICE_TAPO_SMART_POWER_STRIP_BLE.equals(this.f41094l.b().getDeviceModel().getAddDeviceType())) {
            cls = SmartPlacementGuidePlugFragment.class;
            smartPlacementGuidePlugFragment = SmartPlacementGuidePlugFragment.A1(this.f41094l.b().getDeviceModel().getTypeName());
        } else {
            PlacementGuidePagerFragment y12 = PlacementGuidePagerFragment.y1(this.f41094l, this.f41428n);
            y12.F(this);
            cls = PlacementGuidePagerFragment.class;
            smartPlacementGuidePlugFragment = y12;
        }
        g(smartPlacementGuidePlugFragment, cls.getSimpleName());
    }

    public void s() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.t();
        }
    }

    public void t() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.t();
        }
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }

    /* access modifiers changed from: protected */
    /* renamed from: w1 */
    public b q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return b.d(layoutInflater, viewGroup, false);
    }
}
