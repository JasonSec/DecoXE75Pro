package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.onboarding.repository.c0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import k5.b;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class g3 implements e<IotWhiteListAddViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42090a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f42091b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f42092c;

    /* renamed from: d  reason: collision with root package name */
    private final a<c0> f42093d;

    public g3(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3, a<c0> aVar4) {
        this.f42090a = aVar;
        this.f42091b = aVar2;
        this.f42092c = aVar3;
        this.f42093d = aVar4;
    }

    public static g3 a(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3, a<c0> aVar4) {
        return new g3(aVar, aVar2, aVar3, aVar4);
    }

    public static IotWhiteListAddViewModel c(m0 m0Var, k5.a aVar, b bVar, c0 c0Var) {
        return new IotWhiteListAddViewModel(m0Var, aVar, bVar, c0Var);
    }

    /* renamed from: b */
    public IotWhiteListAddViewModel get() {
        return c(this.f42090a.get(), this.f42091b.get(), this.f42092c.get(), this.f42093d.get());
    }
}
