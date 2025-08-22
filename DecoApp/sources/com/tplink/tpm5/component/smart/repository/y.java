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
public final class y implements e<TopoIoTManagementRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f79305a;

    public y(a<c> aVar) {
        this.f79305a = aVar;
    }

    public static y a(a<c> aVar) {
        return new y(aVar);
    }

    public static TopoIoTManagementRepository c(c cVar) {
        return new TopoIoTManagementRepository(cVar);
    }

    /* renamed from: b */
    public TopoIoTManagementRepository get() {
        return c(this.f79305a.get());
    }
}
