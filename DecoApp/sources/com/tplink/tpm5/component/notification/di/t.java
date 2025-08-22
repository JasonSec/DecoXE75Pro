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
public final class t implements e<h> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final t f75204a = new t();

        private a() {
        }
    }

    public static t a() {
        return a.f75204a;
    }

    public static h c() {
        return (h) j.f(b.f75185a.r());
    }

    /* renamed from: b */
    public h get() {
        return c();
    }
}
