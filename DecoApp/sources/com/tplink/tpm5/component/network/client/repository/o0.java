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
public final class o0 implements e<n0> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f72525a;

    public o0(a<c> aVar) {
        this.f72525a = aVar;
    }

    public static o0 a(a<c> aVar) {
        return new o0(aVar);
    }

    public static n0 c(c cVar) {
        return new n0(cVar);
    }

    /* renamed from: b */
    public n0 get() {
        return c(this.f72525a.get());
    }
}
