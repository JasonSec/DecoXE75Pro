package com.tplink.tpm5.component.quicksetup.view.tss.flow;

import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import java.util.ArrayList;
import java.util.List;

public class f extends a {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f78404b;

    public f() {
        ArrayList arrayList = new ArrayList();
        this.f78404b = arrayList;
        arrayList.add(OnboardingStep.CONNECT_GUIDE);
        arrayList.add(OnboardingStep.SOFT_AP_CONNECT);
        arrayList.add(OnboardingStep.DEVICE_SETTING);
        arrayList.add(OnboardingStep.SYNC_CONFIG_RESULT);
        arrayList.add(OnboardingStep.SYNC_NETWORK_CONFIG);
        arrayList.add(OnboardingStep.WIFI_CONNECT);
        arrayList.add(OnboardingStep.FAST_SWITCH_CONNECT_GUIDE);
        arrayList.add(OnboardingStep.WAN_DIAL_STATUS_DETECT);
        arrayList.add(OnboardingStep.SUCCESSFUL_SETUP);
    }

    public List<OnboardingStep> b() {
        return this.f78404b;
    }
}
