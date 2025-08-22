package com.tplink.apps.feature.nat.porttriggering.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class q implements e<PortTriggeringViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f33023a;

    /* renamed from: b  reason: collision with root package name */
    private final a<b6.a> f33024b;

    public q(a<m0> aVar, a<b6.a> aVar2) {
        this.f33023a = aVar;
        this.f33024b = aVar2;
    }

    public static q a(a<m0> aVar, a<b6.a> aVar2) {
        return new q(aVar, aVar2);
    }

    public static PortTriggeringViewModel c(m0 m0Var, b6.a aVar) {
        return new PortTriggeringViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public PortTriggeringViewModel get() {
        return c(this.f33023a.get(), this.f33024b.get());
    }
}
