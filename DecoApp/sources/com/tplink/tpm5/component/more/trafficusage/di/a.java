package com.tplink.tpm5.component.more.trafficusage.di;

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
public final class a implements e<w6.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<Context> f65444a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<c> f65445b;

    public a(sl.a<Context> aVar, sl.a<c> aVar2) {
        this.f65444a = aVar;
        this.f65445b = aVar2;
    }

    public static a a(sl.a<Context> aVar, sl.a<c> aVar2) {
        return new a(aVar, aVar2);
    }

    public static w6.a c(Context context, c cVar) {
        return (w6.a) j.f(TrafficUsageModule.f65443a.a(context, cVar));
    }

    /* renamed from: b */
    public w6.a get() {
        return c(this.f65444a.get(), this.f65445b.get());
    }
}
