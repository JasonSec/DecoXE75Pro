package org.junit.internal.builders;

import junit.runner.a;
import org.junit.runner.g;
import org.junit.runners.model.f;

public class h extends f {
    public g c(Class<?> cls) throws Throwable {
        if (h(cls)) {
            return new org.junit.internal.runners.g(cls);
        }
        return null;
    }

    public boolean h(Class<?> cls) {
        try {
            cls.getMethod(a.f92198b, new Class[0]);
            return true;
        } catch (NoSuchMethodException unused) {
            return false;
        }
    }
}
