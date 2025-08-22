package com.tplink.tpm5.component.network.client.di;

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
public final class b implements e<q4.b> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f72457a;

    public b(a<c> aVar) {
        this.f72457a = aVar;
    }

    public static b a(a<c> aVar) {
        return new b(aVar);
    }

    public static q4.b c(c cVar) {
        return (q4.b) j.f(ClientModule.f72455a.b(cVar));
    }

    /* renamed from: b */
    public q4.b get() {
        return c(this.f72457a.get());
    }
}
