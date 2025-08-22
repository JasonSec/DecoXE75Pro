package com.tplink.tpm5.component.more.ipreservation.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<t5.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f63441a;

    public a(sl.a<c> aVar) {
        this.f63441a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static t5.a c(c cVar) {
        return (t5.a) j.f(AddressReservationModule.f63439a.a(cVar));
    }

    /* renamed from: b */
    public t5.a get() {
        return c(this.f63441a.get());
    }
}
