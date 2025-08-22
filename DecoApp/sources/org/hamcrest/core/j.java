package org.hamcrest.core;

import org.hamcrest.Factory;
import org.hamcrest.g;
import org.hamcrest.h;

public class j extends h<Object> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f102870a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<?> f102871b;

    public j(Class<?> cls) {
        this.f102870a = cls;
        this.f102871b = g(cls);
    }

    @Factory
    public static <T> org.hamcrest.j<T> e(Class<T> cls) {
        return new j(cls);
    }

    @Factory
    public static <T> org.hamcrest.j<T> f(Class<?> cls) {
        return new j(cls);
    }

    private static Class<?> g(Class<?> cls) {
        return Boolean.TYPE.equals(cls) ? Boolean.class : Byte.TYPE.equals(cls) ? Byte.class : Character.TYPE.equals(cls) ? Character.class : Double.TYPE.equals(cls) ? Double.class : Float.TYPE.equals(cls) ? Float.class : Integer.TYPE.equals(cls) ? Integer.class : Long.TYPE.equals(cls) ? Long.class : Short.TYPE.equals(cls) ? Short.class : cls;
    }

    /* access modifiers changed from: protected */
    public boolean d(Object obj, g gVar) {
        String str;
        if (obj == null) {
            str = "null";
        } else if (this.f102871b.isInstance(obj)) {
            return true;
        } else {
            gVar = gVar.d(obj);
            str = " is a " + obj.getClass().getName();
        }
        gVar.c(str);
        return false;
    }

    public void describeTo(g gVar) {
        gVar.c("an instance of ").c(this.f102870a.getName());
    }
}
