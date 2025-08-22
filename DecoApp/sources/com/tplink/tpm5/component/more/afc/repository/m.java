package com.tplink.tpm5.component.more.afc.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class m implements e<TopoAfcRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f61111a;

    public m(a<c> aVar) {
        this.f61111a = aVar;
    }

    public static m a(a<c> aVar) {
        return new m(aVar);
    }

    public static TopoAfcRepository c(c cVar) {
        return new TopoAfcRepository(cVar);
    }

    /* renamed from: b */
    public TopoAfcRepository get() {
        return c(this.f61111a.get());
    }
}
