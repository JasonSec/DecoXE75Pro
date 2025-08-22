package com.tplink.apps.feature.smart.management.scaffold.viewmodel;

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
public final class s implements e<SmartClientListViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f40696a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f40697b;

    /* renamed from: c  reason: collision with root package name */
    private final a<c> f40698c;

    /* renamed from: d  reason: collision with root package name */
    private final a<p6.a> f40699d;

    /* renamed from: e  reason: collision with root package name */
    private final a<b> f40700e;

    public s(a<m0> aVar, a<k5.a> aVar2, a<c> aVar3, a<p6.a> aVar4, a<b> aVar5) {
        this.f40696a = aVar;
        this.f40697b = aVar2;
        this.f40698c = aVar3;
        this.f40699d = aVar4;
        this.f40700e = aVar5;
    }

    public static s a(a<m0> aVar, a<k5.a> aVar2, a<c> aVar3, a<p6.a> aVar4, a<b> aVar5) {
        return new s(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static SmartClientListViewModel c(m0 m0Var, k5.a aVar, c cVar, p6.a aVar2, b bVar) {
        return new SmartClientListViewModel(m0Var, aVar, cVar, aVar2, bVar);
    }

    /* renamed from: b */
    public SmartClientListViewModel get() {
        return c(this.f40696a.get(), this.f40697b.get(), this.f40698c.get(), this.f40699d.get(), this.f40700e.get());
    }
}
