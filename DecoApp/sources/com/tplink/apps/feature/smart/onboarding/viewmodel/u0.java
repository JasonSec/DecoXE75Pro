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
public final class u0 implements e<IoTDeviceInstallGuideViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42209a;

    public u0(a<m0> aVar) {
        this.f42209a = aVar;
    }

    public static u0 a(a<m0> aVar) {
        return new u0(aVar);
    }

    public static IoTDeviceInstallGuideViewModel c(m0 m0Var) {
        return new IoTDeviceInstallGuideViewModel(m0Var);
    }

    /* renamed from: b */
    public IoTDeviceInstallGuideViewModel get() {
        return c(this.f42209a.get());
    }
}
