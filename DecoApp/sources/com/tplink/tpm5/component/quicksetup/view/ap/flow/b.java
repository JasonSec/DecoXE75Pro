package com.tplink.tpm5.component.quicksetup.view.ap.flow;

import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import java.util.ArrayList;
import java.util.List;

public class b extends a {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f76626b;

    public b() {
        ArrayList arrayList = new ArrayList();
        this.f76626b = arrayList;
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
        return this.f76626b;
    }

    public void n(int i10, OnboardingStep onboardingStep) {
        this.f76626b.add(i10, onboardingStep);
    }

    public int o() {
        return this.f76626b.size();
    }

    public void p(OnboardingStep onboardingStep) {
        this.f76626b.remove(onboardingStep);
    }
}
