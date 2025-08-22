package com.tplink.tpm5.component.onboarding.flow;

import android.app.Activity;
import androidx.annotation.Nullable;
import java.util.List;

public interface c<T> {
    OnboardingStep a();

    List<OnboardingStep> b();

    b<T> c(Activity activity, b<T> bVar, @Nullable OnboardingFlowControlState onboardingFlowControlState);

    b<T> d(Activity activity, b<T> bVar, @Nullable OnboardingFlowControlState onboardingFlowControlState);

    boolean e(b<T> bVar);

    b<T> f(Activity activity, b<T> bVar, @Nullable OnboardingFlowControlState onboardingFlowControlState);
}
