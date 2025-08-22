package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.tss.repository.h;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import k5.b;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class p1 implements e<IoTDeviceOnboardingSuccessViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42181a;

    /* renamed from: b  reason: collision with root package name */
    private final a<b> f42182b;

    /* renamed from: c  reason: collision with root package name */
    private final a<h> f42183c;

    public p1(a<m0> aVar, a<b> aVar2, a<h> aVar3) {
        this.f42181a = aVar;
        this.f42182b = aVar2;
        this.f42183c = aVar3;
    }

    public static p1 a(a<m0> aVar, a<b> aVar2, a<h> aVar3) {
        return new p1(aVar, aVar2, aVar3);
    }

    public static IoTDeviceOnboardingSuccessViewModel c(m0 m0Var, b bVar, h hVar) {
        return new IoTDeviceOnboardingSuccessViewModel(m0Var, bVar, hVar);
    }

    /* renamed from: b */
    public IoTDeviceOnboardingSuccessViewModel get() {
        return c(this.f42181a.get(), this.f42182b.get(), this.f42183c.get());
    }
}
