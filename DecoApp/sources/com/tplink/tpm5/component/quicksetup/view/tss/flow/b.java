package com.tplink.tpm5.component.quicksetup.view.tss.flow;

import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import java.util.ArrayList;
import java.util.List;

public class b extends a {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f78400b;

    public b() {
        ArrayList arrayList = new ArrayList();
        this.f78400b = arrayList;
        arrayList.add(OnboardingStep.CONNECT_GUIDE);
        arrayList.add(OnboardingStep.SOFT_AP_CONNECT);
        arrayList.add(OnboardingStep.DEVICE_FOUND);
        arrayList.add(OnboardingStep.INSTALL_GUIDE);
        arrayList.add(OnboardingStep.DEVICE_SETTING);
        arrayList.add(OnboardingStep.INTERNET_DETECT);
        arrayList.add(OnboardingStep.WAN_SETTING);
        arrayList.add(OnboardingStep.WIFI_SETTING);
        arrayList.add(OnboardingStep.WIFI_CONNECT);
        arrayList.add(OnboardingStep.WAN_DIAL_STATUS_DETECT);
        arrayList.add(OnboardingStep.SUCCESSFUL_SETUP);
    }

    public List<OnboardingStep> b() {
        return this.f78400b;
    }

    public void q(int i10, OnboardingStep onboardingStep) {
        this.f78400b.add(i10, onboardingStep);
    }

    public int r() {
        return this.f78400b.size();
    }

    public void s(OnboardingStep onboardingStep) {
        this.f78400b.remove(onboardingStep);
    }
}
