package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import k5.b;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class f2 implements e<IoTDeviceSearchViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42084a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f42085b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f42086c;

    public f2(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3) {
        this.f42084a = aVar;
        this.f42085b = aVar2;
        this.f42086c = aVar3;
    }

    public static f2 a(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3) {
        return new f2(aVar, aVar2, aVar3);
    }

    public static IoTDeviceSearchViewModel c(m0 m0Var, k5.a aVar, b bVar) {
        return new IoTDeviceSearchViewModel(m0Var, aVar, bVar);
    }

    /* renamed from: b */
    public IoTDeviceSearchViewModel get() {
        return c(this.f42084a.get(), this.f42085b.get(), this.f42086c.get());
    }
}
