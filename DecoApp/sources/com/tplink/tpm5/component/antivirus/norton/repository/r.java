package com.tplink.tpm5.component.antivirus.norton.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class r implements e<TopoPortCheckerRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f59864a;

    public r(a<c> aVar) {
        this.f59864a = aVar;
    }

    public static r a(a<c> aVar) {
        return new r(aVar);
    }

    public static TopoPortCheckerRepository c(c cVar) {
        return new TopoPortCheckerRepository(cVar);
    }

    /* renamed from: b */
    public TopoPortCheckerRepository get() {
        return c(this.f59864a.get());
    }
}
