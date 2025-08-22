package com.tplink.apps.feature.advanced.more.afc.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class o implements e<AfcViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f29958a;

    /* renamed from: b  reason: collision with root package name */
    private final a<g4.a> f29959b;

    public o(a<m0> aVar, a<g4.a> aVar2) {
        this.f29958a = aVar;
        this.f29959b = aVar2;
    }

    public static o a(a<m0> aVar, a<g4.a> aVar2) {
        return new o(aVar, aVar2);
    }

    public static AfcViewModel c(m0 m0Var, g4.a aVar) {
        return new AfcViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public AfcViewModel get() {
        return c(this.f29958a.get(), this.f29959b.get());
    }
}
