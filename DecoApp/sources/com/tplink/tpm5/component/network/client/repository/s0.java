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
public final class s0 implements e<TopoParentalControlsClientRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f72537a;

    public s0(a<c> aVar) {
        this.f72537a = aVar;
    }

    public static s0 a(a<c> aVar) {
        return new s0(aVar);
    }

    public static TopoParentalControlsClientRepository c(c cVar) {
        return new TopoParentalControlsClientRepository(cVar);
    }

    /* renamed from: b */
    public TopoParentalControlsClientRepository get() {
        return c(this.f72537a.get());
    }
}
