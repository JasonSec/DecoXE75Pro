package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.n;
import com.bumptech.glide.util.f;
import com.bumptech.glide.util.m;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

final class a {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f18744a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f18745b;
    @VisibleForTesting

    /* renamed from: c  reason: collision with root package name */
    final Map<com.bumptech.glide.load.c, d> f18746c;

    /* renamed from: d  reason: collision with root package name */
    private final ReferenceQueue<n<?>> f18747d;

    /* renamed from: e  reason: collision with root package name */
    private n.a f18748e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f18749f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private volatile c f18750g;

    /* renamed from: com.bumptech.glide.load.engine.a$a  reason: collision with other inner class name */
    class C0208a implements ThreadFactory {

        /* renamed from: com.bumptech.glide.load.engine.a$a$a  reason: collision with other inner class name */
        class C0209a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Runnable f18751a;

            C0209a(Runnable runnable) {
                this.f18751a = runnable;
            }

            public void run() {
                Process.setThreadPriority(10);
                this.f18751a.run();
            }
        }

        C0208a() {
        }

        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(new C0209a(runnable), "glide-active-resources");
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            a.this.b();
        }
    }

    @VisibleForTesting
    interface c {
        void a();
    }

    @VisibleForTesting
    static final class d extends WeakReference<n<?>> {

        /* renamed from: a  reason: collision with root package name */
        final com.bumptech.glide.load.c f18754a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f18755b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        s<?> f18756c;

        d(@NonNull com.bumptech.glide.load.c cVar, @NonNull n<?> nVar, @NonNull ReferenceQueue<? super n<?>> referenceQueue, boolean z10) {
            super(nVar, referenceQueue);
            this.f18754a = (com.bumptech.glide.load.c) m.d(cVar);
            this.f18756c = (!nVar.f() || !z10) ? null : (s) m.d(nVar.e());
            this.f18755b = nVar.f();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f18756c = null;
            clear();
        }
    }

    a(boolean z10) {
        this(z10, Executors.newSingleThreadExecutor(new C0208a()));
    }

    @VisibleForTesting
    a(boolean z10, Executor executor) {
        this.f18746c = new HashMap();
        this.f18747d = new ReferenceQueue<>();
        this.f18744a = z10;
        this.f18745b = executor;
        executor.execute(new b());
    }

    /* access modifiers changed from: package-private */
    public synchronized void a(com.bumptech.glide.load.c cVar, n<?> nVar) {
        d put = this.f18746c.put(cVar, new d(cVar, nVar, this.f18747d, this.f18744a));
        if (put != null) {
            put.a();
        }
    }

    /* access modifiers changed from: package-private */
    public void b() {
        while (!this.f18749f) {
            try {
                c((d) this.f18747d.remove());
                c cVar = this.f18750g;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void c(@NonNull d dVar) {
        synchronized (this) {
            this.f18746c.remove(dVar.f18754a);
            if (dVar.f18755b) {
                s<?> sVar = dVar.f18756c;
                if (sVar != null) {
                    this.f18748e.d(dVar.f18754a, new n(sVar, true, false, dVar.f18754a, this.f18748e));
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public synchronized void d(com.bumptech.glide.load.c cVar) {
        d remove = this.f18746c.remove(cVar);
        if (remove != null) {
            remove.a();
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001a, code lost:
        return r0;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized com.bumptech.glide.load.engine.n<?> e(com.bumptech.glide.load.c r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.Map<com.bumptech.glide.load.c, com.bumptech.glide.load.engine.a$d> r0 = r1.f18746c     // Catch:{ all -> 0x001b }
            java.lang.Object r2 = r0.get(r2)     // Catch:{ all -> 0x001b }
            com.bumptech.glide.load.engine.a$d r2 = (com.bumptech.glide.load.engine.a.d) r2     // Catch:{ all -> 0x001b }
            if (r2 != 0) goto L_0x000e
            monitor-exit(r1)
            r2 = 0
            return r2
        L_0x000e:
            java.lang.Object r0 = r2.get()     // Catch:{ all -> 0x001b }
            com.bumptech.glide.load.engine.n r0 = (com.bumptech.glide.load.engine.n) r0     // Catch:{ all -> 0x001b }
            if (r0 != 0) goto L_0x0019
            r1.c(r2)     // Catch:{ all -> 0x001b }
        L_0x0019:
            monitor-exit(r1)
            return r0
        L_0x001b:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.a.e(com.bumptech.glide.load.c):com.bumptech.glide.load.engine.n");
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void f(c cVar) {
        this.f18750g = cVar;
    }

    /* access modifiers changed from: package-private */
    public void g(n.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f18748e = aVar;
            }
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void h() {
        this.f18749f = true;
        Executor executor = this.f18745b;
        if (executor instanceof ExecutorService) {
            f.c((ExecutorService) executor);
        }
    }
}
