package com.tplink.tpm5.component.more.afc.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<g4.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f61075a;

    public a(sl.a<c> aVar) {
        this.f61075a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static g4.a c(c cVar) {
        return (g4.a) j.f(AfcModule.f61074a.a(cVar));
    }

    /* renamed from: b */
    public g4.a get() {
        return c(this.f61075a.get());
    }
}
