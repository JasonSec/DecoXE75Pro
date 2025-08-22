package com.tplink.apps.feature.smart.onboarding.view.step.placementguide.lightstrip;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTOnboardingFlowBaseViewModel;
import sb.c;
import sb.d;
import y8.s1;

public class IoTSmartLightStripeTapoPlacementGuideFragment extends IoTBaseFragment<s1, IoTOnboardingFlowBaseViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private s1 f41444n;

    /* renamed from: o  reason: collision with root package name */
    private c f41445o;

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41445o == null) {
            this.f41445o = new c();
        }
        if (!this.f41445o.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/placementguide/lightstrip/IoTSmartLightStripeTapoPlacementGuideFragment", "lambda$initView$0", new Object[]{view})) && (eVar = this.f41095m) != null) {
            eVar.l();
        }
    }

    public static IoTSmartLightStripeTapoPlacementGuideFragment z1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTSmartLightStripeTapoPlacementGuideFragment ioTSmartLightStripeTapoPlacementGuideFragment = new IoTSmartLightStripeTapoPlacementGuideFragment();
        ioTSmartLightStripeTapoPlacementGuideFragment.setArguments(bundle);
        return ioTSmartLightStripeTapoPlacementGuideFragment;
    }

    /* access modifiers changed from: protected */
    public Class<IoTOnboardingFlowBaseViewModel> p1() {
        return IoTOnboardingFlowBaseViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }

    /* access modifiers changed from: protected */
    public void r1() {
        ((s1) this.f28066b).f53218d.setTitle(c.i.mp_iot_smart_iot_placement_guide);
        ((s1) this.f28066b).f53217c.setVisibility(0);
        ((s1) this.f28066b).f53217c.setOnClickListener(new c(this));
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }

    /* access modifiers changed from: protected */
    /* renamed from: x1 */
    public s1 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        s1 d10 = s1.d(layoutInflater, viewGroup, false);
        this.f41444n = d10;
        j1(d10.f53218d);
        return this.f41444n;
    }
}
