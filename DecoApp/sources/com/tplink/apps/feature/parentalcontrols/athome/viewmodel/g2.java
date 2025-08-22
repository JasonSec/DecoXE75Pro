package com.tplink.apps.feature.parentalcontrols.athome.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.parentalcontrols.athome.repository.f0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import q4.d;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class g2 implements e<AtHomeProfileViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f37354a;

    /* renamed from: b  reason: collision with root package name */
    private final a<f0> f37355b;

    /* renamed from: c  reason: collision with root package name */
    private final a<d> f37356c;

    public g2(a<m0> aVar, a<f0> aVar2, a<d> aVar3) {
        this.f37354a = aVar;
        this.f37355b = aVar2;
        this.f37356c = aVar3;
    }

    public static g2 a(a<m0> aVar, a<f0> aVar2, a<d> aVar3) {
        return new g2(aVar, aVar2, aVar3);
    }

    public static AtHomeProfileViewModel c(m0 m0Var, f0 f0Var, d dVar) {
        return new AtHomeProfileViewModel(m0Var, f0Var, dVar);
    }

    /* renamed from: b */
    public AtHomeProfileViewModel get() {
        return c(this.f37354a.get(), this.f37355b.get(), this.f37356c.get());
    }
}
