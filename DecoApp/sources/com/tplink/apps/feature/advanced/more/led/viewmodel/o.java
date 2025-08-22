package com.tplink.apps.feature.advanced.more.led.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class o implements e<LedControlViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f30079a;

    /* renamed from: b  reason: collision with root package name */
    private final a<j4.a> f30080b;

    public o(a<m0> aVar, a<j4.a> aVar2) {
        this.f30079a = aVar;
        this.f30080b = aVar2;
    }

    public static o a(a<m0> aVar, a<j4.a> aVar2) {
        return new o(aVar, aVar2);
    }

    public static LedControlViewModel c(m0 m0Var, j4.a aVar) {
        return new LedControlViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public LedControlViewModel get() {
        return c(this.f30079a.get(), this.f30080b.get());
    }
}
