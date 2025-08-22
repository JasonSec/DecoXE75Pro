package com.tplink.apps.feature.ecomode.general.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class a implements e<EcoModeGeneralCardViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<m0> f31261a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<s4.a> f31262b;

    public a(sl.a<m0> aVar, sl.a<s4.a> aVar2) {
        this.f31261a = aVar;
        this.f31262b = aVar2;
    }

    public static a a(sl.a<m0> aVar, sl.a<s4.a> aVar2) {
        return new a(aVar, aVar2);
    }

    public static EcoModeGeneralCardViewModel c(m0 m0Var, s4.a aVar) {
        return new EcoModeGeneralCardViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public EcoModeGeneralCardViewModel get() {
        return c(this.f31261a.get(), this.f31262b.get());
    }
}
