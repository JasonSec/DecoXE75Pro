package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

final class TypeAdapterRuntimeTypeWrapper<T> extends TypeAdapter<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Gson f26173a;

    /* renamed from: b  reason: collision with root package name */
    private final TypeAdapter<T> f26174b;

    /* renamed from: c  reason: collision with root package name */
    private final Type f26175c;

    TypeAdapterRuntimeTypeWrapper(Gson gson, TypeAdapter<T> typeAdapter, Type type) {
        this.f26173a = gson;
        this.f26174b = typeAdapter;
        this.f26175c = type;
    }

    private Type a(Type type, Object obj) {
        return obj != null ? (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type : type;
    }

    public T read(a aVar) throws IOException {
        return this.f26174b.read(aVar);
    }

    public void write(c cVar, T t10) throws IOException {
        TypeAdapter<T> typeAdapter = this.f26174b;
        Type a10 = a(this.f26175c, t10);
        if (a10 != this.f26175c) {
            typeAdapter = this.f26173a.p(com.google.gson.reflect.a.get(a10));
            if (typeAdapter instanceof ReflectiveTypeAdapterFactory.Adapter) {
                TypeAdapter<T> typeAdapter2 = this.f26174b;
                if (!(typeAdapter2 instanceof ReflectiveTypeAdapterFactory.Adapter)) {
                    typeAdapter = typeAdapter2;
                }
            }
        }
        typeAdapter.write(cVar, t10);
    }
}
