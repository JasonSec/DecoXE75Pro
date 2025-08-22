package com.tplink.tpm5.component.smart.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import p6.b;
import sl.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class g implements e<b> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f79125a;

    public g(a<c> aVar) {
        this.f79125a = aVar;
    }

    public static g a(a<c> aVar) {
        return new g(aVar);
    }

    public static b c(c cVar) {
        return (b) j.f(SmartModule.f79114a.f(cVar));
    }

    /* renamed from: b */
    public b get() {
        return c(this.f79125a.get());
    }
}
