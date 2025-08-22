package com.tplink.apps.feature.ecomode.advanced.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class i1 implements e<PowerPeriodViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f30910a;

    public i1(a<m0> aVar) {
        this.f30910a = aVar;
    }

    public static i1 a(a<m0> aVar) {
        return new i1(aVar);
    }

    public static PowerPeriodViewModel c(m0 m0Var) {
        return new PowerPeriodViewModel(m0Var);
    }

    /* renamed from: b */
    public PowerPeriodViewModel get() {
        return c(this.f30910a.get());
    }
}
