package com.tplink.tpm5.component.notification.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;

@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata({"com.tplink.apps.network.notification.model.CustomIconRes"})
public final class f implements e<Integer> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final f f75190a = new f();

        private a() {
        }
    }

    public static f a() {
        return a.f75190a;
    }

    public static int c() {
        return b.f75185a.d();
    }

    /* renamed from: b */
    public Integer get() {
        return Integer.valueOf(c());
    }
}
