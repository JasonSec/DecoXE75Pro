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
public final class n3 implements e<SetupHueDeviceViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42171a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f42172b;

    public n3(a<m0> aVar, a<k5.a> aVar2) {
        this.f42171a = aVar;
        this.f42172b = aVar2;
    }

    public static n3 a(a<m0> aVar, a<k5.a> aVar2) {
        return new n3(aVar, aVar2);
    }

    public static SetupHueDeviceViewModel c(m0 m0Var, k5.a aVar) {
        return new SetupHueDeviceViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public SetupHueDeviceViewModel get() {
        return c(this.f42171a.get(), this.f42172b.get());
    }
}
