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
public final class f1 implements e<EcoTimeSyncViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f30902a;

    public f1(a<m0> aVar) {
        this.f30902a = aVar;
    }

    public static f1 a(a<m0> aVar) {
        return new f1(aVar);
    }

    public static EcoTimeSyncViewModel c(m0 m0Var) {
        return new EcoTimeSyncViewModel(m0Var);
    }

    /* renamed from: b */
    public EcoTimeSyncViewModel get() {
        return c(this.f30902a.get());
    }
}
