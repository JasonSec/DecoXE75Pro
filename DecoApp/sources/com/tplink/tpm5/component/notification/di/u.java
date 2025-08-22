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
public final class u implements e<h> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final u f75205a = new u();

        private a() {
        }
    }

    public static u a() {
        return a.f75205a;
    }

    public static h c() {
        return (h) j.f(b.f75185a.s());
    }

    /* renamed from: b */
    public h get() {
        return c();
    }
}
