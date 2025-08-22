package com.tplink.apps.feature.trafficusage.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class e0 implements e<TrafficUsageDetailViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f43416a;

    /* renamed from: b  reason: collision with root package name */
    private final a<w6.a> f43417b;

    public e0(a<m0> aVar, a<w6.a> aVar2) {
        this.f43416a = aVar;
        this.f43417b = aVar2;
    }

    public static e0 a(a<m0> aVar, a<w6.a> aVar2) {
        return new e0(aVar, aVar2);
    }

    public static TrafficUsageDetailViewModel c(m0 m0Var, w6.a aVar) {
        return new TrafficUsageDetailViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public TrafficUsageDetailViewModel get() {
        return c(this.f43416a.get(), this.f43417b.get());
    }
}
