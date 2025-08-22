package com.tplink.tpm5.component.antivirus.norton.repository;

import android.content.Context;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.qualifiers.ApplicationContext"})
public final class p implements e<TopoNortonSecurityRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f59860a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c> f59861b;

    public p(a<Context> aVar, a<c> aVar2) {
        this.f59860a = aVar;
        this.f59861b = aVar2;
    }

    public static p a(a<Context> aVar, a<c> aVar2) {
        return new p(aVar, aVar2);
    }

    public static TopoNortonSecurityRepository c(Context context, c cVar) {
        return new TopoNortonSecurityRepository(context, cVar);
    }

    /* renamed from: b */
    public TopoNortonSecurityRepository get() {
        return c(this.f59860a.get(), this.f59861b.get());
    }
}
