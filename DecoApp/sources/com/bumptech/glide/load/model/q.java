package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.q;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class q {

    /* renamed from: a  reason: collision with root package name */
    private final s f19177a;

    /* renamed from: b  reason: collision with root package name */
    private final a f19178b;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Map<Class<?>, C0220a<?>> f19179a = new HashMap();

        /* renamed from: com.bumptech.glide.load.model.q$a$a  reason: collision with other inner class name */
        private static class C0220a<Model> {

            /* renamed from: a  reason: collision with root package name */
            final List<o<Model, ?>> f19180a;

            public C0220a(List<o<Model, ?>> list) {
                this.f19180a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f19179a.clear();
        }

        @Nullable
        public <Model> List<o<Model, ?>> b(Class<Model> cls) {
            C0220a aVar = this.f19179a.get(cls);
            if (aVar == null) {
                return null;
            }
            return aVar.f19180a;
        }

        public <Model> void c(Class<Model> cls, List<o<Model, ?>> list) {
            if (this.f19179a.put(cls, new C0220a(list)) != null) {
                throw new IllegalStateException("Already cached loaders for model: " + cls);
            }
        }
    }

    public q(@NonNull q.a<List<Throwable>> aVar) {
        this(new s(aVar));
    }

    private q(@NonNull s sVar) {
        this.f19178b = new a();
        this.f19177a = sVar;
    }

    @NonNull
    private static <A> Class<A> c(@NonNull A a10) {
        return a10.getClass();
    }

    @NonNull
    private synchronized <A> List<o<A, ?>> f(@NonNull Class<A> cls) {
        List<o<A, ?>> b10;
        b10 = this.f19178b.b(cls);
        if (b10 == null) {
            b10 = Collections.unmodifiableList(this.f19177a.e(cls));
            this.f19178b.c(cls, b10);
        }
        return b10;
    }

    private <Model, Data> void j(@NonNull List<p<? extends Model, ? extends Data>> list) {
        for (p<? extends Model, ? extends Data> c10 : list) {
            c10.c();
        }
    }

    public synchronized <Model, Data> void a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<? extends Model, ? extends Data> pVar) {
        this.f19177a.b(cls, cls2, pVar);
        this.f19178b.a();
    }

    public synchronized <Model, Data> o<Model, Data> b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        return this.f19177a.d(cls, cls2);
    }

    @NonNull
    public synchronized List<Class<?>> d(@NonNull Class<?> cls) {
        return this.f19177a.g(cls);
    }

    @NonNull
    public <A> List<o<A, ?>> e(@NonNull A a10) {
        List f10 = f(c(a10));
        if (!f10.isEmpty()) {
            int size = f10.size();
            List<o<A, ?>> emptyList = Collections.emptyList();
            boolean z10 = true;
            for (int i10 = 0; i10 < size; i10++) {
                o oVar = (o) f10.get(i10);
                if (oVar.a(a10)) {
                    if (z10) {
                        emptyList = new ArrayList<>(size - i10);
                        z10 = false;
                    }
                    emptyList.add(oVar);
                }
            }
            if (!emptyList.isEmpty()) {
                return emptyList;
            }
            throw new Registry.NoModelLoaderAvailableException(a10, f10);
        }
        throw new Registry.NoModelLoaderAvailableException(a10);
    }

    public synchronized <Model, Data> void g(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<? extends Model, ? extends Data> pVar) {
        this.f19177a.i(cls, cls2, pVar);
        this.f19178b.a();
    }

    public synchronized <Model, Data> void h(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        j(this.f19177a.j(cls, cls2));
        this.f19178b.a();
    }

    public synchronized <Model, Data> void i(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<? extends Model, ? extends Data> pVar) {
        j(this.f19177a.k(cls, cls2, pVar));
        this.f19178b.a();
    }
}
