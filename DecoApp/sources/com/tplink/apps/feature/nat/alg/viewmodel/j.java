package com.tplink.apps.feature.nat.alg.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class j implements e<AlgViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f32486a;

    /* renamed from: b  reason: collision with root package name */
    private final a<v5.a> f32487b;

    public j(a<m0> aVar, a<v5.a> aVar2) {
        this.f32486a = aVar;
        this.f32487b = aVar2;
    }

    public static j a(a<m0> aVar, a<v5.a> aVar2) {
        return new j(aVar, aVar2);
    }

    public static AlgViewModel c(m0 m0Var, v5.a aVar) {
        return new AlgViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public AlgViewModel get() {
        return c(this.f32486a.get(), this.f32487b.get());
    }
}
