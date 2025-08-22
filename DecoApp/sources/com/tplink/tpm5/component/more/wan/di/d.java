package com.tplink.tpm5.component.more.wan.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import u4.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata({"javax.inject.Named"})
public final class d implements e<a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f70380a;

    public d(sl.a<c> aVar) {
        this.f70380a = aVar;
    }

    public static d a(sl.a<c> aVar) {
        return new d(aVar);
    }

    public static a c(c cVar) {
        return (a) j.f(InternetMultiWanModule.f70375a.b(cVar));
    }

    /* renamed from: b */
    public a get() {
        return c(this.f70380a.get());
    }
}
