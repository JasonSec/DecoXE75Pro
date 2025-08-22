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
public final class g implements e<LanIpViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f32312a;

    /* renamed from: b  reason: collision with root package name */
    private final a<q5.a> f32313b;

    public g(a<m0> aVar, a<q5.a> aVar2) {
        this.f32312a = aVar;
        this.f32313b = aVar2;
    }

    public static g a(a<m0> aVar, a<q5.a> aVar2) {
        return new g(aVar, aVar2);
    }

    public static LanIpViewModel c(m0 m0Var, q5.a aVar) {
        return new LanIpViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public LanIpViewModel get() {
        return c(this.f32312a.get(), this.f32313b.get());
    }
}
