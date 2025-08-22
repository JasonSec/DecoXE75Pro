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
public final class p implements e<TrafficUsageClientViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f43438a;

    /* renamed from: b  reason: collision with root package name */
    private final a<w6.a> f43439b;

    public p(a<m0> aVar, a<w6.a> aVar2) {
        this.f43438a = aVar;
        this.f43439b = aVar2;
    }

    public static p a(a<m0> aVar, a<w6.a> aVar2) {
        return new p(aVar, aVar2);
    }

    public static TrafficUsageClientViewModel c(m0 m0Var, w6.a aVar) {
        return new TrafficUsageClientViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public TrafficUsageClientViewModel get() {
        return c(this.f43438a.get(), this.f43439b.get());
    }
}
