package com.tplink.apps.feature.nat.scaffold.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class d implements e<NatViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f33037a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c6.a> f33038b;

    public d(a<m0> aVar, a<c6.a> aVar2) {
        this.f33037a = aVar;
        this.f33038b = aVar2;
    }

    public static d a(a<m0> aVar, a<c6.a> aVar2) {
        return new d(aVar, aVar2);
    }

    public static NatViewModel c(m0 m0Var, c6.a aVar) {
        return new NatViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public NatViewModel get() {
        return c(this.f33037a.get(), this.f33038b.get());
    }
}
