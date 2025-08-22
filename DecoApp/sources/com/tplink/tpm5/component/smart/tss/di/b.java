package com.tplink.tpm5.component.smart.tss.di;

import com.tplink.apps.data.tss.repository.f;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import sl.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class b implements e<f> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f79382a;

    public b(a<c> aVar) {
        this.f79382a = aVar;
    }

    public static b a(a<c> aVar) {
        return new b(aVar);
    }

    public static f c(c cVar) {
        return (f) j.f(TssModule.f79380a.b(cVar));
    }

    /* renamed from: b */
    public f get() {
        return c(this.f79382a.get());
    }
}
