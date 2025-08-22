package com.tplink.apps.feature.parentalcontrols.onthego.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.parentalcontrols.athome.repository.f0;
import com.tplink.apps.data.parentalcontrols.onthego.repository.v0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import q4.d;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class d0 implements e<OnTheGoProfileInsightsViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f38136a;

    /* renamed from: b  reason: collision with root package name */
    private final a<f0> f38137b;

    /* renamed from: c  reason: collision with root package name */
    private final a<d> f38138c;

    /* renamed from: d  reason: collision with root package name */
    private final a<v0> f38139d;

    public d0(a<m0> aVar, a<f0> aVar2, a<d> aVar3, a<v0> aVar4) {
        this.f38136a = aVar;
        this.f38137b = aVar2;
        this.f38138c = aVar3;
        this.f38139d = aVar4;
    }

    public static d0 a(a<m0> aVar, a<f0> aVar2, a<d> aVar3, a<v0> aVar4) {
        return new d0(aVar, aVar2, aVar3, aVar4);
    }

    public static OnTheGoProfileInsightsViewModel c(m0 m0Var, f0 f0Var, d dVar, v0 v0Var) {
        return new OnTheGoProfileInsightsViewModel(m0Var, f0Var, dVar, v0Var);
    }

    /* renamed from: b */
    public OnTheGoProfileInsightsViewModel get() {
        return c(this.f38136a.get(), this.f38137b.get(), this.f38138c.get(), this.f38139d.get());
    }
}
