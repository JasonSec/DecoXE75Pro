package org.junit.internal.runners.model;

import java.lang.reflect.InvocationTargetException;

public abstract class b {
    public Object a() throws Throwable {
        try {
            return b();
        } catch (InvocationTargetException e10) {
            throw e10.getTargetException();
        }
    }

    /* access modifiers changed from: protected */
    public abstract Object b() throws Throwable;
}
