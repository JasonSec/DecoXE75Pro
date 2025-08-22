package com.google.android.datatransport.runtime.dagger.internal;

import q2.a;

public final class f<T> implements e<T>, a<T> {

    /* renamed from: b  reason: collision with root package name */
    private static final f<Object> f21142b = new f<>((Object) null);

    /* renamed from: a  reason: collision with root package name */
    private final T f21143a;

    private f(T t10) {
        this.f21143a = t10;
    }

    public static <T> e<T> a(T t10) {
        return new f(k.c(t10, "instance cannot be null"));
    }

    public static <T> e<T> b(T t10) {
        return t10 == null ? c() : new f(t10);
    }

    private static <T> f<T> c() {
        return f21142b;
    }

    public T get() {
        return this.f21143a;
    }
}
