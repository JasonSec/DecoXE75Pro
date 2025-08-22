package com.tplink.apps.feature.smart.onboarding.view.flow;

import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import java.util.ArrayList;
import java.util.List;

public class m extends a {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f41055b;

    public m() {
        ArrayList arrayList = new ArrayList();
        this.f41055b = arrayList;
        arrayList.add(OnboardingStep.MATTER_INSTALL_GUIDE);
        arrayList.add(OnboardingStep.MATTER_PAYLOAD);
        arrayList.add(OnboardingStep.MATTER_BLE_CONNECT);
        arrayList.add(OnboardingStep.IOT_DECO_NETWORK_SELECT_SETTING);
        arrayList.add(OnboardingStep.MATTER_DEVICE_ADD);
        arrayList.add(OnboardingStep.IOT_DEVICE_NEW_FIRMWARE_SEARCH);
        arrayList.add(OnboardingStep.IOT_DEVICE_NEW_FIRMWARE_ADD);
        arrayList.add(OnboardingStep.IOT_QUICK_SETUP);
        arrayList.add(OnboardingStep.IOT_SUCCESSFUL_SETUP);
    }

    public List<OnboardingStep> b() {
        return this.f41055b;
    }

    public void m(OnboardingStep onboardingStep) {
        this.f41055b.remove(onboardingStep);
    }
}
