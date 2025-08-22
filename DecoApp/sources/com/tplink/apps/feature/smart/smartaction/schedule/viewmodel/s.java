package com.tplink.apps.feature.smart.smartaction.schedule.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import k5.b;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class s implements e<SmartClientScheduleViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42702a;

    /* renamed from: b  reason: collision with root package name */
    private final a<p6.a> f42703b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f42704c;

    public s(a<m0> aVar, a<p6.a> aVar2, a<b> aVar3) {
        this.f42702a = aVar;
        this.f42703b = aVar2;
        this.f42704c = aVar3;
    }

    public static s a(a<m0> aVar, a<p6.a> aVar2, a<b> aVar3) {
        return new s(aVar, aVar2, aVar3);
    }

    public static SmartClientScheduleViewModel c(m0 m0Var, p6.a aVar, b bVar) {
        return new SmartClientScheduleViewModel(m0Var, aVar, bVar);
    }

    /* renamed from: b */
    public SmartClientScheduleViewModel get() {
        return c(this.f42702a.get(), this.f42703b.get(), this.f42704c.get());
    }
}
