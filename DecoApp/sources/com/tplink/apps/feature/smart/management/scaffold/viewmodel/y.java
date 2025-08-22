package com.tplink.apps.feature.smart.management.scaffold.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import p6.b;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class y implements e<SmartScaffoldViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f40705a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f40706b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f40707c;

    /* renamed from: d  reason: collision with root package name */
    private final a<p6.a> f40708d;

    /* renamed from: e  reason: collision with root package name */
    private final a<k5.b> f40709e;

    public y(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3, a<p6.a> aVar4, a<k5.b> aVar5) {
        this.f40705a = aVar;
        this.f40706b = aVar2;
        this.f40707c = aVar3;
        this.f40708d = aVar4;
        this.f40709e = aVar5;
    }

    public static y a(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3, a<p6.a> aVar4, a<k5.b> aVar5) {
        return new y(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static SmartScaffoldViewModel c(m0 m0Var, k5.a aVar, b bVar, p6.a aVar2, k5.b bVar2) {
        return new SmartScaffoldViewModel(m0Var, aVar, bVar, aVar2, bVar2);
    }

    /* renamed from: b */
    public SmartScaffoldViewModel get() {
        return c(this.f40705a.get(), this.f40706b.get(), this.f40707c.get(), this.f40708d.get(), this.f40709e.get());
    }
}
