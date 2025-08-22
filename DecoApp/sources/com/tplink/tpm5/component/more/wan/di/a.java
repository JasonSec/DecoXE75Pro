package com.tplink.tpm5.component.more.wan.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata({"javax.inject.Named"})
public final class a implements e<u4.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f70377a;

    public a(sl.a<c> aVar) {
        this.f70377a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static u4.a c(c cVar) {
        return (u4.a) j.f(IPTVModule.f70374a.a(cVar));
    }

    /* renamed from: b */
    public u4.a get() {
        return c(this.f70377a.get());
    }
}
