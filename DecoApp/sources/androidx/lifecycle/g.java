package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class g<T> {

    /* renamed from: a  reason: collision with root package name */
    final Executor f11977a;

    /* renamed from: b  reason: collision with root package name */
    final LiveData<T> f11978b;

    /* renamed from: c  reason: collision with root package name */
    final AtomicBoolean f11979c;

    /* renamed from: d  reason: collision with root package name */
    final AtomicBoolean f11980d;
    @VisibleForTesting

    /* renamed from: e  reason: collision with root package name */
    final Runnable f11981e;
    @VisibleForTesting

    /* renamed from: f  reason: collision with root package name */
    final Runnable f11982f;

    class a extends LiveData<T> {
        a() {
        }

        /* access modifiers changed from: protected */
        public void l() {
            g gVar = g.this;
            gVar.f11977a.execute(gVar.f11981e);
        }
    }

    class b implements Runnable {
        b() {
        }

        /* JADX INFO: finally extract failed */
        /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
        @androidx.annotation.WorkerThread
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r5 = this;
            L_0x0000:
                androidx.lifecycle.g r0 = androidx.lifecycle.g.this
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f11980d
                r1 = 0
                r2 = 1
                boolean r0 = r0.compareAndSet(r1, r2)
                if (r0 == 0) goto L_0x003b
                r0 = 0
                r3 = r1
            L_0x000e:
                androidx.lifecycle.g r4 = androidx.lifecycle.g.this     // Catch:{ all -> 0x0032 }
                java.util.concurrent.atomic.AtomicBoolean r4 = r4.f11979c     // Catch:{ all -> 0x0032 }
                boolean r4 = r4.compareAndSet(r2, r1)     // Catch:{ all -> 0x0032 }
                if (r4 == 0) goto L_0x0020
                androidx.lifecycle.g r0 = androidx.lifecycle.g.this     // Catch:{ all -> 0x0032 }
                java.lang.Object r0 = r0.a()     // Catch:{ all -> 0x0032 }
                r3 = r2
                goto L_0x000e
            L_0x0020:
                if (r3 == 0) goto L_0x0029
                androidx.lifecycle.g r2 = androidx.lifecycle.g.this     // Catch:{ all -> 0x0032 }
                androidx.lifecycle.LiveData<T> r2 = r2.f11978b     // Catch:{ all -> 0x0032 }
                r2.n(r0)     // Catch:{ all -> 0x0032 }
            L_0x0029:
                androidx.lifecycle.g r0 = androidx.lifecycle.g.this
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f11980d
                r0.set(r1)
                r1 = r3
                goto L_0x003b
            L_0x0032:
                r0 = move-exception
                androidx.lifecycle.g r2 = androidx.lifecycle.g.this
                java.util.concurrent.atomic.AtomicBoolean r2 = r2.f11980d
                r2.set(r1)
                throw r0
            L_0x003b:
                if (r1 == 0) goto L_0x0047
                androidx.lifecycle.g r0 = androidx.lifecycle.g.this
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f11979c
                boolean r0 = r0.get()
                if (r0 != 0) goto L_0x0000
            L_0x0047:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.g.b.run():void");
        }
    }

    class c implements Runnable {
        c() {
        }

        @MainThread
        public void run() {
            boolean h10 = g.this.f11978b.h();
            if (g.this.f11979c.compareAndSet(false, true) && h10) {
                g gVar = g.this;
                gVar.f11977a.execute(gVar.f11981e);
            }
        }
    }

    public g() {
        this(androidx.arch.core.executor.a.e());
    }

    public g(@NonNull Executor executor) {
        this.f11979c = new AtomicBoolean(true);
        this.f11980d = new AtomicBoolean(false);
        this.f11981e = new b();
        this.f11982f = new c();
        this.f11977a = executor;
        this.f11978b = new a();
    }

    /* access modifiers changed from: protected */
    @WorkerThread
    public abstract T a();

    @NonNull
    public LiveData<T> b() {
        return this.f11978b;
    }

    public void c() {
        androidx.arch.core.executor.a.f().b(this.f11982f);
    }
}
