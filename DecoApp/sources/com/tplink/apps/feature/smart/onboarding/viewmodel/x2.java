package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.onboarding.repository.c0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class x2 implements e<IoTDeviceWifiScanViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42223a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c0> f42224b;

    public x2(a<m0> aVar, a<c0> aVar2) {
        this.f42223a = aVar;
        this.f42224b = aVar2;
    }

    public static x2 a(a<m0> aVar, a<c0> aVar2) {
        return new x2(aVar, aVar2);
    }

    public static IoTDeviceWifiScanViewModel c(m0 m0Var, c0 c0Var) {
        return new IoTDeviceWifiScanViewModel(m0Var, c0Var);
    }

    /* renamed from: b */
    public IoTDeviceWifiScanViewModel get() {
        return c(this.f42223a.get(), this.f42224b.get());
    }
}
