package org.junit.internal;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import org.junit.FixMethodOrder;

public class f {

    /* renamed from: a  reason: collision with root package name */
    public static final Comparator<Method> f103290a = new a();

    /* renamed from: b  reason: collision with root package name */
    public static final Comparator<Method> f103291b = new b();

    static class a implements Comparator<Method> {
        a() {
        }

        /* renamed from: a */
        public int compare(Method method, Method method2) {
            int hashCode = method.getName().hashCode();
            int hashCode2 = method2.getName().hashCode();
            return hashCode != hashCode2 ? hashCode < hashCode2 ? -1 : 1 : f.f103291b.compare(method, method2);
        }
    }

    static class b implements Comparator<Method> {
        b() {
        }

        /* renamed from: a */
        public int compare(Method method, Method method2) {
            int compareTo = method.getName().compareTo(method2.getName());
            return compareTo != 0 ? compareTo : method.toString().compareTo(method2.toString());
        }
    }

    private f() {
    }

    public static Method[] a(Class<?> cls) {
        Comparator<Method> b10 = b((FixMethodOrder) cls.getAnnotation(FixMethodOrder.class));
        Method[] declaredMethods = cls.getDeclaredMethods();
        if (b10 != null) {
            Arrays.sort(declaredMethods, b10);
        }
        return declaredMethods;
    }

    private static Comparator<Method> b(FixMethodOrder fixMethodOrder) {
        return fixMethodOrder == null ? f103290a : fixMethodOrder.value().getComparator();
    }
}
