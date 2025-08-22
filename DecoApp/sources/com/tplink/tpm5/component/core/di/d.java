package com.tplink.tpm5.component.core.di;

import ae.o;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata
public final class d implements e<o> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final d f60581a = new d();

        private a() {
        }
    }

    public static d a() {
        return a.f60581a;
    }

    public static o c() {
        return (o) j.f(a.f60578a.d());
    }

    /* renamed from: b */
    public o get() {
        return c();
    }
}
