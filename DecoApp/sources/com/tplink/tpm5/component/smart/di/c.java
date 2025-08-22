package com.tplink.tpm5.component.smart.di;

import android.content.Context;
import com.tplink.apps.data.iot.onboarding.repository.c0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import sl.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.qualifiers.ApplicationContext"})
public final class c implements e<c0> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f79118a;

    /* renamed from: b  reason: collision with root package name */
    private final a<com.tplink.libtpnetwork.mesh.context.c> f79119b;

    public c(a<Context> aVar, a<com.tplink.libtpnetwork.mesh.context.c> aVar2) {
        this.f79118a = aVar;
        this.f79119b = aVar2;
    }

    public static c a(a<Context> aVar, a<com.tplink.libtpnetwork.mesh.context.c> aVar2) {
        return new c(aVar, aVar2);
    }

    public static c0 c(Context context, com.tplink.libtpnetwork.mesh.context.c cVar) {
        return (c0) j.f(SmartModule.f79114a.b(context, cVar));
    }

    /* renamed from: b */
    public c0 get() {
        return c(this.f79118a.get(), this.f79119b.get());
    }
}
