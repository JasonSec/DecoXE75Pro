package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class a3 implements e<IoTOnboardingFlowBaseViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42010a;

    public a3(a<m0> aVar) {
        this.f42010a = aVar;
    }

    public static a3 a(a<m0> aVar) {
        return new a3(aVar);
    }

    public static IoTOnboardingFlowBaseViewModel c(m0 m0Var) {
        return new IoTOnboardingFlowBaseViewModel(m0Var);
    }

    /* renamed from: b */
    public IoTOnboardingFlowBaseViewModel get() {
        return c(this.f42010a.get());
    }
}
