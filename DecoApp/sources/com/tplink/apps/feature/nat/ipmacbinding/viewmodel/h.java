package com.tplink.apps.feature.nat.ipmacbinding.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class h implements e<IpMacBindingViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f32690a;

    /* renamed from: b  reason: collision with root package name */
    private final a<z5.a> f32691b;

    public h(a<m0> aVar, a<z5.a> aVar2) {
        this.f32690a = aVar;
        this.f32691b = aVar2;
    }

    public static h a(a<m0> aVar, a<z5.a> aVar2) {
        return new h(aVar, aVar2);
    }

    public static IpMacBindingViewModel c(m0 m0Var, z5.a aVar) {
        return new IpMacBindingViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public IpMacBindingViewModel get() {
        return c(this.f32690a.get(), this.f32691b.get());
    }
}
