package com.tplink.tpm5.component.smart.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class r0 implements e<TopoIoTSpaceRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f79282a;

    public r0(a<c> aVar) {
        this.f79282a = aVar;
    }

    public static r0 a(a<c> aVar) {
        return new r0(aVar);
    }

    public static TopoIoTSpaceRepository c(c cVar) {
        return new TopoIoTSpaceRepository(cVar);
    }

    /* renamed from: b */
    public TopoIoTSpaceRepository get() {
        return c(this.f79282a.get());
    }
}
