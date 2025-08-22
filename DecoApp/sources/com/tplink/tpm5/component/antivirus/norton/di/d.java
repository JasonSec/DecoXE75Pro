package com.tplink.tpm5.component.antivirus.norton.di;

import com.tplink.apps.data.security.norton.repository.g;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import sl.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class d implements e<g> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f59801a;

    public d(a<c> aVar) {
        this.f59801a = aVar;
    }

    public static d a(a<c> aVar) {
        return new d(aVar);
    }

    public static g c(c cVar) {
        return (g) j.f(SecurityNortonModule.f59796a.d(cVar));
    }

    /* renamed from: b */
    public g get() {
        return c(this.f59801a.get());
    }
}
