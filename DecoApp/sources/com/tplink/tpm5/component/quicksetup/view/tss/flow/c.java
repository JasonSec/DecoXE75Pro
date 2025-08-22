package com.tplink.tpm5.component.quicksetup.view.tss.flow;

import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import java.util.ArrayList;
import java.util.List;

public class c extends a {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f78401b;

    public c() {
        ArrayList arrayList = new ArrayList();
        this.f78401b = arrayList;
        arrayList.add(OnboardingStep.EASY_MESH_AGENT_GUIDE);
        arrayList.add(OnboardingStep.EASY_MESH_AGENT_SETUP);
        arrayList.add(OnboardingStep.EASY_MESH_AGENT_SETUP_SUCCESSFUL);
    }

    public List<OnboardingStep> b() {
        return this.f78401b;
    }
}
