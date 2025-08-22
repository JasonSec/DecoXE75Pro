package com.tplink.tpm5.component.antivirus.avira.reposity;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class t0 implements e<TopoAntivirusWhitelistRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f59786a;

    public t0(a<c> aVar) {
        this.f59786a = aVar;
    }

    public static t0 a(a<c> aVar) {
        return new t0(aVar);
    }

    public static TopoAntivirusWhitelistRepository c(c cVar) {
        return new TopoAntivirusWhitelistRepository(cVar);
    }

    /* renamed from: b */
    public TopoAntivirusWhitelistRepository get() {
        return c(this.f59786a.get());
    }
}
