package com.tplink.tpm5.component.more.portforwarding.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<a6.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f64227a;

    public a(sl.a<c> aVar) {
        this.f64227a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static a6.a c(c cVar) {
        return (a6.a) j.f(PortForwardingModule.f64225a.a(cVar));
    }

    /* renamed from: b */
    public a6.a get() {
        return c(this.f64227a.get());
    }
}
