package com.bumptech.glide.load.engine;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.q;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.n;
import com.bumptech.glide.request.i;
import com.bumptech.glide.util.f;
import com.bumptech.glide.util.m;
import com.bumptech.glide.util.pool.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

class j<R> implements DecodeJob.b<R>, a.f {

    /* renamed from: z  reason: collision with root package name */
    private static final c f18980z = new c();

    /* renamed from: a  reason: collision with root package name */
    final e f18981a;

    /* renamed from: b  reason: collision with root package name */
    private final com.bumptech.glide.util.pool.c f18982b;

    /* renamed from: c  reason: collision with root package name */
    private final n.a f18983c;

    /* renamed from: d  reason: collision with root package name */
    private final q.a<j<?>> f18984d;

    /* renamed from: e  reason: collision with root package name */
    private final c f18985e;

    /* renamed from: f  reason: collision with root package name */
    private final k f18986f;

    /* renamed from: g  reason: collision with root package name */
    private final com.bumptech.glide.load.engine.executor.a f18987g;

    /* renamed from: h  reason: collision with root package name */
    private final com.bumptech.glide.load.engine.executor.a f18988h;

    /* renamed from: i  reason: collision with root package name */
    private final com.bumptech.glide.load.engine.executor.a f18989i;

    /* renamed from: j  reason: collision with root package name */
    private final com.bumptech.glide.load.engine.executor.a f18990j;

    /* renamed from: k  reason: collision with root package name */
    private final AtomicInteger f18991k;

    /* renamed from: l  reason: collision with root package name */
    private com.bumptech.glide.load.c f18992l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f18993m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f18994n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f18995o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f18996p;

    /* renamed from: q  reason: collision with root package name */
    private s<?> f18997q;

    /* renamed from: r  reason: collision with root package name */
    DataSource f18998r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f18999s;

    /* renamed from: t  reason: collision with root package name */
    GlideException f19000t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f19001u;

    /* renamed from: v  reason: collision with root package name */
    n<?> f19002v;

    /* renamed from: w  reason: collision with root package name */
    private DecodeJob<R> f19003w;

    /* renamed from: x  reason: collision with root package name */
    private volatile boolean f19004x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f19005y;

    private class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final i f19006a;

        a(i iVar) {
            this.f19006a = iVar;
        }

        public void run() {
            synchronized (this.f19006a.g()) {
                synchronized (j.this) {
                    if (j.this.f18981a.c(this.f19006a)) {
                        j.this.f(this.f19006a);
                    }
                    j.this.i();
                }
            }
        }
    }

    private class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final i f19008a;

        b(i iVar) {
            this.f19008a = iVar;
        }

        public void run() {
            synchronized (this.f19008a.g()) {
                synchronized (j.this) {
                    if (j.this.f18981a.c(this.f19008a)) {
                        j.this.f19002v.b();
                        j.this.g(this.f19008a);
                        j.this.s(this.f19008a);
                    }
                    j.this.i();
                }
            }
        }
    }

    @VisibleForTesting
    static class c {
        c() {
        }

        public <R> n<R> a(s<R> sVar, boolean z10, com.bumptech.glide.load.c cVar, n.a aVar) {
            return new n(sVar, z10, true, cVar, aVar);
        }
    }

    static final class d {

        /* renamed from: a  reason: collision with root package name */
        final i f19010a;

        /* renamed from: b  reason: collision with root package name */
        final Executor f19011b;

        d(i iVar, Executor executor) {
            this.f19010a = iVar;
            this.f19011b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f19010a.equals(((d) obj).f19010a);
            }
            return false;
        }

        public int hashCode() {
            return this.f19010a.hashCode();
        }
    }

    static final class e implements Iterable<d> {

        /* renamed from: a  reason: collision with root package name */
        private final List<d> f19012a;

        e() {
            this(new ArrayList(2));
        }

        e(List<d> list) {
            this.f19012a = list;
        }

        private static d f(i iVar) {
            return new d(iVar, f.a());
        }

        /* access modifiers changed from: package-private */
        public void b(i iVar, Executor executor) {
            this.f19012a.add(new d(iVar, executor));
        }

        /* access modifiers changed from: package-private */
        public boolean c(i iVar) {
            return this.f19012a.contains(f(iVar));
        }

        /* access modifiers changed from: package-private */
        public void clear() {
            this.f19012a.clear();
        }

        /* access modifiers changed from: package-private */
        public e d() {
            return new e(new ArrayList(this.f19012a));
        }

        /* access modifiers changed from: package-private */
        public void i(i iVar) {
            this.f19012a.remove(f(iVar));
        }

        /* access modifiers changed from: package-private */
        public boolean isEmpty() {
            return this.f19012a.isEmpty();
        }

        @NonNull
        public Iterator<d> iterator() {
            return this.f19012a.iterator();
        }

        /* access modifiers changed from: package-private */
        public int size() {
            return this.f19012a.size();
        }
    }

    j(com.bumptech.glide.load.engine.executor.a aVar, com.bumptech.glide.load.engine.executor.a aVar2, com.bumptech.glide.load.engine.executor.a aVar3, com.bumptech.glide.load.engine.executor.a aVar4, k kVar, n.a aVar5, q.a<j<?>> aVar6) {
        this(aVar, aVar2, aVar3, aVar4, kVar, aVar5, aVar6, f18980z);
    }

    @VisibleForTesting
    j(com.bumptech.glide.load.engine.executor.a aVar, com.bumptech.glide.load.engine.executor.a aVar2, com.bumptech.glide.load.engine.executor.a aVar3, com.bumptech.glide.load.engine.executor.a aVar4, k kVar, n.a aVar5, q.a<j<?>> aVar6, c cVar) {
        this.f18981a = new e();
        this.f18982b = com.bumptech.glide.util.pool.c.a();
        this.f18991k = new AtomicInteger();
        this.f18987g = aVar;
        this.f18988h = aVar2;
        this.f18989i = aVar3;
        this.f18990j = aVar4;
        this.f18986f = kVar;
        this.f18983c = aVar5;
        this.f18984d = aVar6;
        this.f18985e = cVar;
    }

    private com.bumptech.glide.load.engine.executor.a j() {
        return this.f18994n ? this.f18989i : this.f18995o ? this.f18990j : this.f18988h;
    }

    private boolean n() {
        return this.f19001u || this.f18999s || this.f19004x;
    }

    private synchronized void r() {
        if (this.f18992l != null) {
            this.f18981a.clear();
            this.f18992l = null;
            this.f19002v = null;
            this.f18997q = null;
            this.f19001u = false;
            this.f19004x = false;
            this.f18999s = false;
            this.f19005y = false;
            this.f19003w.C(false);
            this.f19003w = null;
            this.f19000t = null;
            this.f18998r = null;
            this.f18984d.a(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* access modifiers changed from: package-private */
    public synchronized void a(i iVar, Executor executor) {
        Runnable aVar;
        this.f18982b.c();
        this.f18981a.b(iVar, executor);
        boolean z10 = true;
        if (this.f18999s) {
            k(1);
            aVar = new b(iVar);
        } else if (this.f19001u) {
            k(1);
            aVar = new a(iVar);
        } else {
            if (this.f19004x) {
                z10 = false;
            }
            m.a(z10, "Cannot add callbacks to a cancelled EngineJob");
        }
        executor.execute(aVar);
    }

    public void b(s<R> sVar, DataSource dataSource, boolean z10) {
        synchronized (this) {
            this.f18997q = sVar;
            this.f18998r = dataSource;
            this.f19005y = z10;
        }
        p();
    }

    public void c(GlideException glideException) {
        synchronized (this) {
            this.f19000t = glideException;
        }
        o();
    }

    public void d(DecodeJob<?> decodeJob) {
        j().execute(decodeJob);
    }

    @NonNull
    public com.bumptech.glide.util.pool.c e() {
        return this.f18982b;
    }

    /* access modifiers changed from: package-private */
    @GuardedBy("this")
    public void f(i iVar) {
        try {
            iVar.c(this.f19000t);
        } catch (Throwable th2) {
            throw new CallbackException(th2);
        }
    }

    /* access modifiers changed from: package-private */
    @GuardedBy("this")
    public void g(i iVar) {
        try {
            iVar.b(this.f19002v, this.f18998r, this.f19005y);
        } catch (Throwable th2) {
            throw new CallbackException(th2);
        }
    }

    /* access modifiers changed from: package-private */
    public void h() {
        if (!n()) {
            this.f19004x = true;
            this.f19003w.h();
            this.f18986f.c(this, this.f18992l);
        }
    }

    /* access modifiers changed from: package-private */
    public void i() {
        n<?> nVar;
        synchronized (this) {
            this.f18982b.c();
            m.a(n(), "Not yet complete!");
            int decrementAndGet = this.f18991k.decrementAndGet();
            m.a(decrementAndGet >= 0, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                nVar = this.f19002v;
                r();
            } else {
                nVar = null;
            }
        }
        if (nVar != null) {
            nVar.g();
        }
    }

    /* access modifiers changed from: package-private */
    public synchronized void k(int i10) {
        n<?> nVar;
        m.a(n(), "Not yet complete!");
        if (this.f18991k.getAndAdd(i10) == 0 && (nVar = this.f19002v) != null) {
            nVar.b();
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public synchronized j<R> l(com.bumptech.glide.load.c cVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f18992l = cVar;
        this.f18993m = z10;
        this.f18994n = z11;
        this.f18995o = z12;
        this.f18996p = z13;
        return this;
    }

    /* access modifiers changed from: package-private */
    public synchronized boolean m() {
        return this.f19004x;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002f, code lost:
        r4.f18986f.b(r4, r1, (com.bumptech.glide.load.engine.n<?>) null);
        r0 = r2.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003d, code lost:
        if (r0.hasNext() == false) goto L_0x0052;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003f, code lost:
        r1 = r0.next();
        r1.f19011b.execute(new com.bumptech.glide.load.engine.j.a(r4, r1.f19010a));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0052, code lost:
        i();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0055, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void o() {
        /*
            r4 = this;
            monitor-enter(r4)
            com.bumptech.glide.util.pool.c r0 = r4.f18982b     // Catch:{ all -> 0x0066 }
            r0.c()     // Catch:{ all -> 0x0066 }
            boolean r0 = r4.f19004x     // Catch:{ all -> 0x0066 }
            if (r0 == 0) goto L_0x000f
            r4.r()     // Catch:{ all -> 0x0066 }
            monitor-exit(r4)     // Catch:{ all -> 0x0066 }
            return
        L_0x000f:
            com.bumptech.glide.load.engine.j$e r0 = r4.f18981a     // Catch:{ all -> 0x0066 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0066 }
            if (r0 != 0) goto L_0x005e
            boolean r0 = r4.f19001u     // Catch:{ all -> 0x0066 }
            if (r0 != 0) goto L_0x0056
            r0 = 1
            r4.f19001u = r0     // Catch:{ all -> 0x0066 }
            com.bumptech.glide.load.c r1 = r4.f18992l     // Catch:{ all -> 0x0066 }
            com.bumptech.glide.load.engine.j$e r2 = r4.f18981a     // Catch:{ all -> 0x0066 }
            com.bumptech.glide.load.engine.j$e r2 = r2.d()     // Catch:{ all -> 0x0066 }
            int r3 = r2.size()     // Catch:{ all -> 0x0066 }
            int r3 = r3 + r0
            r4.k(r3)     // Catch:{ all -> 0x0066 }
            monitor-exit(r4)     // Catch:{ all -> 0x0066 }
            com.bumptech.glide.load.engine.k r0 = r4.f18986f
            r3 = 0
            r0.b(r4, r1, r3)
            java.util.Iterator r0 = r2.iterator()
        L_0x0039:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0052
            java.lang.Object r1 = r0.next()
            com.bumptech.glide.load.engine.j$d r1 = (com.bumptech.glide.load.engine.j.d) r1
            java.util.concurrent.Executor r2 = r1.f19011b
            com.bumptech.glide.load.engine.j$a r3 = new com.bumptech.glide.load.engine.j$a
            com.bumptech.glide.request.i r1 = r1.f19010a
            r3.<init>(r1)
            r2.execute(r3)
            goto L_0x0039
        L_0x0052:
            r4.i()
            return
        L_0x0056:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0066 }
            java.lang.String r1 = "Already failed once"
            r0.<init>(r1)     // Catch:{ all -> 0x0066 }
            throw r0     // Catch:{ all -> 0x0066 }
        L_0x005e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0066 }
            java.lang.String r1 = "Received an exception without any callbacks to notify"
            r0.<init>(r1)     // Catch:{ all -> 0x0066 }
            throw r0     // Catch:{ all -> 0x0066 }
        L_0x0066:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0066 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.j.o():void");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0046, code lost:
        r5.f18986f.b(r5, r0, r2);
        r0 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0053, code lost:
        if (r0.hasNext() == false) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0055, code lost:
        r1 = r0.next();
        r1.f19011b.execute(new com.bumptech.glide.load.engine.j.b(r5, r1.f19010a));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0068, code lost:
        i();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void p() {
        /*
            r5 = this;
            monitor-enter(r5)
            com.bumptech.glide.util.pool.c r0 = r5.f18982b     // Catch:{ all -> 0x007c }
            r0.c()     // Catch:{ all -> 0x007c }
            boolean r0 = r5.f19004x     // Catch:{ all -> 0x007c }
            if (r0 == 0) goto L_0x0014
            com.bumptech.glide.load.engine.s<?> r0 = r5.f18997q     // Catch:{ all -> 0x007c }
            r0.c()     // Catch:{ all -> 0x007c }
            r5.r()     // Catch:{ all -> 0x007c }
            monitor-exit(r5)     // Catch:{ all -> 0x007c }
            return
        L_0x0014:
            com.bumptech.glide.load.engine.j$e r0 = r5.f18981a     // Catch:{ all -> 0x007c }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x007c }
            if (r0 != 0) goto L_0x0074
            boolean r0 = r5.f18999s     // Catch:{ all -> 0x007c }
            if (r0 != 0) goto L_0x006c
            com.bumptech.glide.load.engine.j$c r0 = r5.f18985e     // Catch:{ all -> 0x007c }
            com.bumptech.glide.load.engine.s<?> r1 = r5.f18997q     // Catch:{ all -> 0x007c }
            boolean r2 = r5.f18993m     // Catch:{ all -> 0x007c }
            com.bumptech.glide.load.c r3 = r5.f18992l     // Catch:{ all -> 0x007c }
            com.bumptech.glide.load.engine.n$a r4 = r5.f18983c     // Catch:{ all -> 0x007c }
            com.bumptech.glide.load.engine.n r0 = r0.a(r1, r2, r3, r4)     // Catch:{ all -> 0x007c }
            r5.f19002v = r0     // Catch:{ all -> 0x007c }
            r0 = 1
            r5.f18999s = r0     // Catch:{ all -> 0x007c }
            com.bumptech.glide.load.engine.j$e r1 = r5.f18981a     // Catch:{ all -> 0x007c }
            com.bumptech.glide.load.engine.j$e r1 = r1.d()     // Catch:{ all -> 0x007c }
            int r2 = r1.size()     // Catch:{ all -> 0x007c }
            int r2 = r2 + r0
            r5.k(r2)     // Catch:{ all -> 0x007c }
            com.bumptech.glide.load.c r0 = r5.f18992l     // Catch:{ all -> 0x007c }
            com.bumptech.glide.load.engine.n<?> r2 = r5.f19002v     // Catch:{ all -> 0x007c }
            monitor-exit(r5)     // Catch:{ all -> 0x007c }
            com.bumptech.glide.load.engine.k r3 = r5.f18986f
            r3.b(r5, r0, r2)
            java.util.Iterator r0 = r1.iterator()
        L_0x004f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0068
            java.lang.Object r1 = r0.next()
            com.bumptech.glide.load.engine.j$d r1 = (com.bumptech.glide.load.engine.j.d) r1
            java.util.concurrent.Executor r2 = r1.f19011b
            com.bumptech.glide.load.engine.j$b r3 = new com.bumptech.glide.load.engine.j$b
            com.bumptech.glide.request.i r1 = r1.f19010a
            r3.<init>(r1)
            r2.execute(r3)
            goto L_0x004f
        L_0x0068:
            r5.i()
            return
        L_0x006c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x007c }
            java.lang.String r1 = "Already have resource"
            r0.<init>(r1)     // Catch:{ all -> 0x007c }
            throw r0     // Catch:{ all -> 0x007c }
        L_0x0074:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x007c }
            java.lang.String r1 = "Received a resource without any callbacks to notify"
            r0.<init>(r1)     // Catch:{ all -> 0x007c }
            throw r0     // Catch:{ all -> 0x007c }
        L_0x007c:
            r0 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x007c }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.j.p():void");
    }

    /* access modifiers changed from: package-private */
    public boolean q() {
        return this.f18996p;
    }

    /* access modifiers changed from: package-private */
    public synchronized void s(i iVar) {
        boolean z10;
        this.f18982b.c();
        this.f18981a.i(iVar);
        if (this.f18981a.isEmpty()) {
            h();
            if (!this.f18999s) {
                if (!this.f19001u) {
                    z10 = false;
                    if (z10 && this.f18991k.get() == 0) {
                        r();
                    }
                }
            }
            z10 = true;
            r();
        }
    }

    public synchronized void t(DecodeJob<R> decodeJob) {
        this.f19003w = decodeJob;
        (decodeJob.J() ? this.f18987g : j()).execute(decodeJob);
    }
}
