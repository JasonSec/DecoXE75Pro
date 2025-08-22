package com.tplink.tpm5.component.more.report.avira.repository;

import ae.g;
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
public final class f implements e<TopoReportRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f64460a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c> f64461b;

    /* renamed from: c  reason: collision with root package name */
    private final a<g> f64462c;

    public f(a<Context> aVar, a<c> aVar2, a<g> aVar3) {
        this.f64460a = aVar;
        this.f64461b = aVar2;
        this.f64462c = aVar3;
    }

    public static f a(a<Context> aVar, a<c> aVar2, a<g> aVar3) {
        return new f(aVar, aVar2, aVar3);
    }

    public static TopoReportRepository c(Context context, c cVar, g gVar) {
        return new TopoReportRepository(context, cVar, gVar);
    }

    /* renamed from: b */
    public TopoReportRepository get() {
        return c(this.f64460a.get(), this.f64461b.get(), this.f64462c.get());
    }
}
