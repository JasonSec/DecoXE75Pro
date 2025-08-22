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
public final class m1 implements e<IoTDeviceNewFirmwareSearchViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42123a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f42124b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f42125c;

    public m1(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3) {
        this.f42123a = aVar;
        this.f42124b = aVar2;
        this.f42125c = aVar3;
    }

    public static m1 a(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3) {
        return new m1(aVar, aVar2, aVar3);
    }

    public static IoTDeviceNewFirmwareSearchViewModel c(m0 m0Var, k5.a aVar, b bVar) {
        return new IoTDeviceNewFirmwareSearchViewModel(m0Var, aVar, bVar);
    }

    /* renamed from: b */
    public IoTDeviceNewFirmwareSearchViewModel get() {
        return c(this.f42123a.get(), this.f42124b.get(), this.f42125c.get());
    }
}
