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
public final class p0 implements e<TrafficUsageViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f43440a;

    /* renamed from: b  reason: collision with root package name */
    private final a<w6.a> f43441b;

    public p0(a<m0> aVar, a<w6.a> aVar2) {
        this.f43440a = aVar;
        this.f43441b = aVar2;
    }

    public static p0 a(a<m0> aVar, a<w6.a> aVar2) {
        return new p0(aVar, aVar2);
    }

    public static TrafficUsageViewModel c(m0 m0Var, w6.a aVar) {
        return new TrafficUsageViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public TrafficUsageViewModel get() {
        return c(this.f43440a.get(), this.f43441b.get());
    }
}
