package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.q;
import com.bumptech.glide.Priority;
import com.bumptech.glide.e;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.cache.a;
import com.bumptech.glide.load.engine.cache.j;
import com.bumptech.glide.load.engine.n;
import com.bumptech.glide.load.f;
import com.bumptech.glide.util.m;
import com.bumptech.glide.util.pool.a;
import java.util.Map;
import java.util.concurrent.Executor;

public class i implements k, j.a, n.a {

    /* renamed from: i  reason: collision with root package name */
    private static final String f18952i = "Engine";

    /* renamed from: j  reason: collision with root package name */
    private static final int f18953j = 150;

    /* renamed from: k  reason: collision with root package name */
    private static final boolean f18954k = Log.isLoggable(f18952i, 2);

    /* renamed from: a  reason: collision with root package name */
    private final p f18955a;

    /* renamed from: b  reason: collision with root package name */
    private final m f18956b;

    /* renamed from: c  reason: collision with root package name */
    private final j f18957c;

    /* renamed from: d  reason: collision with root package name */
    private final b f18958d;

    /* renamed from: e  reason: collision with root package name */
    private final v f18959e;

    /* renamed from: f  reason: collision with root package name */
    private final c f18960f;

    /* renamed from: g  reason: collision with root package name */
    private final a f18961g;

    /* renamed from: h  reason: collision with root package name */
    private final a f18962h;

    @VisibleForTesting
    static class a {

        /* renamed from: a  reason: collision with root package name */
        final DecodeJob.e f18963a;

        /* renamed from: b  reason: collision with root package name */
        final q.a<DecodeJob<?>> f18964b = com.bumptech.glide.util.pool.a.e(150, new C0215a());

        /* renamed from: c  reason: collision with root package name */
        private int f18965c;

        /* renamed from: com.bumptech.glide.load.engine.i$a$a  reason: collision with other inner class name */
        class C0215a implements a.d<DecodeJob<?>> {
            C0215a() {
            }

            /* renamed from: a */
            public DecodeJob<?> create() {
                a aVar = a.this;
                return new DecodeJob<>(aVar.f18963a, aVar.f18964b);
            }
        }

        a(DecodeJob.e eVar) {
            this.f18963a = eVar;
        }

        /* access modifiers changed from: package-private */
        public <R> DecodeJob<R> a(e eVar, Object obj, l lVar, com.bumptech.glide.load.c cVar, int i10, int i11, Class<?> cls, Class<R> cls2, Priority priority, h hVar, Map<Class<?>, com.bumptech.glide.load.i<?>> map, boolean z10, boolean z11, boolean z12, f fVar, DecodeJob.b<R> bVar) {
            DecodeJob decodeJob = (DecodeJob) m.d(this.f18964b.acquire());
            int i12 = this.f18965c;
            int i13 = i12;
            this.f18965c = i12 + 1;
            return decodeJob.t(eVar, obj, lVar, cVar, i10, i11, cls, cls2, priority, hVar, map, z10, z11, z12, fVar, bVar, i13);
        }
    }

    @VisibleForTesting
    static class b {

        /* renamed from: a  reason: collision with root package name */
        final com.bumptech.glide.load.engine.executor.a f18967a;

        /* renamed from: b  reason: collision with root package name */
        final com.bumptech.glide.load.engine.executor.a f18968b;

        /* renamed from: c  reason: collision with root package name */
        final com.bumptech.glide.load.engine.executor.a f18969c;

        /* renamed from: d  reason: collision with root package name */
        final com.bumptech.glide.load.engine.executor.a f18970d;

        /* renamed from: e  reason: collision with root package name */
        final k f18971e;

        /* renamed from: f  reason: collision with root package name */
        final n.a f18972f;

        /* renamed from: g  reason: collision with root package name */
        final q.a<j<?>> f18973g = com.bumptech.glide.util.pool.a.e(150, new a());

        class a implements a.d<j<?>> {
            a() {
            }

            /* renamed from: a */
            public j<?> create() {
                b bVar = b.this;
                return new j(bVar.f18967a, bVar.f18968b, bVar.f18969c, bVar.f18970d, bVar.f18971e, bVar.f18972f, bVar.f18973g);
            }
        }

        b(com.bumptech.glide.load.engine.executor.a aVar, com.bumptech.glide.load.engine.executor.a aVar2, com.bumptech.glide.load.engine.executor.a aVar3, com.bumptech.glide.load.engine.executor.a aVar4, k kVar, n.a aVar5) {
            this.f18967a = aVar;
            this.f18968b = aVar2;
            this.f18969c = aVar3;
            this.f18970d = aVar4;
            this.f18971e = kVar;
            this.f18972f = aVar5;
        }

        /* access modifiers changed from: package-private */
        public <R> j<R> a(com.bumptech.glide.load.c cVar, boolean z10, boolean z11, boolean z12, boolean z13) {
            return ((j) m.d(this.f18973g.acquire())).l(cVar, z10, z11, z12, z13);
        }

        /* access modifiers changed from: package-private */
        @VisibleForTesting
        public void b() {
            com.bumptech.glide.util.f.c(this.f18967a);
            com.bumptech.glide.util.f.c(this.f18968b);
            com.bumptech.glide.util.f.c(this.f18969c);
            com.bumptech.glide.util.f.c(this.f18970d);
        }
    }

    private static class c implements DecodeJob.e {

        /* renamed from: a  reason: collision with root package name */
        private final a.C0210a f18975a;

        /* renamed from: b  reason: collision with root package name */
        private volatile com.bumptech.glide.load.engine.cache.a f18976b;

        c(a.C0210a aVar) {
            this.f18975a = aVar;
        }

        public com.bumptech.glide.load.engine.cache.a a() {
            if (this.f18976b == null) {
                synchronized (this) {
                    if (this.f18976b == null) {
                        this.f18976b = this.f18975a.c();
                    }
                    if (this.f18976b == null) {
                        this.f18976b = new com.bumptech.glide.load.engine.cache.b();
                    }
                }
            }
            return this.f18976b;
        }

        /* access modifiers changed from: package-private */
        @VisibleForTesting
        public synchronized void b() {
            if (this.f18976b != null) {
                this.f18976b.clear();
            }
        }
    }

    public class d {

        /* renamed from: a  reason: collision with root package name */
        private final j<?> f18977a;

        /* renamed from: b  reason: collision with root package name */
        private final com.bumptech.glide.request.i f18978b;

        d(com.bumptech.glide.request.i iVar, j<?> jVar) {
            this.f18978b = iVar;
            this.f18977a = jVar;
        }

        public void a() {
            synchronized (i.this) {
                this.f18977a.s(this.f18978b);
            }
        }
    }

    @VisibleForTesting
    i(j jVar, a.C0210a aVar, com.bumptech.glide.load.engine.executor.a aVar2, com.bumptech.glide.load.engine.executor.a aVar3, com.bumptech.glide.load.engine.executor.a aVar4, com.bumptech.glide.load.engine.executor.a aVar5, p pVar, m mVar, a aVar6, b bVar, a aVar7, v vVar, boolean z10) {
        this.f18957c = jVar;
        a.C0210a aVar8 = aVar;
        c cVar = new c(aVar);
        this.f18960f = cVar;
        a aVar9 = aVar6 == null ? new a(z10) : aVar6;
        this.f18962h = aVar9;
        aVar9.g(this);
        this.f18956b = mVar == null ? new m() : mVar;
        this.f18955a = pVar == null ? new p() : pVar;
        this.f18958d = bVar == null ? new b(aVar2, aVar3, aVar4, aVar5, this, this) : bVar;
        this.f18961g = aVar7 == null ? new a(cVar) : aVar7;
        this.f18959e = vVar == null ? new v() : vVar;
        jVar.g(this);
    }

    public i(j jVar, a.C0210a aVar, com.bumptech.glide.load.engine.executor.a aVar2, com.bumptech.glide.load.engine.executor.a aVar3, com.bumptech.glide.load.engine.executor.a aVar4, com.bumptech.glide.load.engine.executor.a aVar5, boolean z10) {
        this(jVar, aVar, aVar2, aVar3, aVar4, aVar5, (p) null, (m) null, (a) null, (b) null, (a) null, (v) null, z10);
    }

    private n<?> f(com.bumptech.glide.load.c cVar) {
        s<?> f10 = this.f18957c.f(cVar);
        if (f10 == null) {
            return null;
        }
        return f10 instanceof n ? (n) f10 : new n<>(f10, true, true, cVar, this);
    }

    @Nullable
    private n<?> h(com.bumptech.glide.load.c cVar) {
        n<?> e10 = this.f18962h.e(cVar);
        if (e10 != null) {
            e10.b();
        }
        return e10;
    }

    private n<?> i(com.bumptech.glide.load.c cVar) {
        n<?> f10 = f(cVar);
        if (f10 != null) {
            f10.b();
            this.f18962h.a(cVar, f10);
        }
        return f10;
    }

    @Nullable
    private n<?> j(l lVar, boolean z10, long j10) {
        if (!z10) {
            return null;
        }
        n<?> h10 = h(lVar);
        if (h10 != null) {
            if (f18954k) {
                k("Loaded resource from active resources", j10, lVar);
            }
            return h10;
        }
        n<?> i10 = i(lVar);
        if (i10 == null) {
            return null;
        }
        if (f18954k) {
            k("Loaded resource from cache", j10, lVar);
        }
        return i10;
    }

    private static void k(String str, long j10, com.bumptech.glide.load.c cVar) {
        Log.v(f18952i, str + " in " + com.bumptech.glide.util.i.a(j10) + "ms, key: " + cVar);
    }

    private <R> d n(e eVar, Object obj, com.bumptech.glide.load.c cVar, int i10, int i11, Class<?> cls, Class<R> cls2, Priority priority, h hVar, Map<Class<?>, com.bumptech.glide.load.i<?>> map, boolean z10, boolean z11, f fVar, boolean z12, boolean z13, boolean z14, boolean z15, com.bumptech.glide.request.i iVar, Executor executor, l lVar, long j10) {
        com.bumptech.glide.request.i iVar2 = iVar;
        Executor executor2 = executor;
        l lVar2 = lVar;
        long j11 = j10;
        j<?> a10 = this.f18955a.a(lVar2, z15);
        if (a10 != null) {
            a10.a(iVar2, executor2);
            if (f18954k) {
                k("Added to existing load", j11, lVar2);
            }
            return new d(iVar2, a10);
        }
        j a11 = this.f18958d.a(lVar, z12, z13, z14, z15);
        j jVar = a11;
        l lVar3 = lVar2;
        DecodeJob<R> a12 = this.f18961g.a(eVar, obj, lVar, cVar, i10, i11, cls, cls2, priority, hVar, map, z10, z11, z15, fVar, a11);
        this.f18955a.d(lVar3, jVar);
        j jVar2 = jVar;
        l lVar4 = lVar3;
        com.bumptech.glide.request.i iVar3 = iVar;
        jVar2.a(iVar3, executor);
        jVar2.t(a12);
        if (f18954k) {
            k("Started new load", j10, lVar4);
        }
        return new d(iVar3, jVar2);
    }

    public void a(@NonNull s<?> sVar) {
        this.f18959e.a(sVar, true);
    }

    public synchronized void b(j<?> jVar, com.bumptech.glide.load.c cVar, n<?> nVar) {
        if (nVar != null) {
            if (nVar.f()) {
                this.f18962h.a(cVar, nVar);
            }
        }
        this.f18955a.e(cVar, jVar);
    }

    public synchronized void c(j<?> jVar, com.bumptech.glide.load.c cVar) {
        this.f18955a.e(cVar, jVar);
    }

    public void d(com.bumptech.glide.load.c cVar, n<?> nVar) {
        this.f18962h.d(cVar);
        if (nVar.f()) {
            this.f18957c.e(cVar, nVar);
        } else {
            this.f18959e.a(nVar, false);
        }
    }

    public void e() {
        this.f18960f.a().clear();
    }

    public <R> d g(e eVar, Object obj, com.bumptech.glide.load.c cVar, int i10, int i11, Class<?> cls, Class<R> cls2, Priority priority, h hVar, Map<Class<?>, com.bumptech.glide.load.i<?>> map, boolean z10, boolean z11, f fVar, boolean z12, boolean z13, boolean z14, boolean z15, com.bumptech.glide.request.i iVar, Executor executor) {
        long b10 = f18954k ? com.bumptech.glide.util.i.b() : 0;
        l a10 = this.f18956b.a(obj, cVar, i10, i11, map, cls, cls2, fVar);
        synchronized (this) {
            n<?> j10 = j(a10, z12, b10);
            if (j10 == null) {
                d n10 = n(eVar, obj, cVar, i10, i11, cls, cls2, priority, hVar, map, z10, z11, fVar, z12, z13, z14, z15, iVar, executor, a10, b10);
                return n10;
            }
            iVar.b(j10, DataSource.MEMORY_CACHE, false);
            return null;
        }
    }

    public void l(s<?> sVar) {
        if (sVar instanceof n) {
            ((n) sVar).g();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    @VisibleForTesting
    public void m() {
        this.f18958d.b();
        this.f18960f.b();
        this.f18962h.h();
    }
}
