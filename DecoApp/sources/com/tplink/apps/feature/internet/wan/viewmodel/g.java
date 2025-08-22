package com.tplink.apps.feature.internet.wan.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class g implements e<InternetIPv4HomeViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f31649a;

    /* renamed from: b  reason: collision with root package name */
    private final a<v4.a> f31650b;

    public g(a<m0> aVar, a<v4.a> aVar2) {
        this.f31649a = aVar;
        this.f31650b = aVar2;
    }

    public static g a(a<m0> aVar, a<v4.a> aVar2) {
        return new g(aVar, aVar2);
    }

    public static InternetIPv4HomeViewModel c(m0 m0Var, v4.a aVar) {
        return new InternetIPv4HomeViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public InternetIPv4HomeViewModel get() {
        return c(this.f31649a.get(), this.f31650b.get());
    }
}
