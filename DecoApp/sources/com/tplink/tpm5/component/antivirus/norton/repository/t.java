package com.tplink.tpm5.component.antivirus.norton.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import mb.d;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class t implements e<TopoPublicIpLookupRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f59867a;

    /* renamed from: b  reason: collision with root package name */
    private final a<d> f59868b;

    public t(a<c> aVar, a<d> aVar2) {
        this.f59867a = aVar;
        this.f59868b = aVar2;
    }

    public static t a(a<c> aVar, a<d> aVar2) {
        return new t(aVar, aVar2);
    }

    public static TopoPublicIpLookupRepository c(c cVar, d dVar) {
        return new TopoPublicIpLookupRepository(cVar, dVar);
    }

    /* renamed from: b */
    public TopoPublicIpLookupRepository get() {
        return c(this.f59867a.get(), this.f59868b.get());
    }
}
