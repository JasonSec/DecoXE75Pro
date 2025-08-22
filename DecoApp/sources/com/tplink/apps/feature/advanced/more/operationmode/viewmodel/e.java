package com.tplink.apps.feature.advanced.more.operationmode.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class e implements dagger.internal.e<OperationModeViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f30195a;

    /* renamed from: b  reason: collision with root package name */
    private final a<m4.a> f30196b;

    public e(a<m0> aVar, a<m4.a> aVar2) {
        this.f30195a = aVar;
        this.f30196b = aVar2;
    }

    public static e a(a<m0> aVar, a<m4.a> aVar2) {
        return new e(aVar, aVar2);
    }

    public static OperationModeViewModel c(m0 m0Var, m4.a aVar) {
        return new OperationModeViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public OperationModeViewModel get() {
        return c(this.f30195a.get(), this.f30196b.get());
    }
}
