package com.tplink.tpm5.component.antivirus.avira.di;

import com.tplink.apps.data.security.homeshield.repository.n0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import sl.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class c implements e<n0> {

    /* renamed from: a  reason: collision with root package name */
    private final a<com.tplink.libtpnetwork.mesh.context.c> f59701a;

    public c(a<com.tplink.libtpnetwork.mesh.context.c> aVar) {
        this.f59701a = aVar;
    }

    public static c a(a<com.tplink.libtpnetwork.mesh.context.c> aVar) {
        return new c(aVar);
    }

    public static n0 c(com.tplink.libtpnetwork.mesh.context.c cVar) {
        return (n0) j.f(SecurityModule.f59697a.d(cVar));
    }

    /* renamed from: b */
    public n0 get() {
        return c(this.f59701a.get());
    }
}
