package com.tplink.apps.feature.security.norton.viewmodel;

import com.tplink.apps.data.security.norton.repository.g;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class m0 implements e<PublicIpLookupViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<androidx.lifecycle.m0> f40003a;

    /* renamed from: b  reason: collision with root package name */
    private final a<g> f40004b;

    public m0(a<androidx.lifecycle.m0> aVar, a<g> aVar2) {
        this.f40003a = aVar;
        this.f40004b = aVar2;
    }

    public static m0 a(a<androidx.lifecycle.m0> aVar, a<g> aVar2) {
        return new m0(aVar, aVar2);
    }

    public static PublicIpLookupViewModel c(androidx.lifecycle.m0 m0Var, g gVar) {
        return new PublicIpLookupViewModel(m0Var, gVar);
    }

    /* renamed from: b */
    public PublicIpLookupViewModel get() {
        return c(this.f40003a.get(), this.f40004b.get());
    }
}
