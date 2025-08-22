package com.tplink.tpm5.component.notification.di;

import com.tplink.apps.network.notification.h;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;

@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class j implements e<h> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final j f75194a = new j();

        private a() {
        }
    }

    public static j a() {
        return a.f75194a;
    }

    public static h c() {
        return (h) dagger.internal.j.f(b.f75185a.h());
    }

    /* renamed from: b */
    public h get() {
        return c();
    }
}
