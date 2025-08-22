package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.n;
import com.google.gson.o;
import com.google.gson.q;
import com.google.gson.stream.c;
import java.io.IOException;
import java.lang.reflect.Type;

public final class TreeTypeAdapter<T> extends TypeAdapter<T> {

    /* renamed from: a  reason: collision with root package name */
    private final o<T> f26160a;

    /* renamed from: b  reason: collision with root package name */
    private final h<T> f26161b;

    /* renamed from: c  reason: collision with root package name */
    final Gson f26162c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.gson.reflect.a<T> f26163d;

    /* renamed from: e  reason: collision with root package name */
    private final q f26164e;

    /* renamed from: f  reason: collision with root package name */
    private final TreeTypeAdapter<T>.defpackage.b f26165f = new b();

    /* renamed from: g  reason: collision with root package name */
    private TypeAdapter<T> f26166g;

    private static final class SingleTypeFactory implements q {

        /* renamed from: a  reason: collision with root package name */
        private final com.google.gson.reflect.a<?> f26167a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f26168b;

        /* renamed from: c  reason: collision with root package name */
        private final Class<?> f26169c;

        /* renamed from: d  reason: collision with root package name */
        private final o<?> f26170d;

        /* renamed from: e  reason: collision with root package name */
        private final h<?> f26171e;

        SingleTypeFactory(Object obj, com.google.gson.reflect.a<?> aVar, boolean z10, Class<?> cls) {
            h<?> hVar = null;
            o<?> oVar = obj instanceof o ? (o) obj : null;
            this.f26170d = oVar;
            hVar = obj instanceof h ? (h) obj : hVar;
            this.f26171e = hVar;
            com.google.gson.internal.a.a((oVar == null && hVar == null) ? false : true);
            this.f26167a = aVar;
            this.f26168b = z10;
            this.f26169c = cls;
        }

        public <T> TypeAdapter<T> a(Gson gson, com.google.gson.reflect.a<T> aVar) {
            com.google.gson.reflect.a<?> aVar2 = this.f26167a;
            if (aVar2 != null ? aVar2.equals(aVar) || (this.f26168b && this.f26167a.getType() == aVar.getRawType()) : this.f26169c.isAssignableFrom(aVar.getRawType())) {
                return new TreeTypeAdapter(this.f26170d, this.f26171e, gson, aVar, this);
            }
            return null;
        }
    }

    private final class b implements n, g {
        private b() {
        }

        public i a(Object obj, Type type) {
            return TreeTypeAdapter.this.f26162c.H(obj, type);
        }

        public <R> R b(i iVar, Type type) throws JsonParseException {
            return TreeTypeAdapter.this.f26162c.j(iVar, type);
        }

        public i c(Object obj) {
            return TreeTypeAdapter.this.f26162c.G(obj);
        }
    }

    public TreeTypeAdapter(o<T> oVar, h<T> hVar, Gson gson, com.google.gson.reflect.a<T> aVar, q qVar) {
        this.f26160a = oVar;
        this.f26161b = hVar;
        this.f26162c = gson;
        this.f26163d = aVar;
        this.f26164e = qVar;
    }

    private TypeAdapter<T> a() {
        TypeAdapter<T> typeAdapter = this.f26166g;
        if (typeAdapter != null) {
            return typeAdapter;
        }
        TypeAdapter<T> r10 = this.f26162c.r(this.f26164e, this.f26163d);
        this.f26166g = r10;
        return r10;
    }

    public static q b(com.google.gson.reflect.a<?> aVar, Object obj) {
        return new SingleTypeFactory(obj, aVar, false, (Class<?>) null);
    }

    public static q c(com.google.gson.reflect.a<?> aVar, Object obj) {
        return new SingleTypeFactory(obj, aVar, aVar.getType() == aVar.getRawType(), (Class<?>) null);
    }

    public static q d(Class<?> cls, Object obj) {
        return new SingleTypeFactory(obj, (com.google.gson.reflect.a<?>) null, false, cls);
    }

    public T read(com.google.gson.stream.a aVar) throws IOException {
        if (this.f26161b == null) {
            return a().read(aVar);
        }
        i a10 = com.google.gson.internal.i.a(aVar);
        if (a10.J()) {
            return null;
        }
        return this.f26161b.deserialize(a10, this.f26163d.getType(), this.f26165f);
    }

    public void write(c cVar, T t10) throws IOException {
        o<T> oVar = this.f26160a;
        if (oVar == null) {
            a().write(cVar, t10);
        } else if (t10 == null) {
            cVar.A();
        } else {
            com.google.gson.internal.i.b(oVar.serialize(t10, this.f26163d.getType(), this.f26165f), cVar);
        }
    }
}
