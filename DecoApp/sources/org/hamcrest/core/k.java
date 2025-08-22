package org.hamcrest.core;

import org.hamcrest.Factory;
import org.hamcrest.b;
import org.hamcrest.g;
import org.hamcrest.j;

public class k<T> extends b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final j<T> f102872a;

    public k(j<T> jVar) {
        this.f102872a = jVar;
    }

    @Factory
    public static <T> j<T> d(T t10) {
        return e(i.h(t10));
    }

    @Factory
    public static <T> j<T> e(j<T> jVar) {
        return new k(jVar);
    }

    public boolean c(Object obj) {
        return !this.f102872a.c(obj);
    }

    public void describeTo(g gVar) {
        gVar.c("not ").b(this.f102872a);
    }
}
