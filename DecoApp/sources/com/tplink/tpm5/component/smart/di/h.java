package com.tplink.tpm5.component.smart.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import k5.c;
import sl.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class h implements e<c> {

    /* renamed from: a  reason: collision with root package name */
    private final a<com.tplink.libtpnetwork.mesh.context.c> f79126a;

    public h(a<com.tplink.libtpnetwork.mesh.context.c> aVar) {
        this.f79126a = aVar;
    }

    public static h a(a<com.tplink.libtpnetwork.mesh.context.c> aVar) {
        return new h(aVar);
    }

    public static c c(com.tplink.libtpnetwork.mesh.context.c cVar) {
        return (c) j.f(SmartModule.f79114a.g(cVar));
    }

    /* renamed from: b */
    public c get() {
        return c(this.f79126a.get());
    }
}
