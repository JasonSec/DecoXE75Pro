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
public final class t implements e<IPTVMultiWanViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f31848a;

    /* renamed from: b  reason: collision with root package name */
    private final a<o5.a> f31849b;

    /* renamed from: c  reason: collision with root package name */
    private final a<u4.a> f31850c;

    public t(a<m0> aVar, a<o5.a> aVar2, a<u4.a> aVar3) {
        this.f31848a = aVar;
        this.f31849b = aVar2;
        this.f31850c = aVar3;
    }

    public static t a(a<m0> aVar, a<o5.a> aVar2, a<u4.a> aVar3) {
        return new t(aVar, aVar2, aVar3);
    }

    public static IPTVMultiWanViewModel c(m0 m0Var, o5.a aVar, u4.a aVar2) {
        return new IPTVMultiWanViewModel(m0Var, aVar, aVar2);
    }

    /* renamed from: b */
    public IPTVMultiWanViewModel get() {
        return c(this.f31848a.get(), this.f31849b.get(), this.f31850c.get());
    }
}
