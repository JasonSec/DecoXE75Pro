package com.tplink.apps.feature.security.homeshield.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.security.homeshield.repository.l0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class q1 implements e<AntivirusSecurityViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f39584a;

    /* renamed from: b  reason: collision with root package name */
    private final a<l0> f39585b;

    /* renamed from: c  reason: collision with root package name */
    private final a<com.tplink.apps.data.security.homeshield.repository.m0> f39586c;

    /* renamed from: d  reason: collision with root package name */
    private final a<q4.a> f39587d;

    public q1(a<m0> aVar, a<l0> aVar2, a<com.tplink.apps.data.security.homeshield.repository.m0> aVar3, a<q4.a> aVar4) {
        this.f39584a = aVar;
        this.f39585b = aVar2;
        this.f39586c = aVar3;
        this.f39587d = aVar4;
    }

    public static q1 a(a<m0> aVar, a<l0> aVar2, a<com.tplink.apps.data.security.homeshield.repository.m0> aVar3, a<q4.a> aVar4) {
        return new q1(aVar, aVar2, aVar3, aVar4);
    }

    public static AntivirusSecurityViewModel c(m0 m0Var, l0 l0Var, com.tplink.apps.data.security.homeshield.repository.m0 m0Var2, q4.a aVar) {
        return new AntivirusSecurityViewModel(m0Var, l0Var, m0Var2, aVar);
    }

    /* renamed from: b */
    public AntivirusSecurityViewModel get() {
        return c(this.f39584a.get(), this.f39585b.get(), this.f39586c.get(), this.f39587d.get());
    }
}
