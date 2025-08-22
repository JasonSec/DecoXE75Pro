package com.tplink.tpm5.component.antivirus.avira.di;

import ae.g;
import com.tplink.apps.data.security.homeshield.repository.l0;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<l0> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f59698a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<g> f59699b;

    public a(sl.a<c> aVar, sl.a<g> aVar2) {
        this.f59698a = aVar;
        this.f59699b = aVar2;
    }

    public static a a(sl.a<c> aVar, sl.a<g> aVar2) {
        return new a(aVar, aVar2);
    }

    public static l0 c(c cVar, g gVar) {
        return (l0) j.f(SecurityModule.f59697a.a(cVar, gVar));
    }

    /* renamed from: b */
    public l0 get() {
        return c(this.f59698a.get(), this.f59699b.get());
    }
}
