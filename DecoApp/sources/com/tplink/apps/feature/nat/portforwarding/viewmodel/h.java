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
public final class h implements e<PortForwardingEditViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f32893a;

    /* renamed from: b  reason: collision with root package name */
    private final a<a6.a> f32894b;

    public h(a<m0> aVar, a<a6.a> aVar2) {
        this.f32893a = aVar;
        this.f32894b = aVar2;
    }

    public static h a(a<m0> aVar, a<a6.a> aVar2) {
        return new h(aVar, aVar2);
    }

    public static PortForwardingEditViewModel c(m0 m0Var, a6.a aVar) {
        return new PortForwardingEditViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public PortForwardingEditViewModel get() {
        return c(this.f32893a.get(), this.f32894b.get());
    }
}
