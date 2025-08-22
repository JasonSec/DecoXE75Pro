package com.tplink.apps.feature.smart.onboarding.view.flow;

import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import java.util.ArrayList;
import java.util.List;

public class f extends a {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f41048b;

    public f() {
        ArrayList arrayList = new ArrayList();
        this.f41048b = arrayList;
        arrayList.add(OnboardingStep.IOT_DECO_NETWORK_SELECT_SETTING);
        arrayList.add(OnboardingStep.IOT_TSS_DEVICE_ADD);
        arrayList.add(OnboardingStep.IOT_TSS_QS_SETTING);
        arrayList.add(OnboardingStep.IOT_SUCCESSFUL_SETUP);
    }

    public List<OnboardingStep> b() {
        return this.f41048b;
    }

    public int m() {
        return this.f41048b.size();
    }

    public void n(int i10) {
        this.f41048b.remove(i10);
    }
}
