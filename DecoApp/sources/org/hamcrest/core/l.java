package org.hamcrest.core;

import org.hamcrest.Factory;
import org.hamcrest.b;
import org.hamcrest.g;
import org.hamcrest.j;

public class l<T> extends b<T> {
    @Factory
    public static j<Object> d() {
        return k.e(f());
    }

    @Factory
    public static <T> j<T> e(Class<T> cls) {
        return k.e(g(cls));
    }

    @Factory
    public static j<Object> f() {
        return new l();
    }

    @Factory
    public static <T> j<T> g(Class<T> cls) {
        return new l();
    }

    public boolean c(Object obj) {
        return obj == null;
    }

    public void describeTo(g gVar) {
        gVar.c("null");
    }
}
