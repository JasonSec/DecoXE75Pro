package com.tplink.tpm5.component.antivirus.norton.di;

import com.tplink.apps.data.security.norton.repository.d;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import sl.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class c implements e<d> {

    /* renamed from: a  reason: collision with root package name */
    private final a<com.tplink.libtpnetwork.mesh.context.c> f59800a;

    public c(a<com.tplink.libtpnetwork.mesh.context.c> aVar) {
        this.f59800a = aVar;
    }

    public static c a(a<com.tplink.libtpnetwork.mesh.context.c> aVar) {
        return new c(aVar);
    }

    public static d c(com.tplink.libtpnetwork.mesh.context.c cVar) {
        return (d) j.f(SecurityNortonModule.f59796a.c(cVar));
    }

    /* renamed from: b */
    public d get() {
        return c(this.f59800a.get());
    }
}
