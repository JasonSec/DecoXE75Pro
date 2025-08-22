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
public final class j implements e<SmartClientListCardViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f40684a;

    /* renamed from: b  reason: collision with root package name */
    private final a<b> f40685b;

    /* renamed from: c  reason: collision with root package name */
    private final a<k5.a> f40686c;

    /* renamed from: d  reason: collision with root package name */
    private final a<p6.b> f40687d;

    /* renamed from: e  reason: collision with root package name */
    private final a<c> f40688e;

    /* renamed from: f  reason: collision with root package name */
    private final a<p6.a> f40689f;

    public j(a<m0> aVar, a<b> aVar2, a<k5.a> aVar3, a<p6.b> aVar4, a<c> aVar5, a<p6.a> aVar6) {
        this.f40684a = aVar;
        this.f40685b = aVar2;
        this.f40686c = aVar3;
        this.f40687d = aVar4;
        this.f40688e = aVar5;
        this.f40689f = aVar6;
    }

    public static j a(a<m0> aVar, a<b> aVar2, a<k5.a> aVar3, a<p6.b> aVar4, a<c> aVar5, a<p6.a> aVar6) {
        return new j(aVar, aVar2, aVar3, aVar4, aVar5, aVar6);
    }

    public static SmartClientListCardViewModel c(m0 m0Var, b bVar, k5.a aVar, p6.b bVar2, c cVar, p6.a aVar2) {
        return new SmartClientListCardViewModel(m0Var, bVar, aVar, bVar2, cVar, aVar2);
    }

    /* renamed from: b */
    public SmartClientListCardViewModel get() {
        return c(this.f40684a.get(), this.f40685b.get(), this.f40686c.get(), this.f40687d.get(), this.f40688e.get(), this.f40689f.get());
    }
}
