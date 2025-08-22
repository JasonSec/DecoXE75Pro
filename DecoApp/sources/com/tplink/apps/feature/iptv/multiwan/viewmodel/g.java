package com.tplink.apps.feature.iptv.multiwan.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata({"javax.inject.Named"})
public final class g implements e<IPTVMultiWanProfileViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f31835a;

    /* renamed from: b  reason: collision with root package name */
    private final a<u4.a> f31836b;

    public g(a<m0> aVar, a<u4.a> aVar2) {
        this.f31835a = aVar;
        this.f31836b = aVar2;
    }

    public static g a(a<m0> aVar, a<u4.a> aVar2) {
        return new g(aVar, aVar2);
    }

    public static IPTVMultiWanProfileViewModel c(m0 m0Var, u4.a aVar) {
        return new IPTVMultiWanProfileViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public IPTVMultiWanProfileViewModel get() {
        return c(this.f31835a.get(), this.f31836b.get());
    }
}
