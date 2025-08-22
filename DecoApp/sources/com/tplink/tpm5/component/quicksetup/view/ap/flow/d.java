package com.tplink.tpm5.component.quicksetup.view.ap.flow;

import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import java.util.ArrayList;
import java.util.List;

public class d extends a {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f76628b;

    public d() {
        ArrayList arrayList = new ArrayList();
        this.f76628b = arrayList;
        arrayList.add(OnboardingStep.CONNECT_GUIDE);
        arrayList.add(OnboardingStep.SOFT_AP_CONNECT);
        arrayList.add(OnboardingStep.DEVICE_FOUND);
        arrayList.add(OnboardingStep.INSTALL_GUIDE);
        arrayList.add(OnboardingStep.DEVICE_SETTING);
        arrayList.add(OnboardingStep.INTERNET_DETECT);
        arrayList.add(OnboardingStep.WIFI_SETTING);
        arrayList.add(OnboardingStep.SUCCESSFUL_SETUP);
    }

    public List<OnboardingStep> b() {
        return this.f76628b;
    }
}
