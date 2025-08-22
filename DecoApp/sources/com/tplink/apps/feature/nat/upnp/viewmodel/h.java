package com.tplink.apps.feature.nat.upnp.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class h implements e<UPnPViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f33064a;

    /* renamed from: b  reason: collision with root package name */
    private final a<e6.a> f33065b;

    public h(a<m0> aVar, a<e6.a> aVar2) {
        this.f33064a = aVar;
        this.f33065b = aVar2;
    }

    public static h a(a<m0> aVar, a<e6.a> aVar2) {
        return new h(aVar, aVar2);
    }

    public static UPnPViewModel c(m0 m0Var, e6.a aVar) {
        return new UPnPViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public UPnPViewModel get() {
        return c(this.f33064a.get(), this.f33065b.get());
    }
}
