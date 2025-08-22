package com.tplink.apps.feature.ecomode.general.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class o implements e<EcoModeGeneralViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f31275a;

    /* renamed from: b  reason: collision with root package name */
    private final a<s4.a> f31276b;

    public o(a<m0> aVar, a<s4.a> aVar2) {
        this.f31275a = aVar;
        this.f31276b = aVar2;
    }

    public static o a(a<m0> aVar, a<s4.a> aVar2) {
        return new o(aVar, aVar2);
    }

    public static EcoModeGeneralViewModel c(m0 m0Var, s4.a aVar) {
        return new EcoModeGeneralViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public EcoModeGeneralViewModel get() {
        return c(this.f31275a.get(), this.f31276b.get());
    }
}
