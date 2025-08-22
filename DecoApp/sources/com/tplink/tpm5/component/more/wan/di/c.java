package com.tplink.tpm5.component.more.wan.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import v4.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class c implements e<a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<com.tplink.libtpnetwork.mesh.context.c> f70379a;

    public c(sl.a<com.tplink.libtpnetwork.mesh.context.c> aVar) {
        this.f70379a = aVar;
    }

    public static c a(sl.a<com.tplink.libtpnetwork.mesh.context.c> aVar) {
        return new c(aVar);
    }

    public static a c(com.tplink.libtpnetwork.mesh.context.c cVar) {
        return (a) j.f(InternetMultiWanModule.f70375a.a(cVar));
    }

    /* renamed from: b */
    public a get() {
        return c(this.f70379a.get());
    }
}
