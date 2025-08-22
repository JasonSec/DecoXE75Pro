package com.tplink.tpm5.component.core.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class c implements e<com.tplink.libtpnetwork.mesh.context.c> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final c f60580a = new c();

        private a() {
        }
    }

    public static c a() {
        return a.f60580a;
    }

    public static com.tplink.libtpnetwork.mesh.context.c c() {
        return (com.tplink.libtpnetwork.mesh.context.c) j.f(a.f60578a.c());
    }

    /* renamed from: b */
    public com.tplink.libtpnetwork.mesh.context.c get() {
        return c();
    }
}
