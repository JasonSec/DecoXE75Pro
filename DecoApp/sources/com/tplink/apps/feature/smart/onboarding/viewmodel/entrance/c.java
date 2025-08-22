package com.tplink.apps.feature.smart.onboarding.viewmodel.entrance;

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
public final class c implements e<IoTDeviceTypeViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42050a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f42051b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f42052c;

    /* renamed from: d  reason: collision with root package name */
    private final a<c0> f42053d;

    public c(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3, a<c0> aVar4) {
        this.f42050a = aVar;
        this.f42051b = aVar2;
        this.f42052c = aVar3;
        this.f42053d = aVar4;
    }

    public static c a(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3, a<c0> aVar4) {
        return new c(aVar, aVar2, aVar3, aVar4);
    }

    public static IoTDeviceTypeViewModel c(m0 m0Var, k5.a aVar, b bVar, c0 c0Var) {
        return new IoTDeviceTypeViewModel(m0Var, aVar, bVar, c0Var);
    }

    /* renamed from: b */
    public IoTDeviceTypeViewModel get() {
        return c(this.f42050a.get(), this.f42051b.get(), this.f42052c.get(), this.f42053d.get());
    }
}
