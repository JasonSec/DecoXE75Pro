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
public final class o implements e<InternetIPv6HomeViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f31657a;

    /* renamed from: b  reason: collision with root package name */
    private final a<v4.a> f31658b;

    public o(a<m0> aVar, a<v4.a> aVar2) {
        this.f31657a = aVar;
        this.f31658b = aVar2;
    }

    public static o a(a<m0> aVar, a<v4.a> aVar2) {
        return new o(aVar, aVar2);
    }

    public static InternetIPv6HomeViewModel c(m0 m0Var, v4.a aVar) {
        return new InternetIPv6HomeViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public InternetIPv6HomeViewModel get() {
        return c(this.f31657a.get(), this.f31658b.get());
    }
}
