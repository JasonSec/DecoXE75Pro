package com.tplink.tpm5.component.smart.repository;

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
public final class j1 implements e<TopoIotClientConnectRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f79264a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c> f79265b;

    public j1(a<Context> aVar, a<c> aVar2) {
        this.f79264a = aVar;
        this.f79265b = aVar2;
    }

    public static j1 a(a<Context> aVar, a<c> aVar2) {
        return new j1(aVar, aVar2);
    }

    public static TopoIotClientConnectRepository c(Context context, c cVar) {
        return new TopoIotClientConnectRepository(context, cVar);
    }

    /* renamed from: b */
    public TopoIotClientConnectRepository get() {
        return c(this.f79264a.get(), this.f79265b.get());
    }
}
