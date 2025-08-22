package com.tplink.tpm5.component.parentalcontrol.avira.onthego.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class f implements e<TopoOnTheGoRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f75673a;

    public f(a<c> aVar) {
        this.f75673a = aVar;
    }

    public static f a(a<c> aVar) {
        return new f(aVar);
    }

    public static TopoOnTheGoRepository c(c cVar) {
        return new TopoOnTheGoRepository(cVar);
    }

    /* renamed from: b */
    public TopoOnTheGoRepository get() {
        return c(this.f75673a.get());
    }
}
