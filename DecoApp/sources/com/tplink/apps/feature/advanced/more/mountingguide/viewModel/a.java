package com.tplink.apps.feature.advanced.more.mountingguide.viewModel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class a implements e<MountGuideViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<m0> f30154a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<k4.a> f30155b;

    public a(sl.a<m0> aVar, sl.a<k4.a> aVar2) {
        this.f30154a = aVar;
        this.f30155b = aVar2;
    }

    public static a a(sl.a<m0> aVar, sl.a<k4.a> aVar2) {
        return new a(aVar, aVar2);
    }

    public static MountGuideViewModel c(m0 m0Var, k4.a aVar) {
        return new MountGuideViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public MountGuideViewModel get() {
        return c(this.f30154a.get(), this.f30155b.get());
    }
}
