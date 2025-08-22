package com.tplink.apps.feature.parentalcontrols.onthego.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.parentalcontrols.athome.repository.g0;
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
public final class x implements e<OnTheGoProfileDetailViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f38185a;

    /* renamed from: b  reason: collision with root package name */
    private final a<g0> f38186b;

    /* renamed from: c  reason: collision with root package name */
    private final a<d> f38187c;

    /* renamed from: d  reason: collision with root package name */
    private final a<v0> f38188d;

    public x(a<m0> aVar, a<g0> aVar2, a<d> aVar3, a<v0> aVar4) {
        this.f38185a = aVar;
        this.f38186b = aVar2;
        this.f38187c = aVar3;
        this.f38188d = aVar4;
    }

    public static x a(a<m0> aVar, a<g0> aVar2, a<d> aVar3, a<v0> aVar4) {
        return new x(aVar, aVar2, aVar3, aVar4);
    }

    public static OnTheGoProfileDetailViewModel c(m0 m0Var, g0 g0Var, d dVar, v0 v0Var) {
        return new OnTheGoProfileDetailViewModel(m0Var, g0Var, dVar, v0Var);
    }

    /* renamed from: b */
    public OnTheGoProfileDetailViewModel get() {
        return c(this.f38185a.get(), this.f38186b.get(), this.f38187c.get(), this.f38188d.get());
    }
}
