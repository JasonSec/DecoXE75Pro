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
public final class h implements e<PortTriggeringEditViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f33014a;

    /* renamed from: b  reason: collision with root package name */
    private final a<b6.a> f33015b;

    public h(a<m0> aVar, a<b6.a> aVar2) {
        this.f33014a = aVar;
        this.f33015b = aVar2;
    }

    public static h a(a<m0> aVar, a<b6.a> aVar2) {
        return new h(aVar, aVar2);
    }

    public static PortTriggeringEditViewModel c(m0 m0Var, b6.a aVar) {
        return new PortTriggeringEditViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public PortTriggeringEditViewModel get() {
        return c(this.f33014a.get(), this.f33015b.get());
    }
}
