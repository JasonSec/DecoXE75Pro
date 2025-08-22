package com.tplink.tpm5.component.network.client.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<q4.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f72456a;

    public a(sl.a<c> aVar) {
        this.f72456a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static q4.a c(c cVar) {
        return (q4.a) j.f(ClientModule.f72455a.a(cVar));
    }

    /* renamed from: b */
    public q4.a get() {
        return c(this.f72456a.get());
    }
}
