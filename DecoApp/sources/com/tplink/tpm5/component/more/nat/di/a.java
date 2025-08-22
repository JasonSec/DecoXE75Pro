package com.tplink.tpm5.component.more.nat.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<z5.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f64004a;

    public a(sl.a<c> aVar) {
        this.f64004a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static z5.a c(c cVar) {
        return (z5.a) j.f(NatModule.f64000a.a(cVar));
    }

    /* renamed from: b */
    public z5.a get() {
        return c(this.f64004a.get());
    }
}
