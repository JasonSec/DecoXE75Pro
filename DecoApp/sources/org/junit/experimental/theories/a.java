package org.junit.experimental.theories;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class a {

    /* renamed from: c  reason: collision with root package name */
    private static final Map<Class<?>, Class<?>> f103264c = a();

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f103265a;

    /* renamed from: b  reason: collision with root package name */
    private final Annotation[] f103266b;

    private a(Class<?> cls, Annotation[] annotationArr) {
        this.f103265a = cls;
        this.f103266b = annotationArr;
    }

    private static Map<Class<?>, Class<?>> a() {
        HashMap hashMap = new HashMap();
        l(hashMap, Boolean.TYPE, Boolean.class);
        l(hashMap, Byte.TYPE, Byte.class);
        l(hashMap, Short.TYPE, Short.class);
        l(hashMap, Character.TYPE, Character.class);
        l(hashMap, Integer.TYPE, Integer.class);
        l(hashMap, Long.TYPE, Long.class);
        l(hashMap, Float.TYPE, Float.class);
        l(hashMap, Double.TYPE, Double.class);
        return Collections.unmodifiableMap(hashMap);
    }

    private <T extends Annotation> T f(Annotation[] annotationArr, Class<T> cls, int i10) {
        if (i10 == 0) {
            return null;
        }
        int length = annotationArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            T t10 = annotationArr[i11];
            if (cls.isInstance(t10) || (t10 = f(t10.annotationType().getAnnotations(), cls, i10 - 1)) != null) {
                return (Annotation) cls.cast(t10);
            }
        }
        return null;
    }

    private boolean k(Class<?> cls, Class<?> cls2) {
        Map<Class<?>, Class<?>> map = f103264c;
        if (map.containsKey(cls2)) {
            return cls.isAssignableFrom(map.get(cls2));
        }
        return false;
    }

    private static <T> void l(Map<T, T> map, T t10, T t11) {
        map.put(t10, t11);
        map.put(t11, t10);
    }

    public static ArrayList<a> m(Method method) {
        return n(method.getParameterTypes(), method.getParameterAnnotations());
    }

    private static ArrayList<a> n(Class<?>[] clsArr, Annotation[][] annotationArr) {
        ArrayList<a> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < clsArr.length; i10++) {
            arrayList.add(new a(clsArr[i10], annotationArr[i10]));
        }
        return arrayList;
    }

    public static List<a> o(Constructor<?> constructor) {
        return n(constructor.getParameterTypes(), constructor.getParameterAnnotations());
    }

    public boolean b(Class<?> cls) {
        return this.f103265a.isAssignableFrom(cls) || k(this.f103265a, cls);
    }

    public boolean c(Object obj) {
        return obj == null ? !this.f103265a.isPrimitive() : b(obj.getClass());
    }

    public boolean d(Class<?> cls) {
        return cls.isAssignableFrom(this.f103265a) || k(cls, this.f103265a) || b(cls);
    }

    public <T extends Annotation> T e(Class<T> cls) {
        return f(this.f103266b, cls, 3);
    }

    public <T extends Annotation> T g(Class<T> cls) {
        for (Annotation next : h()) {
            if (cls.isInstance(next)) {
                return (Annotation) cls.cast(next);
            }
        }
        return null;
    }

    public List<Annotation> h() {
        return Arrays.asList(this.f103266b);
    }

    public Class<?> i() {
        return this.f103265a;
    }

    public boolean j(Class<? extends Annotation> cls) {
        return g(cls) != null;
    }
}
