package com.tplink.tpm5.component.onboarding.flow;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.tplink.apps.network.kasa.util.g;
import com.tplink.tpm5.component.onboarding.flow.b;
import java.util.List;

public abstract class a<T> implements c<T> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f75222a = "a";

    private b<T> j(b<T> bVar, OnboardingStep onboardingStep) {
        return new b.C0509b(bVar).d(onboardingStep).c();
    }

    public OnboardingStep a() {
        List<OnboardingStep> b10 = b();
        if (b10 == null || b10.isEmpty()) {
            return null;
        }
        return b10.get(0);
    }

    public b<T> c(Activity activity, b<T> bVar, OnboardingFlowControlState onboardingFlowControlState) {
        OnboardingStep a10 = bVar.a();
        if (a10 == null) {
            return bVar;
        }
        boolean i10 = i(activity, bVar, a10, onboardingFlowControlState);
        while (!i10) {
            String str = f75222a;
            td.a.B(str, "Could not launch Activity corresponding to step: " + a10.getValue() + ", try next step");
            OnboardingStep g10 = g(bVar);
            bVar = j(bVar, g10);
            if (g10 == null) {
                return bVar;
            }
            i10 = i(activity, bVar, g10, onboardingFlowControlState);
        }
        return bVar;
    }

    public b<T> d(Activity activity, b<T> bVar, OnboardingFlowControlState onboardingFlowControlState) {
        return c(activity, j(bVar, h(bVar)), onboardingFlowControlState);
    }

    public boolean e(b<T> bVar) {
        return false;
    }

    public b<T> f(Activity activity, b<T> bVar, OnboardingFlowControlState onboardingFlowControlState) {
        return c(activity, j(bVar, g(bVar)), onboardingFlowControlState);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public OnboardingStep g(b<T> bVar) {
        int i10;
        List<OnboardingStep> b10 = b();
        td.a.f("Onboarding Flow test getNextStep  flowOrder = " + g.s0(b10));
        OnboardingStep a10 = bVar.a();
        if (a10 != null) {
            td.a.f("Onboarding Flow test getNextStep  CurrentStep = " + a10.getValue());
        }
        int indexOf = b10.indexOf(a10);
        if (indexOf < 0 || (i10 = indexOf + 1) >= b10.size()) {
            return null;
        }
        td.a.f("Onboarding Flow test getNextStep  flowOrder.size() = " + b10.size());
        td.a.f("Onboarding Flow test getNextStep  nextStepIndex = " + i10);
        return b10.get(i10);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public OnboardingStep h(b<T> bVar) {
        int i10;
        List<OnboardingStep> b10 = b();
        int indexOf = b10.indexOf(bVar.a());
        if (indexOf > 0 && indexOf - 1 < b10.size()) {
            return b10.get(i10);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public boolean i(Activity activity, b<T> bVar, OnboardingStep onboardingStep, OnboardingFlowControlState onboardingFlowControlState) {
        String str = f75222a;
        td.a.B(str, "Could not handle onboarding step - " + onboardingStep.getValue());
        return false;
    }
}
