package org.hamcrest.core;

import org.hamcrest.Factory;
import org.hamcrest.b;
import org.hamcrest.g;
import org.hamcrest.j;

public class f<T> extends b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final j<T> f102866a;

    public f(j<T> jVar) {
        this.f102866a = jVar;
    }

    @Deprecated
    @Factory
    public static <T> j<T> d(Class<T> cls) {
        return f(j.f(cls));
    }

    @Factory
    public static <T> j<T> e(T t10) {
        return f(i.h(t10));
    }

    @Factory
    public static <T> j<T> f(j<T> jVar) {
        return new f(jVar);
    }

    @Factory
    public static <T> j<T> g(Class<T> cls) {
        return f(j.f(cls));
    }

    public void a(Object obj, g gVar) {
        this.f102866a.a(obj, gVar);
    }

    public boolean c(Object obj) {
        return this.f102866a.c(obj);
    }

    public void describeTo(g gVar) {
        gVar.c("is ").b(this.f102866a);
    }
}
