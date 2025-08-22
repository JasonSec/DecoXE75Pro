package org.junit.runners.model;

import java.lang.reflect.Modifier;
import java.util.List;
import org.junit.runners.model.c;

public abstract class c<T extends c<T>> implements a {
    public abstract Class<?> a();

    /* access modifiers changed from: protected */
    public abstract int b();

    public abstract String c();

    public abstract Class<?> d();

    public boolean e() {
        return Modifier.isPublic(b());
    }

    /* access modifiers changed from: package-private */
    public boolean f(List<T> list) {
        for (T g10 : list) {
            if (g(g10)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public abstract boolean g(T t10);

    public boolean h() {
        return Modifier.isStatic(b());
    }
}
