package com.tplink.tpm5.component.more.report.avira.di;

import ae.g;
import android.content.Context;
import com.tplink.apps.data.report.repository.k;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.qualifiers.ApplicationContext"})
public final class a implements e<k> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<Context> f64442a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<c> f64443b;

    /* renamed from: c  reason: collision with root package name */
    private final sl.a<g> f64444c;

    public a(sl.a<Context> aVar, sl.a<c> aVar2, sl.a<g> aVar3) {
        this.f64442a = aVar;
        this.f64443b = aVar2;
        this.f64444c = aVar3;
    }

    public static a a(sl.a<Context> aVar, sl.a<c> aVar2, sl.a<g> aVar3) {
        return new a(aVar, aVar2, aVar3);
    }

    public static k c(Context context, c cVar, g gVar) {
        return (k) j.f(ReportModule.f64441a.a(context, cVar, gVar));
    }

    /* renamed from: b */
    public k get() {
        return c(this.f64442a.get(), this.f64443b.get(), this.f64444c.get());
    }
}
