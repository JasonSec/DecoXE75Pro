package org.junit.internal;

public class a {
    public static Class<?> a(String str) throws ClassNotFoundException {
        return Class.forName(str, true, Thread.currentThread().getContextClassLoader());
    }
}
