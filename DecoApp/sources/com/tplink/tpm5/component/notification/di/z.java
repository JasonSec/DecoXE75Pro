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
public final class z implements e<h> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final z f75210a = new z();

        private a() {
        }
    }

    public static z a() {
        return a.f75210a;
    }

    public static h c() {
        return (h) j.f(b.f75185a.x());
    }

    /* renamed from: b */
    public h get() {
        return c();
    }
}
