package com.google.android.datatransport.runtime.time;

import com.google.android.datatransport.runtime.dagger.internal.k;

public final class e implements com.google.android.datatransport.runtime.dagger.internal.e<a> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final e f21436a = new e();

        private a() {
        }
    }

    public static e a() {
        return a.f21436a;
    }

    public static a c() {
        return (a) k.c(c.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* renamed from: b */
    public a get() {
        return c();
    }
}
