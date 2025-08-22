package com.tplink.tpm5.component.more.trafficusage.repository;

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
public final class l1 implements e<TopoTrafficUsageRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f65528a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c> f65529b;

    public l1(a<Context> aVar, a<c> aVar2) {
        this.f65528a = aVar;
        this.f65529b = aVar2;
    }

    public static l1 a(a<Context> aVar, a<c> aVar2) {
        return new l1(aVar, aVar2);
    }

    public static TopoTrafficUsageRepository c(Context context, c cVar) {
        return new TopoTrafficUsageRepository(context, cVar);
    }

    /* renamed from: b */
    public TopoTrafficUsageRepository get() {
        return c(this.f65528a.get(), this.f65529b.get());
    }
}
