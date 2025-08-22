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
public final class x0 implements e<TopoScanRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f59793a;

    public x0(a<c> aVar) {
        this.f59793a = aVar;
    }

    public static x0 a(a<c> aVar) {
        return new x0(aVar);
    }

    public static TopoScanRepository c(c cVar) {
        return new TopoScanRepository(cVar);
    }

    /* renamed from: b */
    public TopoScanRepository get() {
        return c(this.f59793a.get());
    }
}
