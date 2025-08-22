package com.tplink.tpm5.component.quicksetup.view.tss.flow;

import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import java.util.ArrayList;
import java.util.List;

public class d extends a {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f78402b;

    public d() {
        ArrayList arrayList = new ArrayList();
        this.f78402b = arrayList;
        arrayList.add(OnboardingStep.EASY_MESH_CONTROLLER_ACCESS_DEVICE);
        arrayList.add(OnboardingStep.EASY_MESH_CONTROLLER_SETUP_SUCCESSFUL);
    }

    public List<OnboardingStep> b() {
        return this.f78402b;
    }
}
