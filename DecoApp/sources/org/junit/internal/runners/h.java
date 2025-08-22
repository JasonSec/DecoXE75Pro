package org.junit.internal.runners;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.internal.f;

@Deprecated
public class h {

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f103321a;

    public h(Class<?> cls) {
        this.f103321a = cls;
    }

    private List<Class<?>> g(Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        for (Class<? super Object> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
            arrayList.add(cls2);
        }
        return arrayList;
    }

    private boolean i(Method method, Method method2) {
        if (!method2.getName().equals(method.getName()) || method2.getParameterTypes().length != method.getParameterTypes().length) {
            return false;
        }
        for (int i10 = 0; i10 < method2.getParameterTypes().length; i10++) {
            if (!method2.getParameterTypes()[i10].equals(method.getParameterTypes()[i10])) {
                return false;
            }
        }
        return true;
    }

    private boolean j(Method method, List<Method> list) {
        for (Method i10 : list) {
            if (i(method, i10)) {
                return true;
            }
        }
        return false;
    }

    private boolean k(Class<? extends Annotation> cls) {
        return cls.equals(Before.class) || cls.equals(BeforeClass.class);
    }

    /* access modifiers changed from: package-private */
    public List<Method> a() {
        return b(AfterClass.class);
    }

    public List<Method> b(Class<? extends Annotation> cls) {
        ArrayList arrayList = new ArrayList();
        for (Class<?> a10 : g(this.f103321a)) {
            for (Method method : f.a(a10)) {
                if (method.getAnnotation(cls) != null && !j(method, arrayList)) {
                    arrayList.add(method);
                }
            }
        }
        if (k(cls)) {
            Collections.reverse(arrayList);
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    public List<Method> c() {
        return b(BeforeClass.class);
    }

    public Constructor<?> d() throws SecurityException, NoSuchMethodException {
        return this.f103321a.getConstructor(new Class[0]);
    }

    public Class<?> e() {
        return this.f103321a;
    }

    public String f() {
        return this.f103321a.getName();
    }

    public List<Method> h() {
        return b(Test.class);
    }
}
