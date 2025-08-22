package com.tplink.tpm5.component.more.ecomode.advanced.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class r implements e<TopoEcoModeAdvancedRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f62722a;

    public r(a<c> aVar) {
        this.f62722a = aVar;
    }

    public static r a(a<c> aVar) {
        return new r(aVar);
    }

    public static TopoEcoModeAdvancedRepository c(c cVar) {
        return new TopoEcoModeAdvancedRepository(cVar);
    }

    /* renamed from: b */
    public TopoEcoModeAdvancedRepository get() {
        return c(this.f62722a.get());
    }
}
