package com.tplink.tpm5.component.antivirus.avira.di;

import com.tplink.apps.data.security.homeshield.repository.m0;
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
public final class b implements e<m0> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f59700a;

    public b(a<c> aVar) {
        this.f59700a = aVar;
    }

    public static b a(a<c> aVar) {
        return new b(aVar);
    }

    public static m0 c(c cVar) {
        return (m0) j.f(SecurityModule.f59697a.c(cVar));
    }

    /* renamed from: b */
    public m0 get() {
        return c(this.f59700a.get());
    }
}
