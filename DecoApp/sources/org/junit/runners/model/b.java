package org.junit.runners.model;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

public class b extends c<b> {

    /* renamed from: a  reason: collision with root package name */
    private final Field f103453a;

    b(Field field) {
        if (field != null) {
            this.f103453a = field;
            return;
        }
        throw new NullPointerException("FrameworkField cannot be created without an underlying field.");
    }

    public Class<?> a() {
        return this.f103453a.getDeclaringClass();
    }

    /* access modifiers changed from: protected */
    public int b() {
        return this.f103453a.getModifiers();
    }

    public String c() {
        return j().getName();
    }

    public Class<?> d() {
        return this.f103453a.getType();
    }

    public <T extends Annotation> T getAnnotation(Class<T> cls) {
        return this.f103453a.getAnnotation(cls);
    }

    public Annotation[] getAnnotations() {
        return this.f103453a.getAnnotations();
    }

    public Object i(Object obj) throws IllegalArgumentException, IllegalAccessException {
        return this.f103453a.get(obj);
    }

    public Field j() {
        return this.f103453a;
    }

    /* renamed from: k */
    public boolean g(b bVar) {
        return bVar.c().equals(c());
    }

    public String toString() {
        return this.f103453a.toString();
    }
}
