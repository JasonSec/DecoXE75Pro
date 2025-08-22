package com.tplink.apps.feature.iptv.multiwan.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class a implements e<IPTVMultiWanParamViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<m0> f31830a;

    public a(sl.a<m0> aVar) {
        this.f31830a = aVar;
    }

    public static a a(sl.a<m0> aVar) {
        return new a(aVar);
    }

    public static IPTVMultiWanParamViewModel c(m0 m0Var) {
        return new IPTVMultiWanParamViewModel(m0Var);
    }

    /* renamed from: b */
    public IPTVMultiWanParamViewModel get() {
        return c(this.f31830a.get());
    }
}
