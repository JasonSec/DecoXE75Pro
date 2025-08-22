package com.tplink.tpm5.component.notification.di;

import com.tplink.apps.network.notification.h;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.j;

@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class e implements dagger.internal.e<h> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final e f75189a = new e();

        private a() {
        }
    }

    public static e a() {
        return a.f75189a;
    }

    public static h c() {
        return (h) j.f(b.f75185a.c());
    }

    /* renamed from: b */
    public h get() {
        return c();
    }
}
