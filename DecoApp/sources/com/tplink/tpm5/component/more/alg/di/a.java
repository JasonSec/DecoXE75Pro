package com.tplink.tpm5.component.more.alg.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<v5.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f61172a;

    public a(sl.a<c> aVar) {
        this.f61172a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static v5.a c(c cVar) {
        return (v5.a) j.f(AlgModule.f61170a.a(cVar));
    }

    /* renamed from: b */
    public v5.a get() {
        return c(this.f61172a.get());
    }
}
