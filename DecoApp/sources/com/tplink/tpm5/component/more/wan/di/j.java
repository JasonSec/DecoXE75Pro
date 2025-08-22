package com.tplink.tpm5.component.more.wan.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import t6.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class j implements e<a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f70393a;

    public j(sl.a<c> aVar) {
        this.f70393a = aVar;
    }

    public static j a(sl.a<c> aVar) {
        return new j(aVar);
    }

    public static a c(c cVar) {
        return (a) dagger.internal.j.f(VoIPMultiWanModule.f70376a.c(cVar));
    }

    /* renamed from: b */
    public a get() {
        return c(this.f70393a.get());
    }
}
