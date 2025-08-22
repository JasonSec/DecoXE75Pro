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
public final class s0 implements e<TopoVoIPMultiWanRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f70494a;

    public s0(a<c> aVar) {
        this.f70494a = aVar;
    }

    public static s0 a(a<c> aVar) {
        return new s0(aVar);
    }

    public static TopoVoIPMultiWanRepository c(c cVar) {
        return new TopoVoIPMultiWanRepository(cVar);
    }

    /* renamed from: b */
    public TopoVoIPMultiWanRepository get() {
        return c(this.f70494a.get());
    }
}
