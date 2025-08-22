package com.tplink.apps.feature.qos.dpi.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class c implements e<DpiQosAppViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f38729a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k6.a> f38730b;

    public c(a<m0> aVar, a<k6.a> aVar2) {
        this.f38729a = aVar;
        this.f38730b = aVar2;
    }

    public static c a(a<m0> aVar, a<k6.a> aVar2) {
        return new c(aVar, aVar2);
    }

    public static DpiQosAppViewModel c(m0 m0Var, k6.a aVar) {
        return new DpiQosAppViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public DpiQosAppViewModel get() {
        return c(this.f38729a.get(), this.f38730b.get());
    }
}
