package com.tplink.apps.feature.voip.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata({"javax.inject.Named"})
public final class i implements e<VoIPProfileListViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f43607a;

    /* renamed from: b  reason: collision with root package name */
    private final a<z6.a> f43608b;

    /* renamed from: c  reason: collision with root package name */
    private final a<u4.a> f43609c;

    public i(a<m0> aVar, a<z6.a> aVar2, a<u4.a> aVar3) {
        this.f43607a = aVar;
        this.f43608b = aVar2;
        this.f43609c = aVar3;
    }

    public static i a(a<m0> aVar, a<z6.a> aVar2, a<u4.a> aVar3) {
        return new i(aVar, aVar2, aVar3);
    }

    public static VoIPProfileListViewModel c(m0 m0Var, z6.a aVar, u4.a aVar2) {
        return new VoIPProfileListViewModel(m0Var, aVar, aVar2);
    }

    /* renamed from: b */
    public VoIPProfileListViewModel get() {
        return c(this.f43607a.get(), this.f43608b.get(), this.f43609c.get());
    }
}
