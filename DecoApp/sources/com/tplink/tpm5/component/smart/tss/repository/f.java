package com.tplink.tpm5.component.smart.tss.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;
import yf.b;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class f implements e<TopoTssLocalRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f79405a;

    /* renamed from: b  reason: collision with root package name */
    private final a<b> f79406b;

    public f(a<c> aVar, a<b> aVar2) {
        this.f79405a = aVar;
        this.f79406b = aVar2;
    }

    public static f a(a<c> aVar, a<b> aVar2) {
        return new f(aVar, aVar2);
    }

    public static TopoTssLocalRepository c(c cVar, b bVar) {
        return new TopoTssLocalRepository(cVar, bVar);
    }

    /* renamed from: b */
    public TopoTssLocalRepository get() {
        return c(this.f79405a.get(), this.f79406b.get());
    }
}
