package com.tplink.tpm5.component.parentalcontrol.avira.scaffold.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class a implements e<TopoParentControlScaffoldRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f75677a;

    public a(sl.a<c> aVar) {
        this.f75677a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static TopoParentControlScaffoldRepository c(c cVar) {
        return new TopoParentControlScaffoldRepository(cVar);
    }

    /* renamed from: b */
    public TopoParentControlScaffoldRepository get() {
        return c(this.f75677a.get());
    }
}
