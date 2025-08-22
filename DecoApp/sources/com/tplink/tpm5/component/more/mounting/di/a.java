package com.tplink.tpm5.component.more.mounting.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<k4.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f63985a;

    public a(sl.a<c> aVar) {
        this.f63985a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static k4.a c(c cVar) {
        return (k4.a) j.f(MountingModule.f63983a.a(cVar));
    }

    /* renamed from: b */
    public k4.a get() {
        return c(this.f63985a.get());
    }
}
