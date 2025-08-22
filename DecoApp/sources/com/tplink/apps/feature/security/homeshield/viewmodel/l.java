package com.tplink.apps.feature.security.homeshield.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import q4.c;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class l implements e<AntivirusAllowListViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f39567a;

    /* renamed from: b  reason: collision with root package name */
    private final a<com.tplink.apps.data.security.homeshield.repository.m0> f39568b;

    /* renamed from: c  reason: collision with root package name */
    private final a<q4.a> f39569c;

    /* renamed from: d  reason: collision with root package name */
    private final a<c> f39570d;

    public l(a<m0> aVar, a<com.tplink.apps.data.security.homeshield.repository.m0> aVar2, a<q4.a> aVar3, a<c> aVar4) {
        this.f39567a = aVar;
        this.f39568b = aVar2;
        this.f39569c = aVar3;
        this.f39570d = aVar4;
    }

    public static l a(a<m0> aVar, a<com.tplink.apps.data.security.homeshield.repository.m0> aVar2, a<q4.a> aVar3, a<c> aVar4) {
        return new l(aVar, aVar2, aVar3, aVar4);
    }

    public static AntivirusAllowListViewModel c(m0 m0Var, com.tplink.apps.data.security.homeshield.repository.m0 m0Var2, q4.a aVar, c cVar) {
        return new AntivirusAllowListViewModel(m0Var, m0Var2, aVar, cVar);
    }

    /* renamed from: b */
    public AntivirusAllowListViewModel get() {
        return c(this.f39567a.get(), this.f39568b.get(), this.f39569c.get(), this.f39570d.get());
    }
}
