package com.tplink.tpm5.component.quicksetup.view.re.flow;

import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import java.util.ArrayList;
import java.util.List;

public class c extends a {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f78205b;

    public c(boolean z10) {
        ArrayList arrayList = new ArrayList();
        this.f78205b = arrayList;
        if (!z10) {
            arrayList.add(OnboardingStep.RE_DEVICE_ALIAS_SETTING);
            arrayList.add(OnboardingStep.RE_DEVICE_DISCOVER);
            arrayList.add(OnboardingStep.RE_DEVICE_COMMUNICATION);
        }
        arrayList.add(OnboardingStep.TSS_DEVICE_ADD);
        arrayList.add(OnboardingStep.RE_DEVICE_SUCCESSFUL);
    }

    public List<OnboardingStep> b() {
        return this.f78205b;
    }

    public void m(int i10, OnboardingStep onboardingStep) {
        this.f78205b.add(i10, onboardingStep);
    }

    public int n() {
        return this.f78205b.size();
    }
}
