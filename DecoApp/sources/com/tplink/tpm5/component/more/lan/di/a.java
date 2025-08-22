package com.tplink.tpm5.component.more.lan.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<p5.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f63575a;

    public a(sl.a<c> aVar) {
        this.f63575a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static p5.a c(c cVar) {
        return (p5.a) j.f(LanModule.f63573a.a(cVar));
    }

    /* renamed from: b */
    public p5.a get() {
        return c(this.f63575a.get());
    }
}
