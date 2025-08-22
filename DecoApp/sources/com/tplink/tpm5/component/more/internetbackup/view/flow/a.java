package com.tplink.tpm5.component.more.internetbackup.view.flow;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.OnboardingFlowControlState;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wificonnect.MeshShowWiFiInfoFragment;
import java.util.ArrayList;
import java.util.List;

public class a extends com.tplink.tpm5.component.onboarding.flow.a<MeshOnboardingCriteria> {

    /* renamed from: b  reason: collision with root package name */
    private final List<OnboardingStep> f63276b;

    public a() {
        ArrayList arrayList = new ArrayList();
        this.f63276b = arrayList;
        arrayList.add(OnboardingStep.WIFI_CONNECT);
    }

    private void k(Activity activity, Fragment fragment) {
        f0 u10 = ((FragmentActivity) activity).B0().u();
        u10.M(0, 0);
        u10.D(R.id.fragment_content_view, fragment, fragment.getClass().getSimpleName());
        u10.r();
    }

    public List<OnboardingStep> b() {
        return this.f63276b;
    }

    /* access modifiers changed from: protected */
    public boolean i(Activity activity, b<MeshOnboardingCriteria> bVar, @NonNull OnboardingStep onboardingStep, OnboardingFlowControlState onboardingFlowControlState) {
        if (onboardingStep != OnboardingStep.WIFI_CONNECT) {
            return super.i(activity, bVar, onboardingStep, onboardingFlowControlState);
        }
        k(activity, MeshShowWiFiInfoFragment.k3(bVar));
        return true;
    }
}
