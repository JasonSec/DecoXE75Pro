package com.tplink.tpm5.component.notification.di;

import com.tplink.apps.network.notification.h;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class c implements e<h> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final c f75187a = new c();

        private a() {
        }
    }

    public static c a() {
        return a.f75187a;
    }

    public static h c() {
        return (h) j.f(b.f75185a.a());
    }

    /* renamed from: b */
    public h get() {
        return c();
    }
}
