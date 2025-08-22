package com.tplink.apps.feature.nat.addressreservation.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class q implements e<AddressReservationViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f32459a;

    /* renamed from: b  reason: collision with root package name */
    private final a<t5.a> f32460b;

    public q(a<m0> aVar, a<t5.a> aVar2) {
        this.f32459a = aVar;
        this.f32460b = aVar2;
    }

    public static q a(a<m0> aVar, a<t5.a> aVar2) {
        return new q(aVar, aVar2);
    }

    public static AddressReservationViewModel c(m0 m0Var, t5.a aVar) {
        return new AddressReservationViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public AddressReservationViewModel get() {
        return c(this.f32459a.get(), this.f32460b.get());
    }
}
