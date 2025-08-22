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
public final class r implements e<DpiQosCreateViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f38751a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k6.a> f38752b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f38753c;

    public r(a<m0> aVar, a<k6.a> aVar2, a<b> aVar3) {
        this.f38751a = aVar;
        this.f38752b = aVar2;
        this.f38753c = aVar3;
    }

    public static r a(a<m0> aVar, a<k6.a> aVar2, a<b> aVar3) {
        return new r(aVar, aVar2, aVar3);
    }

    public static DpiQosCreateViewModel c(m0 m0Var, k6.a aVar, b bVar) {
        return new DpiQosCreateViewModel(m0Var, aVar, bVar);
    }

    /* renamed from: b */
    public DpiQosCreateViewModel get() {
        return c(this.f38751a.get(), this.f38752b.get(), this.f38753c.get());
    }
}
