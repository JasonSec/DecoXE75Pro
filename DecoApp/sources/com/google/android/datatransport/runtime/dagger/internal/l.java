package com.google.android.datatransport.runtime.dagger.internal;

import sl.a;

public final class l<T> implements a<q2.a<T>> {

    /* renamed from: b  reason: collision with root package name */
    static final /* synthetic */ boolean f21146b = false;

    /* renamed from: a  reason: collision with root package name */
    private final a<T> f21147a;

    private l(a<T> aVar) {
        this.f21147a = aVar;
    }

    public static <T> a<q2.a<T>> a(a<T> aVar) {
        return new l((a) k.b(aVar));
    }

    /* renamed from: b */
    public q2.a<T> get() {
        return d.a(this.f21147a);
    }
}
