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
public final class l implements e<h> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final l f75196a = new l();

        private a() {
        }
    }

    public static l a() {
        return a.f75196a;
    }

    public static h c() {
        return (h) j.f(b.f75185a.j());
    }

    /* renamed from: b */
    public h get() {
        return c();
    }
}
