package com.tplink.tpm5.component.more.lan.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import q5.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class b implements e<a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f63576a;

    public b(sl.a<c> aVar) {
        this.f63576a = aVar;
    }

    public static b a(sl.a<c> aVar) {
        return new b(aVar);
    }

    public static a c(c cVar) {
        return (a) j.f(LanModule.f63573a.b(cVar));
    }

    /* renamed from: b */
    public a get() {
        return c(this.f63576a.get());
    }
}
