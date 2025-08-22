package com.tplink.apps.feature.advanced.more.firewall.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class c implements e<FirewallViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f30011a;

    /* renamed from: b  reason: collision with root package name */
    private final a<i4.a> f30012b;

    public c(a<m0> aVar, a<i4.a> aVar2) {
        this.f30011a = aVar;
        this.f30012b = aVar2;
    }

    public static c a(a<m0> aVar, a<i4.a> aVar2) {
        return new c(aVar, aVar2);
    }

    public static FirewallViewModel c(m0 m0Var, i4.a aVar) {
        return new FirewallViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public FirewallViewModel get() {
        return c(this.f30011a.get(), this.f30012b.get());
    }
}
