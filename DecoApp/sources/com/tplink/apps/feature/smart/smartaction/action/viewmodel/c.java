package com.tplink.apps.feature.smart.smartaction.action.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import k5.b;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class c implements e<SmartActionViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42363a;

    /* renamed from: b  reason: collision with root package name */
    private final a<b> f42364b;

    /* renamed from: c  reason: collision with root package name */
    private final a<k5.a> f42365c;

    /* renamed from: d  reason: collision with root package name */
    private final a<p6.a> f42366d;

    public c(a<m0> aVar, a<b> aVar2, a<k5.a> aVar3, a<p6.a> aVar4) {
        this.f42363a = aVar;
        this.f42364b = aVar2;
        this.f42365c = aVar3;
        this.f42366d = aVar4;
    }

    public static c a(a<m0> aVar, a<b> aVar2, a<k5.a> aVar3, a<p6.a> aVar4) {
        return new c(aVar, aVar2, aVar3, aVar4);
    }

    public static SmartActionViewModel c(m0 m0Var, b bVar, k5.a aVar, p6.a aVar2) {
        return new SmartActionViewModel(m0Var, bVar, aVar, aVar2);
    }

    /* renamed from: b */
    public SmartActionViewModel get() {
        return c(this.f42363a.get(), this.f42364b.get(), this.f42365c.get(), this.f42366d.get());
    }
}
