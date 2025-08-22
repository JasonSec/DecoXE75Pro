package com.tplink.tpm5.component.smart.client.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import q4.c;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<c> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<com.tplink.libtpnetwork.mesh.context.c> f79053a;

    public a(sl.a<com.tplink.libtpnetwork.mesh.context.c> aVar) {
        this.f79053a = aVar;
    }

    public static a a(sl.a<com.tplink.libtpnetwork.mesh.context.c> aVar) {
        return new a(aVar);
    }

    public static c c(com.tplink.libtpnetwork.mesh.context.c cVar) {
        return (c) j.f(IoTClientModule.f79052a.a(cVar));
    }

    /* renamed from: b */
    public c get() {
        return c(this.f79053a.get());
    }
}
