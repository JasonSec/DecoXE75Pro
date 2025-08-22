package com.tplink.tpm5.component.more.wan.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import o5.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class b implements e<a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f70378a;

    public b(sl.a<c> aVar) {
        this.f70378a = aVar;
    }

    public static b a(sl.a<c> aVar) {
        return new b(aVar);
    }

    public static a c(c cVar) {
        return (a) j.f(IPTVModule.f70374a.b(cVar));
    }

    /* renamed from: b */
    public a get() {
        return c(this.f70378a.get());
    }
}
