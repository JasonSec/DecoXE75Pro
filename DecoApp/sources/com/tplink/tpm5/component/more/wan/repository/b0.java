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
public final class b0 implements e<TopoInternetConnectionRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f70436a;

    public b0(a<c> aVar) {
        this.f70436a = aVar;
    }

    public static b0 a(a<c> aVar) {
        return new b0(aVar);
    }

    public static TopoInternetConnectionRepository c(c cVar) {
        return new TopoInternetConnectionRepository(cVar);
    }

    /* renamed from: b */
    public TopoInternetConnectionRepository get() {
        return c(this.f70436a.get());
    }
}
