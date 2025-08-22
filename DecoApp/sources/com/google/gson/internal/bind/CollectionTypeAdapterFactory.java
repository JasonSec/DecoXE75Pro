package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.b;
import com.google.gson.internal.f;
import com.google.gson.q;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;

public final class CollectionTypeAdapterFactory implements q {

    /* renamed from: a  reason: collision with root package name */
    private final b f26124a;

    private static final class Adapter<E> extends TypeAdapter<Collection<E>> {

        /* renamed from: a  reason: collision with root package name */
        private final TypeAdapter<E> f26125a;

        /* renamed from: b  reason: collision with root package name */
        private final f<? extends Collection<E>> f26126b;

        public Adapter(Gson gson, Type type, TypeAdapter<E> typeAdapter, f<? extends Collection<E>> fVar) {
            this.f26125a = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.f26126b = fVar;
        }

        /* renamed from: a */
        public Collection<E> read(a aVar) throws IOException {
            if (aVar.P() == JsonToken.NULL) {
                aVar.I();
                return null;
            }
            Collection<E> collection = (Collection) this.f26126b.a();
            aVar.a();
            while (aVar.q()) {
                collection.add(this.f26125a.read(aVar));
            }
            aVar.j();
            return collection;
        }

        /* renamed from: b */
        public void write(c cVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                cVar.A();
                return;
            }
            cVar.e();
            for (E write : collection) {
                this.f26125a.write(cVar, write);
            }
            cVar.j();
        }
    }

    public CollectionTypeAdapterFactory(b bVar) {
        this.f26124a = bVar;
    }

    public <T> TypeAdapter<T> a(Gson gson, com.google.gson.reflect.a<T> aVar) {
        Type type = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type h10 = C$Gson$Types.h(type, rawType);
        return new Adapter(gson, h10, gson.p(com.google.gson.reflect.a.get(h10)), this.f26124a.a(aVar));
    }
}
