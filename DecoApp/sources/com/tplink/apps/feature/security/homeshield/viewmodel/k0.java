package com.tplink.apps.feature.security.homeshield.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.security.homeshield.repository.l0;
import com.tplink.apps.data.security.homeshield.repository.n0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class k0 implements e<AntivirusSecurityDetailViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f39562a;

    /* renamed from: b  reason: collision with root package name */
    private final a<l0> f39563b;

    /* renamed from: c  reason: collision with root package name */
    private final a<q4.a> f39564c;

    /* renamed from: d  reason: collision with root package name */
    private final a<n0> f39565d;

    public k0(a<m0> aVar, a<l0> aVar2, a<q4.a> aVar3, a<n0> aVar4) {
        this.f39562a = aVar;
        this.f39563b = aVar2;
        this.f39564c = aVar3;
        this.f39565d = aVar4;
    }

    public static k0 a(a<m0> aVar, a<l0> aVar2, a<q4.a> aVar3, a<n0> aVar4) {
        return new k0(aVar, aVar2, aVar3, aVar4);
    }

    public static AntivirusSecurityDetailViewModel c(m0 m0Var, l0 l0Var, q4.a aVar, n0 n0Var) {
        return new AntivirusSecurityDetailViewModel(m0Var, l0Var, aVar, n0Var);
    }

    /* renamed from: b */
    public AntivirusSecurityDetailViewModel get() {
        return c(this.f39562a.get(), this.f39563b.get(), this.f39564c.get(), this.f39565d.get());
    }
}
