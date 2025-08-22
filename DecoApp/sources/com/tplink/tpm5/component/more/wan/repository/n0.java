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
public final class n0 implements e<TopoTelephonyRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f70466a;

    public n0(a<c> aVar) {
        this.f70466a = aVar;
    }

    public static n0 a(a<c> aVar) {
        return new n0(aVar);
    }

    public static TopoTelephonyRepository c(c cVar) {
        return new TopoTelephonyRepository(cVar);
    }

    /* renamed from: b */
    public TopoTelephonyRepository get() {
        return c(this.f70466a.get());
    }
}
