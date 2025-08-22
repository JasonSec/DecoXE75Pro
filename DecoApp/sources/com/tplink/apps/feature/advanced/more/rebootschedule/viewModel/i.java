package com.tplink.apps.feature.advanced.more.rebootschedule.viewModel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class i implements e<RebootScheduleViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f30275a;

    /* renamed from: b  reason: collision with root package name */
    private final a<o4.a> f30276b;

    public i(a<m0> aVar, a<o4.a> aVar2) {
        this.f30275a = aVar;
        this.f30276b = aVar2;
    }

    public static i a(a<m0> aVar, a<o4.a> aVar2) {
        return new i(aVar, aVar2);
    }

    public static RebootScheduleViewModel c(m0 m0Var, o4.a aVar) {
        return new RebootScheduleViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public RebootScheduleViewModel get() {
        return c(this.f30275a.get(), this.f30276b.get());
    }
}
