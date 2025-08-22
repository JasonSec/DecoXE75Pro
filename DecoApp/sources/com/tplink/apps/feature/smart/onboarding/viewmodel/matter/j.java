package com.tplink.apps.feature.smart.onboarding.viewmodel.matter;

import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.onboarding.repository.d0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class j implements e<IoTMatterDeviceAddViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42160a;

    /* renamed from: b  reason: collision with root package name */
    private final a<d0> f42161b;

    public j(a<m0> aVar, a<d0> aVar2) {
        this.f42160a = aVar;
        this.f42161b = aVar2;
    }

    public static j a(a<m0> aVar, a<d0> aVar2) {
        return new j(aVar, aVar2);
    }

    public static IoTMatterDeviceAddViewModel c(m0 m0Var, d0 d0Var) {
        return new IoTMatterDeviceAddViewModel(m0Var, d0Var);
    }

    /* renamed from: b */
    public IoTMatterDeviceAddViewModel get() {
        return c(this.f42160a.get(), this.f42161b.get());
    }
}
