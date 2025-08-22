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
public final class g0 implements e<TopoIoTMetadataRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f79255a;

    public g0(a<c> aVar) {
        this.f79255a = aVar;
    }

    public static g0 a(a<c> aVar) {
        return new g0(aVar);
    }

    public static TopoIoTMetadataRepository c(c cVar) {
        return new TopoIoTMetadataRepository(cVar);
    }

    /* renamed from: b */
    public TopoIoTMetadataRepository get() {
        return c(this.f79255a.get());
    }
}
