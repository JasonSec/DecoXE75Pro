package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.onboarding.repository.c0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import k5.b;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class u implements e<IoTDeviceCommunicationViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42206a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c0> f42207b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f42208c;

    public u(a<m0> aVar, a<c0> aVar2, a<b> aVar3) {
        this.f42206a = aVar;
        this.f42207b = aVar2;
        this.f42208c = aVar3;
    }

    public static u a(a<m0> aVar, a<c0> aVar2, a<b> aVar3) {
        return new u(aVar, aVar2, aVar3);
    }

    public static IoTDeviceCommunicationViewModel c(m0 m0Var, c0 c0Var, b bVar) {
        return new IoTDeviceCommunicationViewModel(m0Var, c0Var, bVar);
    }

    /* renamed from: b */
    public IoTDeviceCommunicationViewModel get() {
        return c(this.f42206a.get(), this.f42207b.get(), this.f42208c.get());
    }
}
