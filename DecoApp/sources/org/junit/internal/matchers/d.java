package org.junit.internal.matchers;

import java.lang.reflect.Method;
import org.hamcrest.b;
import org.junit.internal.f;

@Deprecated
public abstract class d<T> extends b<T> {

    /* renamed from: a  reason: collision with root package name */
    private Class<?> f103296a;

    protected d() {
        this.f103296a = d(getClass());
    }

    protected d(Class<T> cls) {
        this.f103296a = cls;
    }

    private static Class<?> d(Class<?> cls) {
        while (true) {
            Class<? super Object> cls2 = cls;
            if (cls2 != Object.class) {
                for (Method method : f.a(cls2)) {
                    if (e(method)) {
                        return method.getParameterTypes()[0];
                    }
                }
                cls2 = cls2.getSuperclass();
            } else {
                throw new Error("Cannot determine correct type for matchesSafely() method.");
            }
        }
    }

    private static boolean e(Method method) {
        return method.getName().equals("matchesSafely") && method.getParameterTypes().length == 1 && !method.isSynthetic();
    }

    public final boolean c(Object obj) {
        return obj != null && this.f103296a.isInstance(obj) && f(obj);
    }

    public abstract boolean f(T t10);
}
