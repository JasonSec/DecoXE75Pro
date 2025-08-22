package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import k5.c;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class x1 implements e<IoTDeviceQsViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42220a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f42221b;

    /* renamed from: c  reason: collision with root package name */
    private final a<c> f42222c;

    public x1(a<m0> aVar, a<k5.a> aVar2, a<c> aVar3) {
        this.f42220a = aVar;
        this.f42221b = aVar2;
        this.f42222c = aVar3;
    }

    public static x1 a(a<m0> aVar, a<k5.a> aVar2, a<c> aVar3) {
        return new x1(aVar, aVar2, aVar3);
    }

    public static IoTDeviceQsViewModel c(m0 m0Var, k5.a aVar, c cVar) {
        return new IoTDeviceQsViewModel(m0Var, aVar, cVar);
    }

    /* renamed from: b */
    public IoTDeviceQsViewModel get() {
        return c(this.f42220a.get(), this.f42221b.get(), this.f42222c.get());
    }
}
