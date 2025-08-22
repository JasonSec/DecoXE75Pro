package com.tplink.tpm5.component.antivirus.norton.di;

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
public final class b implements e<com.tplink.apps.data.security.norton.repository.b> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f59799a;

    public b(a<c> aVar) {
        this.f59799a = aVar;
    }

    public static b a(a<c> aVar) {
        return new b(aVar);
    }

    public static com.tplink.apps.data.security.norton.repository.b c(c cVar) {
        return (com.tplink.apps.data.security.norton.repository.b) j.f(SecurityNortonModule.f59796a.b(cVar));
    }

    /* renamed from: b */
    public com.tplink.apps.data.security.norton.repository.b get() {
        return c(this.f59799a.get());
    }
}
