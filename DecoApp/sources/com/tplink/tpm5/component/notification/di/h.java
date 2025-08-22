package com.tplink.tpm5.component.notification.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class h implements e<com.tplink.apps.network.notification.h> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final h f75192a = new h();

        private a() {
        }
    }

    public static h a() {
        return a.f75192a;
    }

    public static com.tplink.apps.network.notification.h c() {
        return (com.tplink.apps.network.notification.h) j.f(b.f75185a.f());
    }

    /* renamed from: b */
    public com.tplink.apps.network.notification.h get() {
        return c();
    }
}
