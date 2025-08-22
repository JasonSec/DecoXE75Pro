package com.tplink.tpm5.component.more.rebootschedule.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<o4.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f64406a;

    public a(sl.a<c> aVar) {
        this.f64406a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static o4.a c(c cVar) {
        return (o4.a) j.f(RebootScheduleModule.f64404a.a(cVar));
    }

    /* renamed from: b */
    public o4.a get() {
        return c(this.f64406a.get());
    }
}
