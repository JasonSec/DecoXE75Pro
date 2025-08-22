package com.tplink.tpm5.component.quicksetup.view.tss.flow;

import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import java.util.ArrayList;
import java.util.List;

public class e extends a {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f78403b;

    public e() {
        ArrayList arrayList = new ArrayList();
        this.f78403b = arrayList;
        arrayList.add(OnboardingStep.FAST_SWITCH_GUIDE);
        arrayList.add(OnboardingStep.FAST_SWITCH_DEVICE_SELECT);
        arrayList.add(OnboardingStep.FAST_SWITCH_SETUP_FAP);
        arrayList.add(OnboardingStep.FAST_SWITCH_CONNECT_GUIDE);
        arrayList.add(OnboardingStep.FAST_SWITCH_INTERNET_DETECT);
        arrayList.add(OnboardingStep.FAST_SWITCH_NICKNAME_MODIFY);
        arrayList.add(OnboardingStep.FAST_SWITCH_REMOVE_DEVICE);
        arrayList.add(OnboardingStep.RE_DEVICE_SUCCESSFUL);
    }

    public List<OnboardingStep> b() {
        return this.f78403b;
    }

    public void q(int i10, OnboardingStep onboardingStep) {
        this.f78403b.add(i10, onboardingStep);
    }
}
