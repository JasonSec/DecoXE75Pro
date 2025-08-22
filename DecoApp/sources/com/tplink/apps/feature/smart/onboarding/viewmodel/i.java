package com.tplink.apps.feature.smart.onboarding.viewmodel;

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
public final class i implements e<ClientSpaceVewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42098a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f42099b;

    /* renamed from: c  reason: collision with root package name */
    private final a<c> f42100c;

    /* renamed from: d  reason: collision with root package name */
    private final a<b> f42101d;

    public i(a<m0> aVar, a<k5.a> aVar2, a<c> aVar3, a<b> aVar4) {
        this.f42098a = aVar;
        this.f42099b = aVar2;
        this.f42100c = aVar3;
        this.f42101d = aVar4;
    }

    public static i a(a<m0> aVar, a<k5.a> aVar2, a<c> aVar3, a<b> aVar4) {
        return new i(aVar, aVar2, aVar3, aVar4);
    }

    public static ClientSpaceVewModel c(m0 m0Var, k5.a aVar, c cVar, b bVar) {
        return new ClientSpaceVewModel(m0Var, aVar, cVar, bVar);
    }

    /* renamed from: b */
    public ClientSpaceVewModel get() {
        return c(this.f42098a.get(), this.f42099b.get(), this.f42100c.get(), this.f42101d.get());
    }
}
