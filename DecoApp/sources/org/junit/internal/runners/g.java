package org.junit.internal.runners;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import junit.framework.Test;
import junit.runner.a;

public class g extends c {
    public g(Class<?> cls) throws Throwable {
        super(k(cls));
    }

    public static Test k(Class<?> cls) throws Throwable {
        try {
            Method method = cls.getMethod(a.f92198b, new Class[0]);
            if (Modifier.isStatic(method.getModifiers())) {
                return (Test) method.invoke((Object) null, new Object[0]);
            }
            throw new Exception(cls.getName() + ".suite() must be static");
        } catch (InvocationTargetException e10) {
            throw e10.getCause();
        }
    }
}
