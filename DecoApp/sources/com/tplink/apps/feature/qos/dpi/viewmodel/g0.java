package com.tplink.apps.feature.qos.dpi.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import q4.b;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class g0 implements e<DpiQosViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f38737a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k6.a> f38738b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f38739c;

    public g0(a<m0> aVar, a<k6.a> aVar2, a<b> aVar3) {
        this.f38737a = aVar;
        this.f38738b = aVar2;
        this.f38739c = aVar3;
    }

    public static g0 a(a<m0> aVar, a<k6.a> aVar2, a<b> aVar3) {
        return new g0(aVar, aVar2, aVar3);
    }

    public static DpiQosViewModel c(m0 m0Var, k6.a aVar, b bVar) {
        return new DpiQosViewModel(m0Var, aVar, bVar);
    }

    /* renamed from: b */
    public DpiQosViewModel get() {
        return c(this.f38737a.get(), this.f38738b.get(), this.f38739c.get());
    }
}
