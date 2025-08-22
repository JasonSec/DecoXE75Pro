package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.e;
import sl.a;

public final class j implements e<i> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f21106a;

    /* renamed from: b  reason: collision with root package name */
    private final a<com.google.android.datatransport.runtime.time.a> f21107b;

    /* renamed from: c  reason: collision with root package name */
    private final a<com.google.android.datatransport.runtime.time.a> f21108c;

    public j(a<Context> aVar, a<com.google.android.datatransport.runtime.time.a> aVar2, a<com.google.android.datatransport.runtime.time.a> aVar3) {
        this.f21106a = aVar;
        this.f21107b = aVar2;
        this.f21108c = aVar3;
    }

    public static j a(a<Context> aVar, a<com.google.android.datatransport.runtime.time.a> aVar2, a<com.google.android.datatransport.runtime.time.a> aVar3) {
        return new j(aVar, aVar2, aVar3);
    }

    public static i c(Context context, com.google.android.datatransport.runtime.time.a aVar, com.google.android.datatransport.runtime.time.a aVar2) {
        return new i(context, aVar, aVar2);
    }

    /* renamed from: b */
    public i get() {
        return c(this.f21106a.get(), this.f21107b.get(), this.f21108c.get());
    }
}
