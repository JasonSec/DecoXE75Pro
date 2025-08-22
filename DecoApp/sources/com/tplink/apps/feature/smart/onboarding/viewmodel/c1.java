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
public final class c1 implements e<IoTDeviceNewFirmwareAddViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42016a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f42017b;

    public c1(a<m0> aVar, a<k5.a> aVar2) {
        this.f42016a = aVar;
        this.f42017b = aVar2;
    }

    public static c1 a(a<m0> aVar, a<k5.a> aVar2) {
        return new c1(aVar, aVar2);
    }

    public static IoTDeviceNewFirmwareAddViewModel c(m0 m0Var, k5.a aVar) {
        return new IoTDeviceNewFirmwareAddViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public IoTDeviceNewFirmwareAddViewModel get() {
        return c(this.f42016a.get(), this.f42017b.get());
    }
}
