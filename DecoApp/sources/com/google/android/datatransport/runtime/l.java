package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.dagger.internal.e;
import com.google.android.datatransport.runtime.dagger.internal.k;
import java.util.concurrent.Executor;

public final class l implements e<Executor> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final l f21212a = new l();

        private a() {
        }
    }

    public static l a() {
        return a.f21212a;
    }

    public static Executor b() {
        return (Executor) k.c(k.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* renamed from: c */
    public Executor get() {
        return b();
    }
}
