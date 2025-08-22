package com.tplink.tpm5.component.more.ecomode.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<s4.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f62724a;

    public a(sl.a<c> aVar) {
        this.f62724a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static s4.a c(c cVar) {
        return (s4.a) j.f(EcoModeModule.f62723a.a(cVar));
    }

    /* renamed from: b */
    public s4.a get() {
        return c(this.f62724a.get());
    }
}
