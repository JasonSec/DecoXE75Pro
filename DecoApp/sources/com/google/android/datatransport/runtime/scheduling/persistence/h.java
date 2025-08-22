package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.e;
import com.google.android.datatransport.runtime.dagger.internal.k;
import sl.a;

public final class h implements e<String> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f21361a;

    public h(a<Context> aVar) {
        this.f21361a = aVar;
    }

    public static h a(a<Context> aVar) {
        return new h(aVar);
    }

    public static String c(Context context) {
        return (String) k.c(f.d(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* renamed from: b */
    public String get() {
        return c(this.f21361a.get());
    }
}
