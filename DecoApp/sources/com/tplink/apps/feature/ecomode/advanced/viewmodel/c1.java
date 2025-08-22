package com.tplink.apps.feature.ecomode.advanced.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class c1 implements e<EcoModeViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f30892a;

    /* renamed from: b  reason: collision with root package name */
    private final a<r4.a> f30893b;

    public c1(a<m0> aVar, a<r4.a> aVar2) {
        this.f30892a = aVar;
        this.f30893b = aVar2;
    }

    public static c1 a(a<m0> aVar, a<r4.a> aVar2) {
        return new c1(aVar, aVar2);
    }

    public static EcoModeViewModel c(m0 m0Var, r4.a aVar) {
        return new EcoModeViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public EcoModeViewModel get() {
        return c(this.f30892a.get(), this.f30893b.get());
    }
}
