package com.tplink.apps.feature.tss.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.tss.repository.c;
import com.tplink.apps.data.tss.repository.h;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class a implements e<TssCloudDeviceViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<m0> f43529a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<c> f43530b;

    /* renamed from: c  reason: collision with root package name */
    private final sl.a<h> f43531c;

    public a(sl.a<m0> aVar, sl.a<c> aVar2, sl.a<h> aVar3) {
        this.f43529a = aVar;
        this.f43530b = aVar2;
        this.f43531c = aVar3;
    }

    public static a a(sl.a<m0> aVar, sl.a<c> aVar2, sl.a<h> aVar3) {
        return new a(aVar, aVar2, aVar3);
    }

    public static TssCloudDeviceViewModel c(m0 m0Var, c cVar, h hVar) {
        return new TssCloudDeviceViewModel(m0Var, cVar, hVar);
    }

    /* renamed from: b */
    public TssCloudDeviceViewModel get() {
        return c(this.f43529a.get(), this.f43530b.get(), this.f43531c.get());
    }
}
