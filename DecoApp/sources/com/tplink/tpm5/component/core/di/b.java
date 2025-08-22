package com.tplink.tpm5.component.core.di;

import ae.g;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class b implements e<g> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final b f60579a = new b();

        private a() {
        }
    }

    public static b a() {
        return a.f60579a;
    }

    public static g c() {
        return (g) j.f(a.f60578a.b());
    }

    /* renamed from: b */
    public g get() {
        return c();
    }
}
