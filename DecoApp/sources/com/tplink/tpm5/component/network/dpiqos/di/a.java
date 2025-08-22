package com.tplink.tpm5.component.network.dpiqos.di;

import android.content.Context;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.qualifiers.ApplicationContext"})
public final class a implements e<k6.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<Context> f74028a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<c> f74029b;

    public a(sl.a<Context> aVar, sl.a<c> aVar2) {
        this.f74028a = aVar;
        this.f74029b = aVar2;
    }

    public static a a(sl.a<Context> aVar, sl.a<c> aVar2) {
        return new a(aVar, aVar2);
    }

    public static k6.a c(Context context, c cVar) {
        return (k6.a) j.f(DpiQosModule.f74027a.a(context, cVar));
    }

    /* renamed from: b */
    public k6.a get() {
        return c(this.f74028a.get(), this.f74029b.get());
    }
}
