package com.tplink.apps.feature.smart.onboarding.view.flow;

import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import java.util.ArrayList;
import java.util.List;

public class h extends a {

    /* renamed from: b  reason: collision with root package name */
    private static final List<OnboardingStep> f41050b;

    static {
        ArrayList arrayList = new ArrayList();
        f41050b = arrayList;
        arrayList.add(OnboardingStep.IOT_INSTALL_GUIDE);
        arrayList.add(OnboardingStep.IOT_DEVICE_BRIDGE_SEARCH);
        arrayList.add(OnboardingStep.IOT_DEVICE_BRIDGE_ADD);
        arrayList.add(OnboardingStep.IOT_DEVICE_SEARCH);
        arrayList.add(OnboardingStep.IOT_DEVICE_ADD);
        arrayList.add(OnboardingStep.IOT_QUICK_SETUP);
        arrayList.add(OnboardingStep.IOT_SUCCESSFUL_SETUP);
    }

    public List<OnboardingStep> b() {
        return f41050b;
    }
}
