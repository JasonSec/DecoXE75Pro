package com.tplink.tpm5.component.more.wan.di;

import com.tplink.apps.feature.internet.wan.viewmodel.z;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import sl.a;

@ScopeMetadata("dagger.hilt.android.scopes.FragmentScoped")
@DaggerGenerated
@QualifierMetadata
public final class f implements e<z> {

    /* renamed from: a  reason: collision with root package name */
    private final a<com.tplink.tpm5.component.more.wan.di.factory.a> f70382a;

    public f(a<com.tplink.tpm5.component.more.wan.di.factory.a> aVar) {
        this.f70382a = aVar;
    }

    public static f a(a<com.tplink.tpm5.component.more.wan.di.factory.a> aVar) {
        return new f(aVar);
    }

    public static z c(com.tplink.tpm5.component.more.wan.di.factory.a aVar) {
        return (z) j.f(e.f70381a.a(aVar));
    }

    /* renamed from: b */
    public z get() {
        return c(this.f70382a.get());
    }
}
