package com.tplink.tpm5.component.smart.client.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class x implements e<TopoIoTClientRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f79113a;

    public x(a<c> aVar) {
        this.f79113a = aVar;
    }

    public static x a(a<c> aVar) {
        return new x(aVar);
    }

    public static TopoIoTClientRepository c(c cVar) {
        return new TopoIoTClientRepository(cVar);
    }

    /* renamed from: b */
    public TopoIoTClientRepository get() {
        return c(this.f79113a.get());
    }
}
