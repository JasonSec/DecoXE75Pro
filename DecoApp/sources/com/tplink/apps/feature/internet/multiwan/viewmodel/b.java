package com.tplink.apps.feature.internet.multiwan.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata({"javax.inject.Named"})
public final class b implements e<InternetMultiWanConnectionViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f31323a;

    /* renamed from: b  reason: collision with root package name */
    private final a<u4.a> f31324b;

    public b(a<m0> aVar, a<u4.a> aVar2) {
        this.f31323a = aVar;
        this.f31324b = aVar2;
    }

    public static b a(a<m0> aVar, a<u4.a> aVar2) {
        return new b(aVar, aVar2);
    }

    public static InternetMultiWanConnectionViewModel c(m0 m0Var, u4.a aVar) {
        return new InternetMultiWanConnectionViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public InternetMultiWanConnectionViewModel get() {
        return c(this.f31323a.get(), this.f31324b.get());
    }
}
