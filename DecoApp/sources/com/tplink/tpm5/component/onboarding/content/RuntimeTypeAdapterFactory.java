package com.tplink.tpm5.component.onboarding.content;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.i;
import com.google.gson.k;
import com.google.gson.m;
import com.google.gson.q;
import com.google.gson.reflect.a;
import com.google.gson.stream.c;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

public final class RuntimeTypeAdapterFactory<T> implements q {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Class<?> f75211a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final String f75212b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Class<?>> f75213c = new LinkedHashMap();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final Map<Class<?>, String> f75214d = new LinkedHashMap();

    private RuntimeTypeAdapterFactory(Class<?> cls, String str) {
        if (str == null || cls == null) {
            throw null;
        }
        this.f75211a = cls;
        this.f75212b = str;
    }

    public static <T> RuntimeTypeAdapterFactory<T> e(Class<T> cls) {
        return new RuntimeTypeAdapterFactory<>(cls, "type");
    }

    public static <T> RuntimeTypeAdapterFactory<T> f(Class<T> cls, String str) {
        return new RuntimeTypeAdapterFactory<>(cls, str);
    }

    public <R> TypeAdapter<R> a(Gson gson, a<R> aVar) {
        if (aVar.getRawType() != this.f75211a) {
            return null;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry next : this.f75213c.entrySet()) {
            TypeAdapter r10 = gson.r(this, a.get((Class) next.getValue()));
            linkedHashMap.put((String) next.getKey(), r10);
            linkedHashMap2.put((Class) next.getValue(), r10);
        }
        return new TypeAdapter<R>() {
            public R read(com.google.gson.stream.a aVar) throws IOException {
                i a10 = com.google.gson.internal.i.a(aVar);
                i f02 = a10.t().f0(RuntimeTypeAdapterFactory.this.f75212b);
                if (f02 != null) {
                    String G = f02.G();
                    TypeAdapter typeAdapter = (TypeAdapter) linkedHashMap.get(G);
                    if (typeAdapter != null) {
                        return typeAdapter.fromJsonTree(a10);
                    }
                    throw new JsonParseException("cannot deserialize " + RuntimeTypeAdapterFactory.this.f75211a + " subtype named " + G + "; did you forget to register a subtype?");
                }
                throw new JsonParseException("cannot deserialize " + RuntimeTypeAdapterFactory.this.f75211a + " because it does not define a field named " + RuntimeTypeAdapterFactory.this.f75212b);
            }

            public void write(c cVar, R r10) throws IOException {
                Class<?> cls = r10.getClass();
                String str = (String) RuntimeTypeAdapterFactory.this.f75214d.get(cls);
                TypeAdapter typeAdapter = (TypeAdapter) linkedHashMap2.get(cls);
                if (typeAdapter != null) {
                    k t10 = typeAdapter.toJsonTree(r10).t();
                    if (!t10.d0(RuntimeTypeAdapterFactory.this.f75212b)) {
                        k kVar = new k();
                        kVar.Q(RuntimeTypeAdapterFactory.this.f75212b, new m(str));
                        for (Map.Entry next : t10.Y()) {
                            kVar.Q((String) next.getKey(), (i) next.getValue());
                        }
                        com.google.gson.internal.i.b(kVar, cVar);
                        return;
                    }
                    throw new JsonParseException("cannot serialize " + cls.getName() + " because it already defines a field named " + RuntimeTypeAdapterFactory.this.f75212b);
                }
                throw new JsonParseException("cannot serialize " + cls.getName() + "; did you forget to register a subtype?");
            }
        }.nullSafe();
    }

    public RuntimeTypeAdapterFactory<T> g(Class<? extends T> cls) {
        return h(cls, cls.getSimpleName());
    }

    public RuntimeTypeAdapterFactory<T> h(Class<? extends T> cls, String str) {
        if (cls == null || str == null) {
            throw null;
        } else if (this.f75214d.containsKey(cls) || this.f75213c.containsKey(str)) {
            throw new IllegalArgumentException("types and labels must be unique");
        } else {
            this.f75213c.put(str, cls);
            this.f75214d.put(cls, str);
            return this;
        }
    }
}
