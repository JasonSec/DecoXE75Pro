package com.tplink.tpm5.component.quicksetup.view.easymesh.flow;

import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.quicksetup.view.ap.flow.a;
import java.util.ArrayList;
import java.util.List;

public class b extends a {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f78017b;

    public b() {
        ArrayList arrayList = new ArrayList();
        this.f78017b = arrayList;
        arrayList.add(OnboardingStep.EASY_MESH_AGENT_PREPARING);
        arrayList.add(OnboardingStep.SOFT_AP_CONNECT);
        arrayList.add(OnboardingStep.EASY_MESH_AGENT_GUIDE);
        arrayList.add(OnboardingStep.DEVICE_SETTING);
        arrayList.add(OnboardingStep.EASY_MESH_AGENT_SETUP);
        arrayList.add(OnboardingStep.EASY_MESH_AGENT_BIND_DEVICE);
        arrayList.add(OnboardingStep.EASY_MESH_AGENT_SETUP_SUCCESSFUL);
    }

    public List<OnboardingStep> b() {
        return this.f78017b;
    }

    public void n(int i10, OnboardingStep onboardingStep) {
        this.f78017b.add(i10, onboardingStep);
    }

    public int o() {
        return this.f78017b.size();
    }
}
