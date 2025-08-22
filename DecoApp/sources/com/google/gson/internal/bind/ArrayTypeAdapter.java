package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.q;
import com.google.gson.reflect.a;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.c;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

public final class ArrayTypeAdapter<E> extends TypeAdapter<Object> {

    /* renamed from: c  reason: collision with root package name */
    public static final q f26121c = new q() {
        public <T> TypeAdapter<T> a(Gson gson, a<T> aVar) {
            Type type = aVar.getType();
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type g10 = C$Gson$Types.g(type);
            return new ArrayTypeAdapter(gson, gson.p(a.get(g10)), C$Gson$Types.k(g10));
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private final Class<E> f26122a;

    /* renamed from: b  reason: collision with root package name */
    private final TypeAdapter<E> f26123b;

    public ArrayTypeAdapter(Gson gson, TypeAdapter<E> typeAdapter, Class<E> cls) {
        this.f26123b = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, cls);
        this.f26122a = cls;
    }

    public Object read(com.google.gson.stream.a aVar) throws IOException {
        if (aVar.P() == JsonToken.NULL) {
            aVar.I();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.q()) {
            arrayList.add(this.f26123b.read(aVar));
        }
        aVar.j();
        int size = arrayList.size();
        Object newInstance = Array.newInstance(this.f26122a, size);
        for (int i10 = 0; i10 < size; i10++) {
            Array.set(newInstance, i10, arrayList.get(i10));
        }
        return newInstance;
    }

    public void write(c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.A();
            return;
        }
        cVar.e();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f26123b.write(cVar, Array.get(obj, i10));
        }
        cVar.j();
    }
}
