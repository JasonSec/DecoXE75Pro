package com.tplink.apps.feature.nat.portforwarding.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class q implements e<PortForwardingViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f32903a;

    /* renamed from: b  reason: collision with root package name */
    private final a<a6.a> f32904b;

    public q(a<m0> aVar, a<a6.a> aVar2) {
        this.f32903a = aVar;
        this.f32904b = aVar2;
    }

    public static q a(a<m0> aVar, a<a6.a> aVar2) {
        return new q(aVar, aVar2);
    }

    public static PortForwardingViewModel c(m0 m0Var, a6.a aVar) {
        return new PortForwardingViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public PortForwardingViewModel get() {
        return c(this.f32903a.get(), this.f32904b.get());
    }
}
