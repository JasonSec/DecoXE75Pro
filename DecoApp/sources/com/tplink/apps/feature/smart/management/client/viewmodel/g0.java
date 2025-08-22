package com.tplink.apps.feature.smart.management.client.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import k5.b;
import k5.c;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class g0 implements e<SmartClientViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f40405a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f40406b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f40407c;

    /* renamed from: d  reason: collision with root package name */
    private final a<c> f40408d;

    /* renamed from: e  reason: collision with root package name */
    private final a<p6.a> f40409e;

    public g0(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3, a<c> aVar4, a<p6.a> aVar5) {
        this.f40405a = aVar;
        this.f40406b = aVar2;
        this.f40407c = aVar3;
        this.f40408d = aVar4;
        this.f40409e = aVar5;
    }

    public static g0 a(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3, a<c> aVar4, a<p6.a> aVar5) {
        return new g0(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static SmartClientViewModel c(m0 m0Var, k5.a aVar, b bVar, c cVar, p6.a aVar2) {
        return new SmartClientViewModel(m0Var, aVar, bVar, cVar, aVar2);
    }

    /* renamed from: b */
    public SmartClientViewModel get() {
        return c(this.f40405a.get(), this.f40406b.get(), this.f40407c.get(), this.f40408d.get(), this.f40409e.get());
    }
}
