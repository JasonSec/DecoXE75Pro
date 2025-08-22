package com.tplink.tpm5.component.more.dmz.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<x5.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f62523a;

    public a(sl.a<c> aVar) {
        this.f62523a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static x5.a c(c cVar) {
        return (x5.a) j.f(DMZSettingModule.f62522a.a(cVar));
    }

    /* renamed from: b */
    public x5.a get() {
        return c(this.f62523a.get());
    }
}
