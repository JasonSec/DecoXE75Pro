package com.tplink.tpm5.component.quicksetup.view.re.flow;

import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import java.util.ArrayList;
import java.util.List;

public class b extends a {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f78204b;

    public b() {
        ArrayList arrayList = new ArrayList();
        this.f78204b = arrayList;
        arrayList.add(OnboardingStep.RE_DEVICE_PLACE_SUITABLE_SPOT);
        arrayList.add(OnboardingStep.RE_DEVICE_INSTALL_GUIDE);
        arrayList.add(OnboardingStep.RE_DEVICE_DISCOVER);
        arrayList.add(OnboardingStep.RE_DEVICE_COMMUNICATION);
        arrayList.add(OnboardingStep.RE_DEVICE_ALIAS_SETTING);
        arrayList.add(OnboardingStep.RE_DEVICE_SUCCESSFUL);
    }

    public List<OnboardingStep> b() {
        return this.f78204b;
    }

    public void m(int i10, OnboardingStep onboardingStep) {
        this.f78204b.add(i10, onboardingStep);
    }

    public int n() {
        return this.f78204b.size();
    }

    public void o(int i10) {
        this.f78204b.remove(i10);
    }
}
