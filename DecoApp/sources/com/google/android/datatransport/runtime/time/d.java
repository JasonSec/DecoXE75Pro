package com.google.android.datatransport.runtime.time;

import com.google.android.datatransport.runtime.dagger.internal.e;
import com.google.android.datatransport.runtime.dagger.internal.k;

public final class d implements e<a> {

    private static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final d f21435a = new d();

        private a() {
        }
    }

    public static d a() {
        return a.f21435a;
    }

    public static a b() {
        return (a) k.c(c.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* renamed from: c */
    public a get() {
        return b();
    }
}
