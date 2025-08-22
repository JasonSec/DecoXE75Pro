package com.tplink.apps.feature.smart.onboarding.view.step.userguide.lightstrip;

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
import y8.t1;

public class IoTSmartLightStripeTapoUserGuideFragment extends IoTBaseFragment<t1, IoTOnboardingFlowBaseViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private t1 f41679n;

    /* renamed from: o  reason: collision with root package name */
    private c f41680o;

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(View view) {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (this.f41680o == null) {
            this.f41680o = new c();
        }
        if (!this.f41680o.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/userguide/lightstrip/IoTSmartLightStripeTapoUserGuideFragment", "lambda$initView$0", new Object[]{view})) && (eVar = this.f41095m) != null) {
            eVar.l();
        }
    }

    public static IoTSmartLightStripeTapoUserGuideFragment z1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTSmartLightStripeTapoUserGuideFragment ioTSmartLightStripeTapoUserGuideFragment = new IoTSmartLightStripeTapoUserGuideFragment();
        ioTSmartLightStripeTapoUserGuideFragment.setArguments(bundle);
        return ioTSmartLightStripeTapoUserGuideFragment;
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
        ((t1) this.f28066b).f53243e.setTitle(c.i.mp_iot_light_strip_control_button_explanation_title);
        ((t1) this.f28066b).f53241c.setVisibility(0);
        ((t1) this.f28066b).f53241c.setOnClickListener(new a(this));
        ((t1) this.f28066b).f53247i.setText(getString(c.i.mp_iot_light_strip_onboarding_guide3, 5));
        ((t1) this.f28066b).f53248j.setText(getString(c.i.mp_iot_light_strip_onboarding_guide4, 10));
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }

    /* access modifiers changed from: protected */
    /* renamed from: x1 */
    public t1 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        t1 d10 = t1.d(layoutInflater, viewGroup, false);
        this.f41679n = d10;
        j1(d10.f53243e);
        return this.f41679n;
    }
}
