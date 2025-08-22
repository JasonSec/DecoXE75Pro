package com.tplink.tpm5.component.quicksetup.view.ap.flow;

import android.app.Activity;
import android.content.Intent;
import com.tplink.tpm5.component.onboarding.flow.OnboardingFlowControlState;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import java.util.ArrayList;
import java.util.List;

public class c extends a {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f76627b;

    public c() {
        ArrayList arrayList = new ArrayList();
        this.f76627b = arrayList;
        arrayList.add(OnboardingStep.SOFT_AP_CONNECT);
    }

    public List<OnboardingStep> b() {
        return this.f76627b;
    }

    /* access modifiers changed from: protected */
    public boolean i(Activity activity, b<MeshOnboardingCriteria> bVar, OnboardingStep onboardingStep, OnboardingFlowControlState onboardingFlowControlState) {
        if (!OnboardingStep.SUCCESSFUL_SETUP.equals(bVar.a()) || bVar.b().getMeshInfoBean().getWirelessVersion() >= 1 || bVar.b().getMasterResult() == null) {
            return super.i(activity, bVar, onboardingStep, onboardingFlowControlState);
        }
        Intent intent = new Intent();
        intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, true);
        intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h, bVar.b().getMasterResult());
        activity.setResult(MeshOnboardingActivity.f76511y1, intent);
        activity.finish();
        return true;
    }

    public void n(OnboardingStep onboardingStep) {
        this.f76627b.add(onboardingStep);
    }
}
