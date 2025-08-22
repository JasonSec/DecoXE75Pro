package com.tplink.tpm5.component.network.dpiqos.repository;

import android.content.Context;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.qualifiers.ApplicationContext"})
public final class j implements e<TopoDpiQosRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f74049a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c> f74050b;

    public j(a<Context> aVar, a<c> aVar2) {
        this.f74049a = aVar;
        this.f74050b = aVar2;
    }

    public static j a(a<Context> aVar, a<c> aVar2) {
        return new j(aVar, aVar2);
    }

    public static TopoDpiQosRepository c(Context context, c cVar) {
        return new TopoDpiQosRepository(context, cVar);
    }

    /* renamed from: b */
    public TopoDpiQosRepository get() {
        return c(this.f74049a.get(), this.f74050b.get());
    }
}
