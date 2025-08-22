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
public final class y2 implements e<ParentControlProfileUpdateViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f37483a;

    /* renamed from: b  reason: collision with root package name */
    private final a<f0> f37484b;

    /* renamed from: c  reason: collision with root package name */
    private final a<d> f37485c;

    public y2(a<m0> aVar, a<f0> aVar2, a<d> aVar3) {
        this.f37483a = aVar;
        this.f37484b = aVar2;
        this.f37485c = aVar3;
    }

    public static y2 a(a<m0> aVar, a<f0> aVar2, a<d> aVar3) {
        return new y2(aVar, aVar2, aVar3);
    }

    public static ParentControlProfileUpdateViewModel c(m0 m0Var, f0 f0Var, d dVar) {
        return new ParentControlProfileUpdateViewModel(m0Var, f0Var, dVar);
    }

    /* renamed from: b */
    public ParentControlProfileUpdateViewModel get() {
        return c(this.f37483a.get(), this.f37484b.get(), this.f37485c.get());
    }
}
