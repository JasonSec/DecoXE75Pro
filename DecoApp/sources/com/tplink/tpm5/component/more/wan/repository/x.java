package com.tplink.tpm5.component.more.wan.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class x implements e<TopoIPTVMultiWanRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f70500a;

    public x(a<c> aVar) {
        this.f70500a = aVar;
    }

    public static x a(a<c> aVar) {
        return new x(aVar);
    }

    public static TopoIPTVMultiWanRepository c(c cVar) {
        return new TopoIPTVMultiWanRepository(cVar);
    }

    /* renamed from: b */
    public TopoIPTVMultiWanRepository get() {
        return c(this.f70500a.get());
    }
}
