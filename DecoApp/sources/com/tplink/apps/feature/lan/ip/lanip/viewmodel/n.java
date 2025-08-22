package com.tplink.apps.feature.lan.ip.lanip.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class n implements e<LanSettingsViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f32319a;

    /* renamed from: b  reason: collision with root package name */
    private final a<q5.a> f32320b;

    public n(a<m0> aVar, a<q5.a> aVar2) {
        this.f32319a = aVar;
        this.f32320b = aVar2;
    }

    public static n a(a<m0> aVar, a<q5.a> aVar2) {
        return new n(aVar, aVar2);
    }

    public static LanSettingsViewModel c(m0 m0Var, q5.a aVar) {
        return new LanSettingsViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public LanSettingsViewModel get() {
        return c(this.f32319a.get(), this.f32320b.get());
    }
}
