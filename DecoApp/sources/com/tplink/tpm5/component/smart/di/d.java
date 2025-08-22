package com.tplink.tpm5.component.smart.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import k5.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class d implements e<a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f79120a;

    public d(sl.a<c> aVar) {
        this.f79120a = aVar;
    }

    public static d a(sl.a<c> aVar) {
        return new d(aVar);
    }

    public static a c(c cVar) {
        return (a) j.f(SmartModule.f79114a.c(cVar));
    }

    /* renamed from: b */
    public a get() {
        return c(this.f79120a.get());
    }
}
