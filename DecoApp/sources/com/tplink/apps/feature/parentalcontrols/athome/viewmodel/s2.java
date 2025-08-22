package com.tplink.apps.feature.parentalcontrols.athome.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import q4.d;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class s2 implements e<ParentControlFamilyTimeViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f37425a;

    /* renamed from: b  reason: collision with root package name */
    private final a<com.tplink.apps.data.parentalcontrols.athome.repository.a> f37426b;

    /* renamed from: c  reason: collision with root package name */
    private final a<d> f37427c;

    public s2(a<m0> aVar, a<com.tplink.apps.data.parentalcontrols.athome.repository.a> aVar2, a<d> aVar3) {
        this.f37425a = aVar;
        this.f37426b = aVar2;
        this.f37427c = aVar3;
    }

    public static s2 a(a<m0> aVar, a<com.tplink.apps.data.parentalcontrols.athome.repository.a> aVar2, a<d> aVar3) {
        return new s2(aVar, aVar2, aVar3);
    }

    public static ParentControlFamilyTimeViewModel c(m0 m0Var, com.tplink.apps.data.parentalcontrols.athome.repository.a aVar, d dVar) {
        return new ParentControlFamilyTimeViewModel(m0Var, aVar, dVar);
    }

    /* renamed from: b */
    public ParentControlFamilyTimeViewModel get() {
        return c(this.f37425a.get(), this.f37426b.get(), this.f37427c.get());
    }
}
