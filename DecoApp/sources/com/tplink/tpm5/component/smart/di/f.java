package com.tplink.tpm5.component.smart.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import k5.b;
import sl.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class f implements e<b> {

    /* renamed from: a  reason: collision with root package name */
    private final a<c> f79124a;

    public f(a<c> aVar) {
        this.f79124a = aVar;
    }

    public static f a(a<c> aVar) {
        return new f(aVar);
    }

    public static b c(c cVar) {
        return (b) j.f(SmartModule.f79114a.e(cVar));
    }

    /* renamed from: b */
    public b get() {
        return c(this.f79124a.get());
    }
}
