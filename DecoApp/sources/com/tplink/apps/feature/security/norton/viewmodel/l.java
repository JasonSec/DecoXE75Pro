package com.tplink.apps.feature.security.norton.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.security.norton.repository.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class l implements e<NortonSecurityViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f40000a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c> f40001b;

    public l(a<m0> aVar, a<c> aVar2) {
        this.f40000a = aVar;
        this.f40001b = aVar2;
    }

    public static l a(a<m0> aVar, a<c> aVar2) {
        return new l(aVar, aVar2);
    }

    public static NortonSecurityViewModel c(m0 m0Var, c cVar) {
        return new NortonSecurityViewModel(m0Var, cVar);
    }

    /* renamed from: b */
    public NortonSecurityViewModel get() {
        return c(this.f40000a.get(), this.f40001b.get());
    }
}
