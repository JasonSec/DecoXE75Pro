package org.junit.internal.runners;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;

@Deprecated
public class i {

    /* renamed from: a  reason: collision with root package name */
    private final Method f103322a;

    /* renamed from: b  reason: collision with root package name */
    private h f103323b;

    public i(Method method, h hVar) {
        this.f103322a = method;
        this.f103323b = hVar;
    }

    /* access modifiers changed from: package-private */
    public boolean a() {
        return d() != null;
    }

    /* access modifiers changed from: package-private */
    public List<Method> b() {
        return this.f103323b.b(After.class);
    }

    /* access modifiers changed from: package-private */
    public List<Method> c() {
        return this.f103323b.b(Before.class);
    }

    /* access modifiers changed from: protected */
    public Class<? extends Throwable> d() {
        Test test = (Test) this.f103322a.getAnnotation(Test.class);
        if (test == null || test.expected() == Test.None.class) {
            return null;
        }
        return test.expected();
    }

    public long e() {
        Test test = (Test) this.f103322a.getAnnotation(Test.class);
        if (test == null) {
            return 0;
        }
        return test.timeout();
    }

    public void f(Object obj) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        this.f103322a.invoke(obj, new Object[0]);
    }

    public boolean g() {
        return this.f103322a.getAnnotation(Ignore.class) != null;
    }

    /* access modifiers changed from: package-private */
    public boolean h(Throwable th2) {
        return !d().isAssignableFrom(th2.getClass());
    }
}
