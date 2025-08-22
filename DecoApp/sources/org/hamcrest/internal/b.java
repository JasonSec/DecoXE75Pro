package org.hamcrest.internal;

import java.lang.reflect.Method;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final String f102885a;

    /* renamed from: b  reason: collision with root package name */
    private final int f102886b;

    /* renamed from: c  reason: collision with root package name */
    private final int f102887c;

    public b(String str, int i10, int i11) {
        this.f102885a = str;
        this.f102886b = i10;
        this.f102887c = i11;
    }

    /* access modifiers changed from: protected */
    public boolean a(Method method) {
        return method.getName().equals(this.f102885a) && method.getParameterTypes().length == this.f102886b && !method.isSynthetic();
    }

    /* access modifiers changed from: protected */
    public Class<?> b(Method method) {
        return method.getParameterTypes()[this.f102887c];
    }

    public Class<?> c(Class<?> cls) {
        while (true) {
            Class<? super Object> cls2 = cls;
            if (cls2 != Object.class) {
                for (Method method : cls2.getDeclaredMethods()) {
                    if (a(method)) {
                        return b(method);
                    }
                }
                cls2 = cls2.getSuperclass();
            } else {
                throw new Error("Cannot determine correct type for " + this.f102885a + "() method.");
            }
        }
    }
}
