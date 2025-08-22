package org.junit.runners.model;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.internal.f;

public class i implements a {

    /* renamed from: d  reason: collision with root package name */
    private static final b f103460d = new b();

    /* renamed from: e  reason: collision with root package name */
    private static final c f103461e = new c();

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f103462a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Class<? extends Annotation>, List<d>> f103463b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<Class<? extends Annotation>, List<b>> f103464c;

    private static class b implements Comparator<Field> {
        private b() {
        }

        /* renamed from: a */
        public int compare(Field field, Field field2) {
            return field.getName().compareTo(field2.getName());
        }
    }

    private static class c implements Comparator<d> {
        private c() {
        }

        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            return f.f103291b.compare(dVar.j(), dVar2.j());
        }
    }

    public i(Class<?> cls) {
        this.f103462a = cls;
        if (cls == null || cls.getConstructors().length <= 1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            s(linkedHashMap, linkedHashMap2);
            this.f103463b = q(linkedHashMap);
            this.f103464c = q(linkedHashMap2);
            return;
        }
        throw new IllegalArgumentException("Test class can only have one constructor");
    }

    protected static <T extends c<T>> void a(T t10, Map<Class<? extends Annotation>, List<T>> map) {
        Annotation[] annotations = t10.getAnnotations();
        int length = annotations.length;
        int i10 = 0;
        while (i10 < length) {
            Class<? extends Annotation> annotationType = annotations[i10].annotationType();
            List<? extends Annotation> f10 = f(map, annotationType, true);
            if (!t10.f(f10)) {
                if (r(annotationType)) {
                    f10.add(0, t10);
                } else {
                    f10.add(t10);
                }
                i10++;
            } else {
                return;
            }
        }
    }

    private <T> List<T> b(Map<?, List<T>> map) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (List<T> addAll : map.values()) {
            linkedHashSet.addAll(addAll);
        }
        return new ArrayList(linkedHashSet);
    }

    private static <T> List<T> f(Map<Class<? extends Annotation>, List<T>> map, Class<? extends Annotation> cls, boolean z10) {
        if (!map.containsKey(cls) && z10) {
            map.put(cls, new ArrayList());
        }
        List<T> list = map.get(cls);
        return list == null ? Collections.emptyList() : list;
    }

    private static Field[] m(Class<?> cls) {
        Field[] declaredFields = cls.getDeclaredFields();
        Arrays.sort(declaredFields, f103460d);
        return declaredFields;
    }

    private static List<Class<?>> n(Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        for (Class<? super Object> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
            arrayList.add(cls2);
        }
        return arrayList;
    }

    private static <T extends c<T>> Map<Class<? extends Annotation>, List<T>> q(Map<Class<? extends Annotation>, List<T>> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : map.entrySet()) {
            linkedHashMap.put(next.getKey(), Collections.unmodifiableList((List) next.getValue()));
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }

    private static boolean r(Class<? extends Annotation> cls) {
        return cls.equals(Before.class) || cls.equals(BeforeClass.class);
    }

    public <T> List<T> c(Object obj, Class<? extends Annotation> cls, Class<T> cls2) {
        ArrayList arrayList = new ArrayList();
        for (b i10 : e(cls)) {
            try {
                Object i11 = i10.i(obj);
                if (cls2.isInstance(i11)) {
                    arrayList.add(cls2.cast(i11));
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("How did getFields return a field we couldn't access?", e10);
            }
        }
        return arrayList;
    }

    public List<b> d() {
        return b(this.f103464c);
    }

    public List<b> e(Class<? extends Annotation> cls) {
        return Collections.unmodifiableList(f(this.f103464c, cls, false));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.f103462a == ((i) obj).f103462a;
        }
        return false;
    }

    public <T> List<T> g(Object obj, Class<? extends Annotation> cls, Class<T> cls2) {
        ArrayList arrayList = new ArrayList();
        for (d next : i(cls)) {
            try {
                if (cls2.isAssignableFrom(next.l())) {
                    arrayList.add(cls2.cast(next.m(obj, new Object[0])));
                }
            } catch (Throwable th2) {
                throw new RuntimeException("Exception in " + next.c(), th2);
            }
        }
        return arrayList;
    }

    public <T extends Annotation> T getAnnotation(Class<T> cls) {
        Class<?> cls2 = this.f103462a;
        if (cls2 == null) {
            return null;
        }
        return cls2.getAnnotation(cls);
    }

    public Annotation[] getAnnotations() {
        Class<?> cls = this.f103462a;
        return cls == null ? new Annotation[0] : cls.getAnnotations();
    }

    public List<d> h() {
        List<d> b10 = b(this.f103463b);
        Collections.sort(b10, f103461e);
        return b10;
    }

    public int hashCode() {
        Class<?> cls = this.f103462a;
        if (cls == null) {
            return 0;
        }
        return cls.hashCode();
    }

    public List<d> i(Class<? extends Annotation> cls) {
        return Collections.unmodifiableList(f(this.f103463b, cls, false));
    }

    public Class<?> j() {
        return this.f103462a;
    }

    public String k() {
        Class<?> cls = this.f103462a;
        return cls == null ? "null" : cls.getName();
    }

    public Constructor<?> l() {
        Constructor<?>[] constructors = this.f103462a.getConstructors();
        org.junit.a.v(1, (long) constructors.length);
        return constructors[0];
    }

    public boolean o() {
        return this.f103462a.isMemberClass() && !Modifier.isStatic(this.f103462a.getModifiers());
    }

    public boolean p() {
        return Modifier.isPublic(this.f103462a.getModifiers());
    }

    /* access modifiers changed from: protected */
    public void s(Map<Class<? extends Annotation>, List<d>> map, Map<Class<? extends Annotation>, List<b>> map2) {
        for (Class next : n(this.f103462a)) {
            for (Method dVar : f.a(next)) {
                a(new d(dVar), map);
            }
            for (Field bVar : m(next)) {
                a(new b(bVar), map2);
            }
        }
    }
}
