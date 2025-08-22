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
public final class j0 implements e<IoTDeviceConnectViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42106a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c0> f42107b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f42108c;

    public j0(a<m0> aVar, a<c0> aVar2, a<b> aVar3) {
        this.f42106a = aVar;
        this.f42107b = aVar2;
        this.f42108c = aVar3;
    }

    public static j0 a(a<m0> aVar, a<c0> aVar2, a<b> aVar3) {
        return new j0(aVar, aVar2, aVar3);
    }

    public static IoTDeviceConnectViewModel c(m0 m0Var, c0 c0Var, b bVar) {
        return new IoTDeviceConnectViewModel(m0Var, c0Var, bVar);
    }

    /* renamed from: b */
    public IoTDeviceConnectViewModel get() {
        return c(this.f42106a.get(), this.f42107b.get(), this.f42108c.get());
    }
}
