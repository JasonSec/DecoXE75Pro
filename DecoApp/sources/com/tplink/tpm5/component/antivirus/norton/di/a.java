package com.tplink.tpm5.component.antivirus.norton.di;

import android.content.Context;
import com.tplink.apps.data.security.norton.repository.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.qualifiers.ApplicationContext"})
public final class a implements e<c> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<Context> f59797a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<com.tplink.libtpnetwork.mesh.context.c> f59798b;

    public a(sl.a<Context> aVar, sl.a<com.tplink.libtpnetwork.mesh.context.c> aVar2) {
        this.f59797a = aVar;
        this.f59798b = aVar2;
    }

    public static a a(sl.a<Context> aVar, sl.a<com.tplink.libtpnetwork.mesh.context.c> aVar2) {
        return new a(aVar, aVar2);
    }

    public static c c(Context context, com.tplink.libtpnetwork.mesh.context.c cVar) {
        return (c) j.f(SecurityNortonModule.f59796a.a(context, cVar));
    }

    /* renamed from: b */
    public c get() {
        return c(this.f59797a.get(), this.f59798b.get());
    }
}
