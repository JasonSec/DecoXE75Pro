package com.tplink.apps.feature.smart.smartaction.automation.viewmodel;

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
public final class o implements e<SmartAutomationViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42477a;

    /* renamed from: b  reason: collision with root package name */
    private final a<p6.a> f42478b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f42479c;

    public o(a<m0> aVar, a<p6.a> aVar2, a<b> aVar3) {
        this.f42477a = aVar;
        this.f42478b = aVar2;
        this.f42479c = aVar3;
    }

    public static o a(a<m0> aVar, a<p6.a> aVar2, a<b> aVar3) {
        return new o(aVar, aVar2, aVar3);
    }

    public static SmartAutomationViewModel c(m0 m0Var, p6.a aVar, b bVar) {
        return new SmartAutomationViewModel(m0Var, aVar, bVar);
    }

    /* renamed from: b */
    public SmartAutomationViewModel get() {
        return c(this.f42477a.get(), this.f42478b.get(), this.f42479c.get());
    }
}
