package com.tplink.tpm5.component.account.accessibility.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class b implements e<d4.a> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final b f58283a = new b();

        private a() {
        }
    }

    public static b a() {
        return a.f58283a;
    }

    public static d4.a c() {
        return (d4.a) j.f(a.f58282a.a());
    }

    /* renamed from: b */
    public d4.a get() {
        return c();
    }
}
