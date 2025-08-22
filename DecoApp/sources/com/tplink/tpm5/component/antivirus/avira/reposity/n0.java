package com.tplink.tpm5.component.antivirus.avira.reposity;

import ae.g;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class n0 implements e<TopoAntivirusRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f59759a;

    /* renamed from: b  reason: collision with root package name */
    private final a<g> f59760b;

    public n0(a<c> aVar, a<g> aVar2) {
        this.f59759a = aVar;
        this.f59760b = aVar2;
    }

    public static n0 a(a<c> aVar, a<g> aVar2) {
        return new n0(aVar, aVar2);
    }

    public static TopoAntivirusRepository c(c cVar, g gVar) {
        return new TopoAntivirusRepository(cVar, gVar);
    }

    /* renamed from: b */
    public TopoAntivirusRepository get() {
        return c(this.f59759a.get(), this.f59760b.get());
    }
}
