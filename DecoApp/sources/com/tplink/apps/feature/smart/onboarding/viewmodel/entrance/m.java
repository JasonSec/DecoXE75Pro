package com.tplink.apps.feature.smart.onboarding.viewmodel.entrance;

import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.onboarding.repository.c0;
import com.tplink.apps.data.iot.onboarding.repository.d0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import k5.b;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class m implements e<IoTProductBrandSelectViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42062a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f42063b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f42064c;

    /* renamed from: d  reason: collision with root package name */
    private final a<c0> f42065d;

    /* renamed from: e  reason: collision with root package name */
    private final a<d0> f42066e;

    public m(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3, a<c0> aVar4, a<d0> aVar5) {
        this.f42062a = aVar;
        this.f42063b = aVar2;
        this.f42064c = aVar3;
        this.f42065d = aVar4;
        this.f42066e = aVar5;
    }

    public static m a(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3, a<c0> aVar4, a<d0> aVar5) {
        return new m(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static IoTProductBrandSelectViewModel c(m0 m0Var, k5.a aVar, b bVar, c0 c0Var, d0 d0Var) {
        return new IoTProductBrandSelectViewModel(m0Var, aVar, bVar, c0Var, d0Var);
    }

    /* renamed from: b */
    public IoTProductBrandSelectViewModel get() {
        return c(this.f42062a.get(), this.f42063b.get(), this.f42064c.get(), this.f42065d.get(), this.f42066e.get());
    }
}
