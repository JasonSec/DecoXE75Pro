package com.google.gson;

import com.google.gson.internal.a;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final Field f26025a;

    public b(Field field) {
        a.b(field);
        this.f26025a = field;
    }

    /* access modifiers changed from: package-private */
    public Object a(Object obj) throws IllegalAccessException {
        return this.f26025a.get(obj);
    }

    public <T extends Annotation> T b(Class<T> cls) {
        return this.f26025a.getAnnotation(cls);
    }

    public Collection<Annotation> c() {
        return Arrays.asList(this.f26025a.getAnnotations());
    }

    public Class<?> d() {
        return this.f26025a.getType();
    }

    public Type e() {
        return this.f26025a.getGenericType();
    }

    public Class<?> f() {
        return this.f26025a.getDeclaringClass();
    }

    public String g() {
        return this.f26025a.getName();
    }

    public boolean h(int i10) {
        return (i10 & this.f26025a.getModifiers()) != 0;
    }

    /* access modifiers changed from: package-private */
    public boolean i() {
        return this.f26025a.isSynthetic();
    }
}
