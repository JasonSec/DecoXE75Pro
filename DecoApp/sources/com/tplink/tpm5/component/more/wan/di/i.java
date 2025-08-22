package com.tplink.tpm5.component.more.wan.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import z6.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class i implements e<a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f70392a;

    public i(sl.a<c> aVar) {
        this.f70392a = aVar;
    }

    public static i a(sl.a<c> aVar) {
        return new i(aVar);
    }

    public static a c(c cVar) {
        return (a) j.f(VoIPMultiWanModule.f70376a.b(cVar));
    }

    /* renamed from: b */
    public a get() {
        return c(this.f70392a.get());
    }
}
