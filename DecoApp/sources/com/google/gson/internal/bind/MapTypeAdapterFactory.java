package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.i;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.b;
import com.google.gson.internal.e;
import com.google.gson.internal.f;
import com.google.gson.m;
import com.google.gson.q;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

public final class MapTypeAdapterFactory implements q {

    /* renamed from: a  reason: collision with root package name */
    private final b f26130a;

    /* renamed from: b  reason: collision with root package name */
    final boolean f26131b;

    private final class Adapter<K, V> extends TypeAdapter<Map<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        private final TypeAdapter<K> f26132a;

        /* renamed from: b  reason: collision with root package name */
        private final TypeAdapter<V> f26133b;

        /* renamed from: c  reason: collision with root package name */
        private final f<? extends Map<K, V>> f26134c;

        public Adapter(Gson gson, Type type, TypeAdapter<K> typeAdapter, Type type2, TypeAdapter<V> typeAdapter2, f<? extends Map<K, V>> fVar) {
            this.f26132a = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.f26133b = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter2, type2);
            this.f26134c = fVar;
        }

        private String a(i iVar) {
            if (iVar.L()) {
                m u10 = iVar.u();
                if (u10.V()) {
                    return String.valueOf(u10.w());
                }
                if (u10.S()) {
                    return Boolean.toString(u10.f());
                }
                if (u10.W()) {
                    return u10.G();
                }
                throw new AssertionError();
            } else if (iVar.J()) {
                return "null";
            } else {
                throw new AssertionError();
            }
        }

        public Map<K, V> read(a aVar) throws IOException {
            JsonToken P = aVar.P();
            if (P == JsonToken.NULL) {
                aVar.I();
                return null;
            }
            Map<K, V> map = (Map) this.f26134c.a();
            if (P == JsonToken.BEGIN_ARRAY) {
                aVar.a();
                while (aVar.q()) {
                    aVar.a();
                    K read = this.f26132a.read(aVar);
                    if (map.put(read, this.f26133b.read(aVar)) == null) {
                        aVar.j();
                    } else {
                        throw new JsonSyntaxException("duplicate key: " + read);
                    }
                }
                aVar.j();
            } else {
                aVar.c();
                while (aVar.q()) {
                    e.f26237a.a(aVar);
                    K read2 = this.f26132a.read(aVar);
                    if (map.put(read2, this.f26133b.read(aVar)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + read2);
                    }
                }
                aVar.l();
            }
            return map;
        }

        public void write(c cVar, Map<K, V> map) throws IOException {
            if (map == null) {
                cVar.A();
            } else if (!MapTypeAdapterFactory.this.f26131b) {
                cVar.g();
                for (Map.Entry next : map.entrySet()) {
                    cVar.y(String.valueOf(next.getKey()));
                    this.f26133b.write(cVar, next.getValue());
                }
                cVar.l();
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i10 = 0;
                boolean z10 = false;
                for (Map.Entry next2 : map.entrySet()) {
                    i jsonTree = this.f26132a.toJsonTree(next2.getKey());
                    arrayList.add(jsonTree);
                    arrayList2.add(next2.getValue());
                    z10 |= jsonTree.H() || jsonTree.K();
                }
                if (z10) {
                    cVar.e();
                    int size = arrayList.size();
                    while (i10 < size) {
                        cVar.e();
                        com.google.gson.internal.i.b((i) arrayList.get(i10), cVar);
                        this.f26133b.write(cVar, arrayList2.get(i10));
                        cVar.j();
                        i10++;
                    }
                    cVar.j();
                    return;
                }
                cVar.g();
                int size2 = arrayList.size();
                while (i10 < size2) {
                    cVar.y(a((i) arrayList.get(i10)));
                    this.f26133b.write(cVar, arrayList2.get(i10));
                    i10++;
                }
                cVar.l();
            }
        }
    }

    public MapTypeAdapterFactory(b bVar, boolean z10) {
        this.f26130a = bVar;
        this.f26131b = z10;
    }

    private TypeAdapter<?> b(Gson gson, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? TypeAdapters.f26181f : gson.p(com.google.gson.reflect.a.get(type));
    }

    public <T> TypeAdapter<T> a(Gson gson, com.google.gson.reflect.a<T> aVar) {
        Type type = aVar.getType();
        if (!Map.class.isAssignableFrom(aVar.getRawType())) {
            return null;
        }
        Type[] j10 = C$Gson$Types.j(type, C$Gson$Types.k(type));
        return new Adapter(gson, j10[0], b(gson, j10[0]), j10[1], gson.p(com.google.gson.reflect.a.get(j10[1])), this.f26130a.a(aVar));
    }
}
