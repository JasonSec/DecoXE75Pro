package com.tplink.apps.feature.nat.dmz.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class h implements e<DmzSettingViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f32552a;

    /* renamed from: b  reason: collision with root package name */
    private final a<x5.a> f32553b;

    public h(a<m0> aVar, a<x5.a> aVar2) {
        this.f32552a = aVar;
        this.f32553b = aVar2;
    }

    public static h a(a<m0> aVar, a<x5.a> aVar2) {
        return new h(aVar, aVar2);
    }

    public static DmzSettingViewModel c(m0 m0Var, x5.a aVar) {
        return new DmzSettingViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public DmzSettingViewModel get() {
        return c(this.f32552a.get(), this.f32553b.get());
    }
}
