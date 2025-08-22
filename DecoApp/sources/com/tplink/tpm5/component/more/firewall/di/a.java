package com.tplink.tpm5.component.more.firewall.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class a implements e<i4.a> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<c> f62751a;

    public a(sl.a<c> aVar) {
        this.f62751a = aVar;
    }

    public static a a(sl.a<c> aVar) {
        return new a(aVar);
    }

    public static i4.a c(c cVar) {
        return (i4.a) j.f(FirewallModule.f62749a.a(cVar));
    }

    /* renamed from: b */
    public i4.a get() {
        return c(this.f62751a.get());
    }
}
