package com.bumptech.glide.provider;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f19626a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, List<a<?, ?>>> f19627b = new HashMap();

    private static class a<T, R> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f19628a;

        /* renamed from: b  reason: collision with root package name */
        final Class<R> f19629b;

        /* renamed from: c  reason: collision with root package name */
        final g<T, R> f19630c;

        public a(@NonNull Class<T> cls, @NonNull Class<R> cls2, g<T, R> gVar) {
            this.f19628a = cls;
            this.f19629b = cls2;
            this.f19630c = gVar;
        }

        public boolean a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f19628a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f19629b);
        }
    }

    @NonNull
    private synchronized List<a<?, ?>> c(@NonNull String str) {
        List<a<?, ?>> list;
        if (!this.f19626a.contains(str)) {
            this.f19626a.add(str);
        }
        list = this.f19627b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f19627b.put(str, list);
        }
        return list;
    }

    public synchronized <T, R> void a(@NonNull String str, @NonNull g<T, R> gVar, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        c(str).add(new a(cls, cls2, gVar));
    }

    @NonNull
    public synchronized <T, R> List<g<T, R>> b(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f19626a) {
            List<a> list = this.f19627b.get(str);
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f19630c);
                    }
                }
            }
        }
        return arrayList;
    }

    @NonNull
    public synchronized <T, R> List<Class<R>> d(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f19626a) {
            List<a> list = this.f19627b.get(str);
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f19629b)) {
                        arrayList.add(aVar.f19629b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> void e(@NonNull String str, @NonNull g<T, R> gVar, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        c(str).add(0, new a(cls, cls2, gVar));
    }

    public synchronized void f(@NonNull List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>(this.f19626a);
        this.f19626a.clear();
        for (String add : list) {
            this.f19626a.add(add);
        }
        for (String str : arrayList) {
            if (!list.contains(str)) {
                this.f19626a.add(str);
            }
        }
    }
}
