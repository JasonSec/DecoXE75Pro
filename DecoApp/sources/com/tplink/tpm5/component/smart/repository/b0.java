package com.tplink.tpm5.component.smart.repository;

import ae.j;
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
public final class b0 implements e<TopoIoTMatterConnectRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f79233a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c> f79234b;

    /* renamed from: c  reason: collision with root package name */
    private final a<j> f79235c;

    public b0(a<Context> aVar, a<c> aVar2, a<j> aVar3) {
        this.f79233a = aVar;
        this.f79234b = aVar2;
        this.f79235c = aVar3;
    }

    public static b0 a(a<Context> aVar, a<c> aVar2, a<j> aVar3) {
        return new b0(aVar, aVar2, aVar3);
    }

    public static TopoIoTMatterConnectRepository c(Context context, c cVar, j jVar) {
        return new TopoIoTMatterConnectRepository(context, cVar, jVar);
    }

    /* renamed from: b */
    public TopoIoTMatterConnectRepository get() {
        return c(this.f79233a.get(), this.f79234b.get(), this.f79235c.get());
    }
}
