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
public final class n implements e<MatterPayloadViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42163a;

    /* renamed from: b  reason: collision with root package name */
    private final a<d0> f42164b;

    public n(a<m0> aVar, a<d0> aVar2) {
        this.f42163a = aVar;
        this.f42164b = aVar2;
    }

    public static n a(a<m0> aVar, a<d0> aVar2) {
        return new n(aVar, aVar2);
    }

    public static MatterPayloadViewModel c(m0 m0Var, d0 d0Var) {
        return new MatterPayloadViewModel(m0Var, d0Var);
    }

    /* renamed from: b */
    public MatterPayloadViewModel get() {
        return c(this.f42163a.get(), this.f42164b.get());
    }
}
