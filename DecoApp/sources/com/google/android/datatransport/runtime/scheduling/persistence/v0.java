package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.e;
import sl.a;

public final class v0 implements e<u0> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f21428a;

    /* renamed from: b  reason: collision with root package name */
    private final a<String> f21429b;

    /* renamed from: c  reason: collision with root package name */
    private final a<Integer> f21430c;

    public v0(a<Context> aVar, a<String> aVar2, a<Integer> aVar3) {
        this.f21428a = aVar;
        this.f21429b = aVar2;
        this.f21430c = aVar3;
    }

    public static v0 a(a<Context> aVar, a<String> aVar2, a<Integer> aVar3) {
        return new v0(aVar, aVar2, aVar3);
    }

    public static u0 c(Context context, String str, int i10) {
        return new u0(context, str, i10);
    }

    /* renamed from: b */
    public u0 get() {
        return c(this.f21428a.get(), this.f21429b.get(), this.f21430c.get().intValue());
    }
}
