package com.tplink.libtputility.tlv.adapter;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class b {
    /* access modifiers changed from: private */
    public static /* synthetic */ Object c(Constructor constructor) {
        try {
            int length = constructor.getParameterTypes().length;
            return constructor.newInstance(length > 0 ? new Object[length] : null);
        } catch (InstantiationException e10) {
            throw new RuntimeException("Failed to invoke " + constructor + " with no args", e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException("Failed to invoke " + constructor + " with no args", e11.getTargetException());
        } catch (IllegalAccessException e12) {
            throw new AssertionError(e12);
        }
    }

    private <T> c<T> d(Class<? super T> cls) {
        Constructor<? super T> constructor;
        Constructor<? super T>[] declaredConstructors;
        try {
            constructor = cls.getDeclaredConstructor(new Class[0]);
        } catch (NoSuchMethodException unused) {
            constructor = null;
        }
        if (constructor == null && (declaredConstructors = cls.getDeclaredConstructors()) != null && declaredConstructors.length > 0) {
            constructor = declaredConstructors[0];
        }
        if (constructor == null) {
            return null;
        }
        return new a(constructor);
    }

    public <T> c<T> b(f<T> fVar) {
        return d(fVar.a());
    }
}
