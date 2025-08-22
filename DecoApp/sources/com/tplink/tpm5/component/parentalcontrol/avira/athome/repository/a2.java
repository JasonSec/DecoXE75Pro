package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class a2 implements e<TopoFamilyTimeRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f75357a;

    public a2(a<c> aVar) {
        this.f75357a = aVar;
    }

    public static a2 a(a<c> aVar) {
        return new a2(aVar);
    }

    public static TopoFamilyTimeRepository c(c cVar) {
        return new TopoFamilyTimeRepository(cVar);
    }

    /* renamed from: b */
    public TopoFamilyTimeRepository get() {
        return c(this.f75357a.get());
    }
}
