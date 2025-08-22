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
public final class g implements e<TopoIoTAutomationRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f79254a;

    public g(a<c> aVar) {
        this.f79254a = aVar;
    }

    public static g a(a<c> aVar) {
        return new g(aVar);
    }

    public static TopoIoTAutomationRepository c(c cVar) {
        return new TopoIoTAutomationRepository(cVar);
    }

    /* renamed from: b */
    public TopoIoTAutomationRepository get() {
        return c(this.f79254a.get());
    }
}
