package com.tplink.tpm5.component.more.ecomode.general.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class i implements e<TopoEcoModeGeneralRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f62748a;

    public i(a<c> aVar) {
        this.f62748a = aVar;
    }

    public static i a(a<c> aVar) {
        return new i(aVar);
    }

    public static TopoEcoModeGeneralRepository c(c cVar) {
        return new TopoEcoModeGeneralRepository(cVar);
    }

    /* renamed from: b */
    public TopoEcoModeGeneralRepository get() {
        return c(this.f62748a.get());
    }
}
