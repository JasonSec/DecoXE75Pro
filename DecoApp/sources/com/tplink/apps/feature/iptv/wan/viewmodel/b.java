package com.tplink.apps.feature.iptv.wan.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class b implements e<IPTVViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f31924a;

    /* renamed from: b  reason: collision with root package name */
    private final a<o5.a> f31925b;

    public b(a<m0> aVar, a<o5.a> aVar2) {
        this.f31924a = aVar;
        this.f31925b = aVar2;
    }

    public static b a(a<m0> aVar, a<o5.a> aVar2) {
        return new b(aVar, aVar2);
    }

    public static IPTVViewModel c(m0 m0Var, o5.a aVar) {
        return new IPTVViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public IPTVViewModel get() {
        return c(this.f31924a.get(), this.f31925b.get());
    }
}
