package androidx.lifecycle;

import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Deprecated
final class e {

    /* renamed from: c  reason: collision with root package name */
    static e f11965c = new e();

    /* renamed from: d  reason: collision with root package name */
    private static final int f11966d = 0;

    /* renamed from: e  reason: collision with root package name */
    private static final int f11967e = 1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f11968f = 2;

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, a> f11969a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Class<?>, Boolean> f11970b = new HashMap();

    @Deprecated
    static class a {

        /* renamed from: a  reason: collision with root package name */
        final Map<Lifecycle.Event, List<b>> f11971a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        final Map<b, Lifecycle.Event> f11972b;

        a(Map<b, Lifecycle.Event> map) {
            this.f11972b = map;
            for (Map.Entry next : map.entrySet()) {
                Lifecycle.Event event = (Lifecycle.Event) next.getValue();
                List list = this.f11971a.get(event);
                if (list == null) {
                    list = new ArrayList();
                    this.f11971a.put(event, list);
                }
                list.add((b) next.getKey());
            }
        }

        private static void b(List<b> list, x xVar, Lifecycle.Event event, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).a(xVar, event, obj);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void a(x xVar, Lifecycle.Event event, Object obj) {
            b(this.f11971a.get(event), xVar, event, obj);
            b(this.f11971a.get(Lifecycle.Event.ON_ANY), xVar, event, obj);
        }
    }

    @Deprecated
    static final class b {

        /* renamed from: a  reason: collision with root package name */
        final int f11973a;

        /* renamed from: b  reason: collision with root package name */
        final Method f11974b;

        b(int i10, Method method) {
            this.f11973a = i10;
            this.f11974b = method;
            method.setAccessible(true);
        }

        /* access modifiers changed from: package-private */
        public void a(x xVar, Lifecycle.Event event, Object obj) {
            try {
                int i10 = this.f11973a;
                if (i10 == 0) {
                    this.f11974b.invoke(obj, new Object[0]);
                } else if (i10 == 1) {
                    this.f11974b.invoke(obj, new Object[]{xVar});
                } else if (i10 == 2) {
                    this.f11974b.invoke(obj, new Object[]{xVar, event});
                }
            } catch (InvocationTargetException e10) {
                throw new RuntimeException("Failed to call observer method", e10.getCause());
            } catch (IllegalAccessException e11) {
                throw new RuntimeException(e11);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f11973a == bVar.f11973a && this.f11974b.getName().equals(bVar.f11974b.getName());
        }

        public int hashCode() {
            return (this.f11973a * 31) + this.f11974b.getName().hashCode();
        }
    }

    e() {
    }

    private a a(Class<?> cls, @Nullable Method[] methodArr) {
        int i10;
        a c10;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (!(superclass == null || (c10 = c(superclass)) == null)) {
            hashMap.putAll(c10.f11972b);
        }
        for (Class c11 : cls.getInterfaces()) {
            for (Map.Entry next : c(c11).f11972b.entrySet()) {
                e(hashMap, (b) next.getKey(), (Lifecycle.Event) next.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            OnLifecycleEvent onLifecycleEvent = (OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class);
            if (onLifecycleEvent != null) {
                Class[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else if (parameterTypes[0].isAssignableFrom(x.class)) {
                    i10 = 1;
                } else {
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                }
                Lifecycle.Event value = onLifecycleEvent.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(Lifecycle.Event.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    } else if (value == Lifecycle.Event.ON_ANY) {
                        i10 = 2;
                    } else {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                }
                if (parameterTypes.length <= 2) {
                    e(hashMap, new b(i10, method), value, cls);
                    z10 = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        a aVar = new a(hashMap);
        this.f11969a.put(cls, aVar);
        this.f11970b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }

    private Method[] b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    private void e(Map<b, Lifecycle.Event> map, b bVar, Lifecycle.Event event, Class<?> cls) {
        Lifecycle.Event event2 = map.get(bVar);
        if (event2 != null && event != event2) {
            Method method = bVar.f11974b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + event2 + ", new value " + event);
        } else if (event2 == null) {
            map.put(bVar, event);
        }
    }

    /* access modifiers changed from: package-private */
    public a c(Class<?> cls) {
        a aVar = this.f11969a.get(cls);
        return aVar != null ? aVar : a(cls, (Method[]) null);
    }

    /* access modifiers changed from: package-private */
    public boolean d(Class<?> cls) {
        Boolean bool = this.f11970b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] b10 = b(cls);
        for (Method annotation : b10) {
            if (((OnLifecycleEvent) annotation.getAnnotation(OnLifecycleEvent.class)) != null) {
                a(cls, b10);
                return true;
            }
        }
        this.f11970b.put(cls, Boolean.FALSE);
        return false;
    }
}
