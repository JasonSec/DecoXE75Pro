package com.tplink.tpm5.component.quicksetup.view.easymesh.flow;

import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import java.util.ArrayList;
import java.util.List;

public class c extends a {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f78018b;

    public c(boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        this.f78018b = arrayList;
        arrayList.add(OnboardingStep.EASY_MESH_CONTROLLER_GUIDE);
        if (z10) {
            arrayList.add(OnboardingStep.EASY_MESH_CONTROLLER_ACCESS_DEVICE);
        }
        if (z11) {
            arrayList.add(OnboardingStep.EASY_MESH_CONTROLLER_SELECT_LINK);
        }
        arrayList.add(OnboardingStep.EASY_MESH_CONTROLLER_PREPARE_WPS);
        if (!z10) {
            arrayList.add(OnboardingStep.EASY_MESH_CONTROLLER_ACCESS_DEVICE);
        }
        arrayList.add(OnboardingStep.EASY_MESH_CONTROLLER_ALIAS_SETTING);
        arrayList.add(OnboardingStep.RE_DEVICE_PLACE_SUITABLE_SPOT);
        arrayList.add(OnboardingStep.RE_DEVICE_INSTALL_GUIDE);
        arrayList.add(OnboardingStep.EASY_MESH_CONTROLLER_SETUP_SUCCESSFUL);
    }

    public List<OnboardingStep> b() {
        return this.f78018b;
    }

    public int l() {
        return this.f78018b.size();
    }
}
