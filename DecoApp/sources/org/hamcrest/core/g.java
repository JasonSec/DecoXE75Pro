package org.hamcrest.core;

import org.hamcrest.Factory;
import org.hamcrest.b;
import org.hamcrest.j;

public class g<T> extends b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final String f102867a;

    public g() {
        this("ANYTHING");
    }

    public g(String str) {
        this.f102867a = str;
    }

    @Factory
    public static j<Object> d() {
        return new g();
    }

    @Factory
    public static j<Object> e(String str) {
        return new g(str);
    }

    public boolean c(Object obj) {
        return true;
    }

    public void describeTo(org.hamcrest.g gVar) {
        gVar.c(this.f102867a);
    }
}
