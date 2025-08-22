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
public final class g0 implements e<TopoInternetMultiWanRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f70448a;

    public g0(a<c> aVar) {
        this.f70448a = aVar;
    }

    public static g0 a(a<c> aVar) {
        return new g0(aVar);
    }

    public static TopoInternetMultiWanRepository c(c cVar) {
        return new TopoInternetMultiWanRepository(cVar);
    }

    /* renamed from: b */
    public TopoInternetMultiWanRepository get() {
        return c(this.f70448a.get());
    }
}
