package org.junit.runners.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.internal.runners.b;
import org.junit.runner.g;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    private final Set<Class<?>> f103459a = new HashSet();

    private List<g> f(Class<?>[] clsArr) {
        ArrayList arrayList = new ArrayList();
        for (Class<?> g10 : clsArr) {
            g g11 = g(g10);
            if (g11 != null) {
                arrayList.add(g11);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    public Class<?> a(Class<?> cls) throws InitializationError {
        if (this.f103459a.add(cls)) {
            return cls;
        }
        throw new InitializationError(String.format("class '%s' (possibly indirectly) contains itself as a SuiteClass", new Object[]{cls.getName()}));
    }

    /* access modifiers changed from: package-private */
    public void b(Class<?> cls) {
        this.f103459a.remove(cls);
    }

    public abstract g c(Class<?> cls) throws Throwable;

    public List<g> d(Class<?> cls, List<Class<?>> list) throws InitializationError {
        return e(cls, (Class[]) list.toArray(new Class[0]));
    }

    public List<g> e(Class<?> cls, Class<?>[] clsArr) throws InitializationError {
        a(cls);
        try {
            return f(clsArr);
        } finally {
            b(cls);
        }
    }

    public g g(Class<?> cls) {
        try {
            return c(cls);
        } catch (Throwable th2) {
            return new b(cls, th2);
        }
    }
}
