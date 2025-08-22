package com.tplink.apps.feature.smart.onboarding.viewmodel.matter;

import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.onboarding.repository.d0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class c implements e<IoTMatterBleConnectViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42153a;

    /* renamed from: b  reason: collision with root package name */
    private final a<d0> f42154b;

    public c(a<m0> aVar, a<d0> aVar2) {
        this.f42153a = aVar;
        this.f42154b = aVar2;
    }

    public static c a(a<m0> aVar, a<d0> aVar2) {
        return new c(aVar, aVar2);
    }

    public static IoTMatterBleConnectViewModel c(m0 m0Var, d0 d0Var) {
        return new IoTMatterBleConnectViewModel(m0Var, d0Var);
    }

    /* renamed from: b */
    public IoTMatterBleConnectViewModel get() {
        return c(this.f42153a.get(), this.f42154b.get());
    }
}
