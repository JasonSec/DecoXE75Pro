package com.tplink.tpm5.component.more.upnp.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<e6.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f65586a;

    public a(sl.a<c> aVar) {
        this.f65586a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static e6.a c(c cVar) {
        return (e6.a) j.f(UpnpModule.f65584a.a(cVar));
    }

    /* renamed from: b */
    public e6.a get() {
        return c(this.f65586a.get());
    }
}
