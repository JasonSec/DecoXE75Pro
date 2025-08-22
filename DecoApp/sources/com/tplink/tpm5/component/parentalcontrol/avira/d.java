package com.tplink.tpm5.component.parentalcontrol.avira;

import com.tplink.apps.data.parentalcontrols.athome.repository.a;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class d implements e<a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f75519a;

    public d(sl.a<c> aVar) {
        this.f75519a = aVar;
    }

    public static d a(sl.a<c> aVar) {
        return new d(aVar);
    }

    public static a c(c cVar) {
        return (a) j.f(ParentalControlModule.f75320a.d(cVar));
    }

    /* renamed from: b */
    public a get() {
        return c(this.f75519a.get());
    }
}
