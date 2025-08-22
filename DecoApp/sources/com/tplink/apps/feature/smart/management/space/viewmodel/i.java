package com.tplink.apps.feature.smart.management.space.viewmodel;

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
    private final a<m0> f40767a;

    /* renamed from: b  reason: collision with root package name */
    private final a<b> f40768b;

    /* renamed from: c  reason: collision with root package name */
    private final a<c> f40769c;

    /* renamed from: d  reason: collision with root package name */
    private final a<k5.a> f40770d;

    public i(a<m0> aVar, a<b> aVar2, a<c> aVar3, a<k5.a> aVar4) {
        this.f40767a = aVar;
        this.f40768b = aVar2;
        this.f40769c = aVar3;
        this.f40770d = aVar4;
    }

    public static i a(a<m0> aVar, a<b> aVar2, a<c> aVar3, a<k5.a> aVar4) {
        return new i(aVar, aVar2, aVar3, aVar4);
    }

    public static ClientSpaceVewModel c(m0 m0Var, b bVar, c cVar, k5.a aVar) {
        return new ClientSpaceVewModel(m0Var, bVar, cVar, aVar);
    }

    /* renamed from: b */
    public ClientSpaceVewModel get() {
        return c(this.f40767a.get(), this.f40768b.get(), this.f40769c.get(), this.f40770d.get());
    }
}
