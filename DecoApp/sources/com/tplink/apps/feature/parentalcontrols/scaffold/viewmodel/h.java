package com.tplink.apps.feature.parentalcontrols.scaffold.viewmodel;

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
public final class h implements e<ParentControlAviraScaffoldViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f38249a;

    /* renamed from: b  reason: collision with root package name */
    private final a<i6.a> f38250b;

    /* renamed from: c  reason: collision with root package name */
    private final a<g0> f38251c;

    /* renamed from: d  reason: collision with root package name */
    private final a<v0> f38252d;

    /* renamed from: e  reason: collision with root package name */
    private final a<d> f38253e;

    public h(a<m0> aVar, a<i6.a> aVar2, a<g0> aVar3, a<v0> aVar4, a<d> aVar5) {
        this.f38249a = aVar;
        this.f38250b = aVar2;
        this.f38251c = aVar3;
        this.f38252d = aVar4;
        this.f38253e = aVar5;
    }

    public static h a(a<m0> aVar, a<i6.a> aVar2, a<g0> aVar3, a<v0> aVar4, a<d> aVar5) {
        return new h(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static ParentControlAviraScaffoldViewModel c(m0 m0Var, i6.a aVar, g0 g0Var, v0 v0Var, d dVar) {
        return new ParentControlAviraScaffoldViewModel(m0Var, aVar, g0Var, v0Var, dVar);
    }

    /* renamed from: b */
    public ParentControlAviraScaffoldViewModel get() {
        return c(this.f38249a.get(), this.f38250b.get(), this.f38251c.get(), this.f38252d.get(), this.f38253e.get());
    }
}
