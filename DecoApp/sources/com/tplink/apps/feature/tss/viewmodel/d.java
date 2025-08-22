package com.tplink.apps.feature.tss.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.tss.repository.f;
import com.tplink.apps.data.tss.repository.h;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class d implements e<TssLocalDeviceViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f43533a;

    /* renamed from: b  reason: collision with root package name */
    private final a<f> f43534b;

    /* renamed from: c  reason: collision with root package name */
    private final a<h> f43535c;

    public d(a<m0> aVar, a<f> aVar2, a<h> aVar3) {
        this.f43533a = aVar;
        this.f43534b = aVar2;
        this.f43535c = aVar3;
    }

    public static d a(a<m0> aVar, a<f> aVar2, a<h> aVar3) {
        return new d(aVar, aVar2, aVar3);
    }

    public static TssLocalDeviceViewModel c(m0 m0Var, f fVar, h hVar) {
        return new TssLocalDeviceViewModel(m0Var, fVar, hVar);
    }

    /* renamed from: b */
    public TssLocalDeviceViewModel get() {
        return c(this.f43533a.get(), this.f43534b.get(), this.f43535c.get());
    }
}
