package com.bumptech.glide.util.pool;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.q;
import java.util.ArrayList;
import java.util.List;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f19855a = "FactoryPools";

    /* renamed from: b  reason: collision with root package name */
    private static final int f19856b = 20;

    /* renamed from: c  reason: collision with root package name */
    private static final g<Object> f19857c = new C0227a();

    /* renamed from: com.bumptech.glide.util.pool.a$a  reason: collision with other inner class name */
    class C0227a implements g<Object> {
        C0227a() {
        }

        public void a(@NonNull Object obj) {
        }
    }

    class b implements d<List<T>> {
        b() {
        }

        @NonNull
        /* renamed from: a */
        public List<T> create() {
            return new ArrayList();
        }
    }

    class c implements g<List<T>> {
        c() {
        }

        /* renamed from: b */
        public void a(@NonNull List<T> list) {
            list.clear();
        }
    }

    public interface d<T> {
        T create();
    }

    private static final class e<T> implements q.a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final d<T> f19858a;

        /* renamed from: b  reason: collision with root package name */
        private final g<T> f19859b;

        /* renamed from: c  reason: collision with root package name */
        private final q.a<T> f19860c;

        e(@NonNull q.a<T> aVar, @NonNull d<T> dVar, @NonNull g<T> gVar) {
            this.f19860c = aVar;
            this.f19858a = dVar;
            this.f19859b = gVar;
        }

        public boolean a(@NonNull T t10) {
            if (t10 instanceof f) {
                ((f) t10).e().b(true);
            }
            this.f19859b.a(t10);
            return this.f19860c.a(t10);
        }

        public T acquire() {
            T acquire = this.f19860c.acquire();
            if (acquire == null) {
                acquire = this.f19858a.create();
                if (Log.isLoggable(a.f19855a, 2)) {
                    Log.v(a.f19855a, "Created new " + acquire.getClass());
                }
            }
            if (acquire instanceof f) {
                ((f) acquire).e().b(false);
            }
            return acquire;
        }
    }

    public interface f {
        @NonNull
        c e();
    }

    public interface g<T> {
        void a(@NonNull T t10);
    }

    private a() {
    }

    @NonNull
    private static <T extends f> q.a<T> a(@NonNull q.a<T> aVar, @NonNull d<T> dVar) {
        return b(aVar, dVar, c());
    }

    @NonNull
    private static <T> q.a<T> b(@NonNull q.a<T> aVar, @NonNull d<T> dVar, @NonNull g<T> gVar) {
        return new e(aVar, dVar, gVar);
    }

    @NonNull
    private static <T> g<T> c() {
        return f19857c;
    }

    @NonNull
    public static <T extends f> q.a<T> d(int i10, @NonNull d<T> dVar) {
        return a(new q.b(i10), dVar);
    }

    @NonNull
    public static <T extends f> q.a<T> e(int i10, @NonNull d<T> dVar) {
        return a(new q.c(i10), dVar);
    }

    @NonNull
    public static <T> q.a<List<T>> f() {
        return g(20);
    }

    @NonNull
    public static <T> q.a<List<T>> g(int i10) {
        return b(new q.c(i10), new b(), new c());
    }
}
