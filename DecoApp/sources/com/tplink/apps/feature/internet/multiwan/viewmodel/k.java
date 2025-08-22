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
public final class k implements e<InternetProfileListViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f31332a;

    /* renamed from: b  reason: collision with root package name */
    private final a<u4.a> f31333b;

    public k(a<m0> aVar, a<u4.a> aVar2) {
        this.f31332a = aVar;
        this.f31333b = aVar2;
    }

    public static k a(a<m0> aVar, a<u4.a> aVar2) {
        return new k(aVar, aVar2);
    }

    public static InternetProfileListViewModel c(m0 m0Var, u4.a aVar) {
        return new InternetProfileListViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public InternetProfileListViewModel get() {
        return c(this.f31332a.get(), this.f31333b.get());
    }
}
