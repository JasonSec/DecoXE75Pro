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
public final class g implements e<TopoMacLookupRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f59850a;

    /* renamed from: b  reason: collision with root package name */
    private final a<d> f59851b;

    public g(a<c> aVar, a<d> aVar2) {
        this.f59850a = aVar;
        this.f59851b = aVar2;
    }

    public static g a(a<c> aVar, a<d> aVar2) {
        return new g(aVar, aVar2);
    }

    public static TopoMacLookupRepository c(c cVar, d dVar) {
        return new TopoMacLookupRepository(cVar, dVar);
    }

    /* renamed from: b */
    public TopoMacLookupRepository get() {
        return c(this.f59850a.get(), this.f59851b.get());
    }
}
