package com.tplink.apps.feature.smart.management.client.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class d implements e<PairingCodeViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f40398a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f40399b;

    public d(a<m0> aVar, a<k5.a> aVar2) {
        this.f40398a = aVar;
        this.f40399b = aVar2;
    }

    public static d a(a<m0> aVar, a<k5.a> aVar2) {
        return new d(aVar, aVar2);
    }

    public static PairingCodeViewModel c(m0 m0Var, k5.a aVar) {
        return new PairingCodeViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public PairingCodeViewModel get() {
        return c(this.f40398a.get(), this.f40399b.get());
    }
}
