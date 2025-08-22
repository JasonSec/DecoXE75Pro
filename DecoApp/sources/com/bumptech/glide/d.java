package com.bumptech.glide;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.c;
import com.bumptech.glide.f;
import com.bumptech.glide.load.engine.bitmap_recycle.k;
import com.bumptech.glide.load.engine.cache.a;
import com.bumptech.glide.load.engine.cache.j;
import com.bumptech.glide.load.engine.cache.l;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.manager.r;
import com.bumptech.glide.request.h;
import com.bumptech.glide.util.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, m<?, ?>> f18404a = new androidx.collection.a();

    /* renamed from: b  reason: collision with root package name */
    private final f.a f18405b = new f.a();

    /* renamed from: c  reason: collision with root package name */
    private i f18406c;

    /* renamed from: d  reason: collision with root package name */
    private com.bumptech.glide.load.engine.bitmap_recycle.e f18407d;

    /* renamed from: e  reason: collision with root package name */
    private com.bumptech.glide.load.engine.bitmap_recycle.b f18408e;

    /* renamed from: f  reason: collision with root package name */
    private j f18409f;

    /* renamed from: g  reason: collision with root package name */
    private com.bumptech.glide.load.engine.executor.a f18410g;

    /* renamed from: h  reason: collision with root package name */
    private com.bumptech.glide.load.engine.executor.a f18411h;

    /* renamed from: i  reason: collision with root package name */
    private a.C0210a f18412i;

    /* renamed from: j  reason: collision with root package name */
    private l f18413j;

    /* renamed from: k  reason: collision with root package name */
    private com.bumptech.glide.manager.d f18414k;

    /* renamed from: l  reason: collision with root package name */
    private int f18415l = 4;

    /* renamed from: m  reason: collision with root package name */
    private c.a f18416m = new a();
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private r.b f18417n;

    /* renamed from: o  reason: collision with root package name */
    private com.bumptech.glide.load.engine.executor.a f18418o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f18419p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private List<com.bumptech.glide.request.g<Object>> f18420q;

    class a implements c.a {
        a() {
        }

        @NonNull
        public h c() {
            return new h();
        }
    }

    class b implements c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f18422a;

        b(h hVar) {
            this.f18422a = hVar;
        }

        @NonNull
        public h c() {
            h hVar = this.f18422a;
            return hVar != null ? hVar : new h();
        }
    }

    static final class c implements f.b {
        c() {
        }
    }

    /* renamed from: com.bumptech.glide.d$d  reason: collision with other inner class name */
    public static final class C0204d implements f.b {
    }

    static final class e implements f.b {

        /* renamed from: a  reason: collision with root package name */
        final int f18424a;

        e(int i10) {
            this.f18424a = i10;
        }
    }

    public static final class f implements f.b {
    }

    public static final class g implements f.b {
        private g() {
        }
    }

    @NonNull
    public d a(@NonNull com.bumptech.glide.request.g<Object> gVar) {
        if (this.f18420q == null) {
            this.f18420q = new ArrayList();
        }
        this.f18420q.add(gVar);
        return this;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public c b(@NonNull Context context, List<com.bumptech.glide.module.c> list, com.bumptech.glide.module.a aVar) {
        Context context2 = context;
        if (this.f18410g == null) {
            this.f18410g = com.bumptech.glide.load.engine.executor.a.k();
        }
        if (this.f18411h == null) {
            this.f18411h = com.bumptech.glide.load.engine.executor.a.g();
        }
        if (this.f18418o == null) {
            this.f18418o = com.bumptech.glide.load.engine.executor.a.d();
        }
        if (this.f18413j == null) {
            this.f18413j = new l.a(context2).a();
        }
        if (this.f18414k == null) {
            this.f18414k = new com.bumptech.glide.manager.f();
        }
        if (this.f18407d == null) {
            int b10 = this.f18413j.b();
            if (b10 > 0) {
                this.f18407d = new k((long) b10);
            } else {
                this.f18407d = new com.bumptech.glide.load.engine.bitmap_recycle.f();
            }
        }
        if (this.f18408e == null) {
            this.f18408e = new com.bumptech.glide.load.engine.bitmap_recycle.j(this.f18413j.a());
        }
        if (this.f18409f == null) {
            this.f18409f = new com.bumptech.glide.load.engine.cache.i((long) this.f18413j.d());
        }
        if (this.f18412i == null) {
            this.f18412i = new com.bumptech.glide.load.engine.cache.h(context2);
        }
        if (this.f18406c == null) {
            this.f18406c = new i(this.f18409f, this.f18412i, this.f18411h, this.f18410g, com.bumptech.glide.load.engine.executor.a.n(), this.f18418o, this.f18419p);
        }
        List<com.bumptech.glide.request.g<Object>> list2 = this.f18420q;
        this.f18420q = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
        f c10 = this.f18405b.c();
        return new c(context, this.f18406c, this.f18409f, this.f18407d, this.f18408e, new r(this.f18417n, c10), this.f18414k, this.f18415l, this.f18416m, this.f18404a, this.f18420q, list, aVar, c10);
    }

    @NonNull
    public d c(@Nullable com.bumptech.glide.load.engine.executor.a aVar) {
        this.f18418o = aVar;
        return this;
    }

    @NonNull
    public d d(@Nullable com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.f18408e = bVar;
        return this;
    }

    @NonNull
    public d e(@Nullable com.bumptech.glide.load.engine.bitmap_recycle.e eVar) {
        this.f18407d = eVar;
        return this;
    }

    @NonNull
    public d f(@Nullable com.bumptech.glide.manager.d dVar) {
        this.f18414k = dVar;
        return this;
    }

    @NonNull
    public d g(@NonNull c.a aVar) {
        this.f18416m = (c.a) m.d(aVar);
        return this;
    }

    @NonNull
    public d h(@Nullable h hVar) {
        return g(new b(hVar));
    }

    @NonNull
    public <T> d i(@NonNull Class<T> cls, @Nullable m<?, T> mVar) {
        this.f18404a.put(cls, mVar);
        return this;
    }

    @NonNull
    public d j(@Nullable a.C0210a aVar) {
        this.f18412i = aVar;
        return this;
    }

    @NonNull
    public d k(@Nullable com.bumptech.glide.load.engine.executor.a aVar) {
        this.f18411h = aVar;
        return this;
    }

    /* access modifiers changed from: package-private */
    public d l(i iVar) {
        this.f18406c = iVar;
        return this;
    }

    public d m(boolean z10) {
        this.f18405b.d(new c(), z10 && Build.VERSION.SDK_INT >= 29);
        return this;
    }

    @NonNull
    public d n(boolean z10) {
        this.f18419p = z10;
        return this;
    }

    @NonNull
    public d o(int i10) {
        if (i10 < 2 || i10 > 6) {
            throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
        }
        this.f18415l = i10;
        return this;
    }

    public d p(boolean z10) {
        this.f18405b.d(new C0204d(), z10);
        return this;
    }

    @NonNull
    public d q(@Nullable j jVar) {
        this.f18409f = jVar;
        return this;
    }

    @NonNull
    public d r(@NonNull l.a aVar) {
        return s(aVar.a());
    }

    @NonNull
    public d s(@Nullable l lVar) {
        this.f18413j = lVar;
        return this;
    }

    /* access modifiers changed from: package-private */
    public void t(@Nullable r.b bVar) {
        this.f18417n = bVar;
    }

    @Deprecated
    public d u(@Nullable com.bumptech.glide.load.engine.executor.a aVar) {
        return v(aVar);
    }

    @NonNull
    public d v(@Nullable com.bumptech.glide.load.engine.executor.a aVar) {
        this.f18410g = aVar;
        return this;
    }
}
