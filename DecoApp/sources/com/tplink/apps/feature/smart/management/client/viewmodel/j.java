package com.tplink.apps.feature.smart.management.client.viewmodel;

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
public final class j implements e<SmartClientLinkPriorityViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f40413a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f40414b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f40415c;

    public j(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3) {
        this.f40413a = aVar;
        this.f40414b = aVar2;
        this.f40415c = aVar3;
    }

    public static j a(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3) {
        return new j(aVar, aVar2, aVar3);
    }

    public static SmartClientLinkPriorityViewModel c(m0 m0Var, k5.a aVar, b bVar) {
        return new SmartClientLinkPriorityViewModel(m0Var, aVar, bVar);
    }

    /* renamed from: b */
    public SmartClientLinkPriorityViewModel get() {
        return c(this.f40413a.get(), this.f40414b.get(), this.f40415c.get());
    }
}
