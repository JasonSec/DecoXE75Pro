package com.google.gson.internal;

import com.google.gson.JsonIOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Type, com.google.gson.e<?>> f26096a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.gson.internal.reflect.b f26097b = com.google.gson.internal.reflect.b.a();

    class a implements f<T> {
        a() {
        }

        public T a() {
            return new ConcurrentHashMap();
        }
    }

    /* renamed from: com.google.gson.internal.b$b  reason: collision with other inner class name */
    class C0271b implements f<T> {
        C0271b() {
        }

        public T a() {
            return new TreeMap();
        }
    }

    class c implements f<T> {
        c() {
        }

        public T a() {
            return new LinkedHashMap();
        }
    }

    class d implements f<T> {
        d() {
        }

        public T a() {
            return new LinkedTreeMap();
        }
    }

    class e implements f<T> {

        /* renamed from: a  reason: collision with root package name */
        private final j f26102a = j.b();

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Class f26103b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Type f26104c;

        e(Class cls, Type type) {
            this.f26103b = cls;
            this.f26104c = type;
        }

        public T a() {
            try {
                return this.f26102a.c(this.f26103b);
            } catch (Exception e10) {
                throw new RuntimeException("Unable to invoke no-args constructor for " + this.f26104c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e10);
            }
        }
    }

    class f implements f<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.google.gson.e f26106a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Type f26107b;

        f(com.google.gson.e eVar, Type type) {
            this.f26106a = eVar;
            this.f26107b = type;
        }

        public T a() {
            return this.f26106a.a(this.f26107b);
        }
    }

    class g implements f<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.google.gson.e f26109a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Type f26110b;

        g(com.google.gson.e eVar, Type type) {
            this.f26109a = eVar;
            this.f26110b = type;
        }

        public T a() {
            return this.f26109a.a(this.f26110b);
        }
    }

    class h implements f<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Constructor f26112a;

        h(Constructor constructor) {
            this.f26112a = constructor;
        }

        public T a() {
            try {
                return this.f26112a.newInstance((Object[]) null);
            } catch (InstantiationException e10) {
                throw new RuntimeException("Failed to invoke " + this.f26112a + " with no args", e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to invoke " + this.f26112a + " with no args", e11.getTargetException());
            } catch (IllegalAccessException e12) {
                throw new AssertionError(e12);
            }
        }
    }

    class i implements f<T> {
        i() {
        }

        public T a() {
            return new TreeSet();
        }
    }

    class j implements f<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Type f26115a;

        j(Type type) {
            this.f26115a = type;
        }

        public T a() {
            Type type = this.f26115a;
            if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                throw new JsonIOException("Invalid EnumSet type: " + this.f26115a.toString());
            }
            throw new JsonIOException("Invalid EnumSet type: " + this.f26115a.toString());
        }
    }

    class k implements f<T> {
        k() {
        }

        public T a() {
            return new LinkedHashSet();
        }
    }

    class l implements f<T> {
        l() {
        }

        public T a() {
            return new ArrayDeque();
        }
    }

    class m implements f<T> {
        m() {
        }

        public T a() {
            return new ArrayList();
        }
    }

    class n implements f<T> {
        n() {
        }

        public T a() {
            return new ConcurrentSkipListMap();
        }
    }

    public b(Map<Type, com.google.gson.e<?>> map) {
        this.f26096a = map;
    }

    private <T> f<T> b(Class<? super T> cls) {
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f26097b.b(declaredConstructor);
            }
            return new h(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private <T> f<T> c(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new i() : EnumSet.class.isAssignableFrom(cls) ? new j(type) : Set.class.isAssignableFrom(cls) ? new k() : Queue.class.isAssignableFrom(cls) ? new l() : new m();
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
            return new n();
        }
        if (ConcurrentMap.class.isAssignableFrom(cls)) {
            return new a();
        }
        if (SortedMap.class.isAssignableFrom(cls)) {
            return new C0271b();
        }
        if (type instanceof ParameterizedType) {
            if (!String.class.isAssignableFrom(com.google.gson.reflect.a.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) {
                return new c();
            }
        }
        return new d();
    }

    private <T> f<T> d(Type type, Class<? super T> cls) {
        return new e(cls, type);
    }

    public <T> f<T> a(com.google.gson.reflect.a<T> aVar) {
        Type type = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        com.google.gson.e eVar = this.f26096a.get(type);
        if (eVar != null) {
            return new f(eVar, type);
        }
        com.google.gson.e eVar2 = this.f26096a.get(rawType);
        if (eVar2 != null) {
            return new g(eVar2, type);
        }
        f<T> b10 = b(rawType);
        if (b10 != null) {
            return b10;
        }
        f<T> c10 = c(type, rawType);
        return c10 != null ? c10 : d(type, rawType);
    }

    public String toString() {
        return this.f26096a.toString();
    }
}
