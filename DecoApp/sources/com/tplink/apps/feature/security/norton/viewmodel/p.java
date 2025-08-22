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
public final class p implements e<NortonTabViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f40008a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c> f40009b;

    public p(a<m0> aVar, a<c> aVar2) {
        this.f40008a = aVar;
        this.f40009b = aVar2;
    }

    public static p a(a<m0> aVar, a<c> aVar2) {
        return new p(aVar, aVar2);
    }

    public static NortonTabViewModel c(m0 m0Var, c cVar) {
        return new NortonTabViewModel(m0Var, cVar);
    }

    /* renamed from: b */
    public NortonTabViewModel get() {
        return c(this.f40008a.get(), this.f40009b.get());
    }
}
