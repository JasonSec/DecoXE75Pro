package com.tplink.apps.feature.qos.dpi.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class u implements e<DpiQosModifyViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f38755a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k6.a> f38756b;

    public u(a<m0> aVar, a<k6.a> aVar2) {
        this.f38755a = aVar;
        this.f38756b = aVar2;
    }

    public static u a(a<m0> aVar, a<k6.a> aVar2) {
        return new u(aVar, aVar2);
    }

    public static DpiQosModifyViewModel c(m0 m0Var, k6.a aVar) {
        return new DpiQosModifyViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public DpiQosModifyViewModel get() {
        return c(this.f38755a.get(), this.f38756b.get());
    }
}
