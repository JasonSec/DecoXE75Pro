package com.tplink.tpm5.component.parentalcontrol.avira;

import com.tplink.apps.data.parentalcontrols.onthego.repository.v0;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.j;
import sl.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class e implements dagger.internal.e<v0> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f75520a;

    public e(a<c> aVar) {
        this.f75520a = aVar;
    }

    public static e a(a<c> aVar) {
        return new e(aVar);
    }

    public static v0 c(c cVar) {
        return (v0) j.f(ParentalControlModule.f75320a.e(cVar));
    }

    /* renamed from: b */
    public v0 get() {
        return c(this.f75520a.get());
    }
}
