package com.tplink.tpm5.component.smart.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class n0 implements e<TopoIoTShortcutRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f79276a;

    public n0(a<c> aVar) {
        this.f79276a = aVar;
    }

    public static n0 a(a<c> aVar) {
        return new n0(aVar);
    }

    public static TopoIoTShortcutRepository c(c cVar) {
        return new TopoIoTShortcutRepository(cVar);
    }

    /* renamed from: b */
    public TopoIoTShortcutRepository get() {
        return c(this.f79276a.get());
    }
}
