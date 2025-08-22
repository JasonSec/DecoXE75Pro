package com.tplink.tpm5.component.more.lan.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class m implements e<TopoDHCPServerRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f63606a;

    public m(a<c> aVar) {
        this.f63606a = aVar;
    }

    public static m a(a<c> aVar) {
        return new m(aVar);
    }

    public static TopoDHCPServerRepository c(c cVar) {
        return new TopoDHCPServerRepository(cVar);
    }

    /* renamed from: b */
    public TopoDHCPServerRepository get() {
        return c(this.f63606a.get());
    }
}
