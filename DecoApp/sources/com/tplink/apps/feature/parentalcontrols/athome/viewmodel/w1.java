package com.tplink.apps.feature.parentalcontrols.athome.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.parentalcontrols.athome.repository.f0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import q4.d;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class w1 implements e<AtHomeProfileInsightsViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f37467a;

    /* renamed from: b  reason: collision with root package name */
    private final a<f0> f37468b;

    /* renamed from: c  reason: collision with root package name */
    private final a<d> f37469c;

    public w1(a<m0> aVar, a<f0> aVar2, a<d> aVar3) {
        this.f37467a = aVar;
        this.f37468b = aVar2;
        this.f37469c = aVar3;
    }

    public static w1 a(a<m0> aVar, a<f0> aVar2, a<d> aVar3) {
        return new w1(aVar, aVar2, aVar3);
    }

    public static AtHomeProfileInsightsViewModel c(m0 m0Var, f0 f0Var, d dVar) {
        return new AtHomeProfileInsightsViewModel(m0Var, f0Var, dVar);
    }

    /* renamed from: b */
    public AtHomeProfileInsightsViewModel get() {
        return c(this.f37467a.get(), this.f37468b.get(), this.f37469c.get());
    }
}
