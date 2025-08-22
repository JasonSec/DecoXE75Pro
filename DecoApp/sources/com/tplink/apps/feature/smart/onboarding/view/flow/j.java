package com.tplink.apps.feature.smart.onboarding.view.flow;

import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import java.util.ArrayList;
import java.util.List;

public class j extends a {

    /* renamed from: b  reason: collision with root package name */
    private static final List<OnboardingStep> f41052b;

    static {
        ArrayList arrayList = new ArrayList();
        f41052b = arrayList;
        arrayList.add(OnboardingStep.IOT_INSTALL_GUIDE);
        arrayList.add(OnboardingStep.IOT_WIFI_SCAN);
        arrayList.add(OnboardingStep.IOT_WIFI_CONNECT);
        arrayList.add(OnboardingStep.IOT_DECO_NETWORK_SELECT_SETTING);
        arrayList.add(OnboardingStep.IOT_DEVICE_SETTING);
        arrayList.add(OnboardingStep.IOT_DEVICE_NEW_FIRMWARE_SEARCH);
        arrayList.add(OnboardingStep.IOT_DEVICE_NEW_FIRMWARE_ADD);
        arrayList.add(OnboardingStep.IOT_QUICK_SETUP);
        arrayList.add(OnboardingStep.IOT_SUCCESSFUL_SETUP);
        arrayList.add(OnboardingStep.IOT_DOUBLE_SUPPORT_GUIDE);
    }

    public List<OnboardingStep> b() {
        return f41052b;
    }
}
