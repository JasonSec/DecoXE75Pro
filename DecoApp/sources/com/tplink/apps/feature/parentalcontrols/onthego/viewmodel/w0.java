package com.tplink.apps.feature.parentalcontrols.onthego.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.parentalcontrols.onthego.repository.v0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class w0 implements e<OnTheGoProfileViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f38183a;

    /* renamed from: b  reason: collision with root package name */
    private final a<v0> f38184b;

    public w0(a<m0> aVar, a<v0> aVar2) {
        this.f38183a = aVar;
        this.f38184b = aVar2;
    }

    public static w0 a(a<m0> aVar, a<v0> aVar2) {
        return new w0(aVar, aVar2);
    }

    public static OnTheGoProfileViewModel c(m0 m0Var, v0 v0Var) {
        return new OnTheGoProfileViewModel(m0Var, v0Var);
    }

    /* renamed from: b */
    public OnTheGoProfileViewModel get() {
        return c(this.f38183a.get(), this.f38184b.get());
    }
}
