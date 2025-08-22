package com.tplink.tpm5.component.network.client.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class m0 implements e<TopoClientRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f72521a;

    public m0(a<c> aVar) {
        this.f72521a = aVar;
    }

    public static m0 a(a<c> aVar) {
        return new m0(aVar);
    }

    public static TopoClientRepository c(c cVar) {
        return new TopoClientRepository(cVar);
    }

    /* renamed from: b */
    public TopoClientRepository get() {
        return c(this.f72521a.get());
    }
}
