package org.hamcrest.core;

import org.hamcrest.Factory;
import org.hamcrest.b;
import org.hamcrest.g;
import org.hamcrest.j;

public class m<T> extends b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f102873a;

    public m(T t10) {
        this.f102873a = t10;
    }

    @Factory
    public static <T> j<T> d(T t10) {
        return new m(t10);
    }

    @Factory
    public static <T> j<T> e(T t10) {
        return new m(t10);
    }

    public boolean c(Object obj) {
        return obj == this.f102873a;
    }

    public void describeTo(g gVar) {
        gVar.c("sameInstance(").d(this.f102873a).c(")");
    }
}
