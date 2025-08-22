package com.tplink.tpm5.component.core.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class f implements e<com.tplink.apps.network.cloud.basic.repo.a> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final f f60583a = new f();

        private a() {
        }
    }

    public static f a() {
        return a.f60583a;
    }

    public static com.tplink.apps.network.cloud.basic.repo.a c() {
        return (com.tplink.apps.network.cloud.basic.repo.a) j.f(a.f60578a.f());
    }

    /* renamed from: b */
    public com.tplink.apps.network.cloud.basic.repo.a get() {
        return c();
    }
}
