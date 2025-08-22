package com.tplink.tpm5.component.quicksetup.view.fastswitch.flow;

import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import java.util.ArrayList;
import java.util.List;

public class b extends a {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f78127b;

    public b() {
        ArrayList arrayList = new ArrayList();
        this.f78127b = arrayList;
        arrayList.add(OnboardingStep.FAST_SWITCH_GUIDE);
        arrayList.add(OnboardingStep.RE_DEVICE_DISCOVER);
        arrayList.add(OnboardingStep.RE_DEVICE_COMMUNICATION);
        arrayList.add(OnboardingStep.FAST_SWITCH_DEVICE_SELECT);
        arrayList.add(OnboardingStep.FAST_SWITCH_SETUP_FAP);
        arrayList.add(OnboardingStep.FAST_SWITCH_CONNECT_GUIDE);
        arrayList.add(OnboardingStep.FAST_SWITCH_INTERNET_DETECT);
        arrayList.add(OnboardingStep.FAST_SWITCH_REMOVE_DEVICE);
        arrayList.add(OnboardingStep.RE_DEVICE_SUCCESSFUL);
    }

    public List<OnboardingStep> b() {
        return this.f78127b;
    }

    public void l(int i10, OnboardingStep onboardingStep) {
        this.f78127b.add(i10, onboardingStep);
    }

    public int m() {
        return this.f78127b.size();
    }
}
