package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import k5.b;
import k5.c;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class q0 implements e<IoTDeviceFoundViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42186a;

    /* renamed from: b  reason: collision with root package name */
    private final a<b> f42187b;

    /* renamed from: c  reason: collision with root package name */
    private final a<k5.a> f42188c;

    /* renamed from: d  reason: collision with root package name */
    private final a<c> f42189d;

    public q0(a<m0> aVar, a<b> aVar2, a<k5.a> aVar3, a<c> aVar4) {
        this.f42186a = aVar;
        this.f42187b = aVar2;
        this.f42188c = aVar3;
        this.f42189d = aVar4;
    }

    public static q0 a(a<m0> aVar, a<b> aVar2, a<k5.a> aVar3, a<c> aVar4) {
        return new q0(aVar, aVar2, aVar3, aVar4);
    }

    public static IoTDeviceFoundViewModel c(m0 m0Var, b bVar, k5.a aVar, c cVar) {
        return new IoTDeviceFoundViewModel(m0Var, bVar, aVar, cVar);
    }

    /* renamed from: b */
    public IoTDeviceFoundViewModel get() {
        return c(this.f42186a.get(), this.f42187b.get(), this.f42188c.get(), this.f42189d.get());
    }
}
