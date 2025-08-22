package com.google.android.datatransport.runtime.dagger.internal;

import sl.a;

public final class o<T> implements a<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f21156c = new Object();

    /* renamed from: d  reason: collision with root package name */
    static final /* synthetic */ boolean f21157d = false;

    /* renamed from: a  reason: collision with root package name */
    private volatile a<T> f21158a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Object f21159b = f21156c;

    private o(a<T> aVar) {
        this.f21158a = aVar;
    }

    public static <P extends a<T>, T> a<T> a(P p10) {
        return ((p10 instanceof o) || (p10 instanceof d)) ? p10 : new o((a) k.b(p10));
    }

    public T get() {
        T t10 = this.f21159b;
        if (t10 != f21156c) {
            return t10;
        }
        a<T> aVar = this.f21158a;
        if (aVar == null) {
            return this.f21159b;
        }
        T t11 = aVar.get();
        this.f21159b = t11;
        this.f21158a = null;
        return t11;
    }
}
