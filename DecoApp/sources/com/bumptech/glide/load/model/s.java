package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.q;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.util.m;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class s {

    /* renamed from: e  reason: collision with root package name */
    private static final c f19190e = new c();

    /* renamed from: f  reason: collision with root package name */
    private static final o<Object, Object> f19191f = new a();

    /* renamed from: a  reason: collision with root package name */
    private final List<b<?, ?>> f19192a;

    /* renamed from: b  reason: collision with root package name */
    private final c f19193b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<b<?, ?>> f19194c;

    /* renamed from: d  reason: collision with root package name */
    private final q.a<List<Throwable>> f19195d;

    private static class a implements o<Object, Object> {
        a() {
        }

        public boolean a(@NonNull Object obj) {
            return false;
        }

        @Nullable
        public o.a<Object> b(@NonNull Object obj, int i10, int i11, @NonNull f fVar) {
            return null;
        }
    }

    private static class b<Model, Data> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<Model> f19196a;

        /* renamed from: b  reason: collision with root package name */
        final Class<Data> f19197b;

        /* renamed from: c  reason: collision with root package name */
        final p<? extends Model, ? extends Data> f19198c;

        public b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<? extends Model, ? extends Data> pVar) {
            this.f19196a = cls;
            this.f19197b = cls2;
            this.f19198c = pVar;
        }

        public boolean a(@NonNull Class<?> cls) {
            return this.f19196a.isAssignableFrom(cls);
        }

        public boolean b(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return a(cls) && this.f19197b.isAssignableFrom(cls2);
        }
    }

    static class c {
        c() {
        }

        @NonNull
        public <Model, Data> r<Model, Data> a(@NonNull List<o<Model, Data>> list, @NonNull q.a<List<Throwable>> aVar) {
            return new r<>(list, aVar);
        }
    }

    public s(@NonNull q.a<List<Throwable>> aVar) {
        this(aVar, f19190e);
    }

    @VisibleForTesting
    s(@NonNull q.a<List<Throwable>> aVar, @NonNull c cVar) {
        this.f19192a = new ArrayList();
        this.f19194c = new HashSet();
        this.f19195d = aVar;
        this.f19193b = cVar;
    }

    private <Model, Data> void a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<? extends Model, ? extends Data> pVar, boolean z10) {
        b bVar = new b(cls, cls2, pVar);
        List<b<?, ?>> list = this.f19192a;
        list.add(z10 ? list.size() : 0, bVar);
    }

    @NonNull
    private <Model, Data> o<Model, Data> c(@NonNull b<?, ?> bVar) {
        return (o) m.d(bVar.f19198c.d(this));
    }

    @NonNull
    private static <Model, Data> o<Model, Data> f() {
        return f19191f;
    }

    @NonNull
    private <Model, Data> p<Model, Data> h(@NonNull b<?, ?> bVar) {
        return bVar.f19198c;
    }

    /* access modifiers changed from: package-private */
    public synchronized <Model, Data> void b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<? extends Model, ? extends Data> pVar) {
        a(cls, cls2, pVar, true);
    }

    @NonNull
    public synchronized <Model, Data> o<Model, Data> d(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            for (b next : this.f19192a) {
                if (this.f19194c.contains(next)) {
                    z10 = true;
                } else if (next.b(cls, cls2)) {
                    this.f19194c.add(next);
                    arrayList.add(c(next));
                    this.f19194c.remove(next);
                }
            }
            if (arrayList.size() > 1) {
                return this.f19193b.a(arrayList, this.f19195d);
            } else if (arrayList.size() == 1) {
                return (o) arrayList.get(0);
            } else if (z10) {
                return f();
            } else {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
        } catch (Throwable th2) {
            this.f19194c.clear();
            throw th2;
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public synchronized <Model> List<o<Model, ?>> e(@NonNull Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b next : this.f19192a) {
                if (!this.f19194c.contains(next)) {
                    if (next.a(cls)) {
                        this.f19194c.add(next);
                        arrayList.add(c(next));
                        this.f19194c.remove(next);
                    }
                }
            }
        } catch (Throwable th2) {
            this.f19194c.clear();
            throw th2;
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public synchronized List<Class<?>> g(@NonNull Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b next : this.f19192a) {
            if (!arrayList.contains(next.f19197b) && next.a(cls)) {
                arrayList.add(next.f19197b);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    public synchronized <Model, Data> void i(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<? extends Model, ? extends Data> pVar) {
        a(cls, cls2, pVar, false);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public synchronized <Model, Data> List<p<? extends Model, ? extends Data>> j(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<b<?, ?>> it2 = this.f19192a.iterator();
        while (it2.hasNext()) {
            b next = it2.next();
            if (next.b(cls, cls2)) {
                it2.remove();
                arrayList.add(h(next));
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public synchronized <Model, Data> List<p<? extends Model, ? extends Data>> k(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<? extends Model, ? extends Data> pVar) {
        List<p<? extends Model, ? extends Data>> j10;
        j10 = j(cls, cls2);
        b(cls, cls2, pVar);
        return j10;
    }
}
