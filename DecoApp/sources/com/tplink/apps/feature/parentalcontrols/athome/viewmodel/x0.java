package com.tplink.apps.feature.parentalcontrols.athome.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.parentalcontrols.athome.repository.g0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import q4.d;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class x0 implements e<AtHomeProfileDetailViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f37475a;

    /* renamed from: b  reason: collision with root package name */
    private final a<g0> f37476b;

    /* renamed from: c  reason: collision with root package name */
    private final a<d> f37477c;

    public x0(a<m0> aVar, a<g0> aVar2, a<d> aVar3) {
        this.f37475a = aVar;
        this.f37476b = aVar2;
        this.f37477c = aVar3;
    }

    public static x0 a(a<m0> aVar, a<g0> aVar2, a<d> aVar3) {
        return new x0(aVar, aVar2, aVar3);
    }

    public static AtHomeProfileDetailViewModel c(m0 m0Var, g0 g0Var, d dVar) {
        return new AtHomeProfileDetailViewModel(m0Var, g0Var, dVar);
    }

    /* renamed from: b */
    public AtHomeProfileDetailViewModel get() {
        return c(this.f37475a.get(), this.f37476b.get(), this.f37477c.get());
    }
}
