package androidx.camera.core.impl;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.utils.futures.f;
import androidx.core.util.r;
import com.google.auto.value.AutoValue;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

@RequiresApi(21)
public abstract class g2<T> implements u1<T> {

    /* renamed from: g  reason: collision with root package name */
    private static final int f4233g = 0;

    /* renamed from: a  reason: collision with root package name */
    private final Object f4234a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final AtomicReference<Object> f4235b;
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private int f4236c = 0;
    @GuardedBy("mLock")

    /* renamed from: d  reason: collision with root package name */
    private boolean f4237d = false;
    @GuardedBy("mLock")

    /* renamed from: e  reason: collision with root package name */
    private final Map<u1.a<? super T>, b<T>> f4238e = new HashMap();
    @GuardedBy("mLock")

    /* renamed from: f  reason: collision with root package name */
    private final CopyOnWriteArraySet<b<T>> f4239f = new CopyOnWriteArraySet<>();

    @AutoValue
    static abstract class a {
        a() {
        }

        @NonNull
        static a b(@NonNull Throwable th2) {
            return new j(th2);
        }

        @NonNull
        public abstract Throwable a();
    }

    private static final class b<T> implements Runnable {

        /* renamed from: h  reason: collision with root package name */
        private static final Object f4240h = new Object();

        /* renamed from: i  reason: collision with root package name */
        private static final int f4241i = -1;

        /* renamed from: a  reason: collision with root package name */
        private final Executor f4242a;

        /* renamed from: b  reason: collision with root package name */
        private final u1.a<? super T> f4243b;

        /* renamed from: c  reason: collision with root package name */
        private final AtomicBoolean f4244c = new AtomicBoolean(true);

        /* renamed from: d  reason: collision with root package name */
        private final AtomicReference<Object> f4245d;

        /* renamed from: e  reason: collision with root package name */
        private Object f4246e = f4240h;
        @GuardedBy("this")

        /* renamed from: f  reason: collision with root package name */
        private int f4247f = -1;
        @GuardedBy("this")

        /* renamed from: g  reason: collision with root package name */
        private boolean f4248g = false;

        b(@NonNull AtomicReference<Object> atomicReference, @NonNull Executor executor, @NonNull u1.a<? super T> aVar) {
            this.f4245d = atomicReference;
            this.f4242a = executor;
            this.f4243b = aVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f4244c.set(false);
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b(int r2) {
            /*
                r1 = this;
                monitor-enter(r1)
                java.util.concurrent.atomic.AtomicBoolean r0 = r1.f4244c     // Catch:{ all -> 0x002c }
                boolean r0 = r0.get()     // Catch:{ all -> 0x002c }
                if (r0 != 0) goto L_0x000b
                monitor-exit(r1)     // Catch:{ all -> 0x002c }
                return
            L_0x000b:
                int r0 = r1.f4247f     // Catch:{ all -> 0x002c }
                if (r2 > r0) goto L_0x0011
                monitor-exit(r1)     // Catch:{ all -> 0x002c }
                return
            L_0x0011:
                r1.f4247f = r2     // Catch:{ all -> 0x002c }
                boolean r2 = r1.f4248g     // Catch:{ all -> 0x002c }
                if (r2 == 0) goto L_0x0019
                monitor-exit(r1)     // Catch:{ all -> 0x002c }
                return
            L_0x0019:
                r2 = 1
                r1.f4248g = r2     // Catch:{ all -> 0x002c }
                monitor-exit(r1)     // Catch:{ all -> 0x002c }
                java.util.concurrent.Executor r2 = r1.f4242a     // Catch:{ all -> 0x0023 }
                r2.execute(r1)     // Catch:{ all -> 0x0023 }
                goto L_0x0028
            L_0x0023:
                monitor-enter(r1)
                r2 = 0
                r1.f4248g = r2     // Catch:{ all -> 0x0029 }
                monitor-exit(r1)     // Catch:{ all -> 0x0029 }
            L_0x0028:
                return
            L_0x0029:
                r2 = move-exception
                monitor-exit(r1)     // Catch:{ all -> 0x0029 }
                throw r2
            L_0x002c:
                r2 = move-exception
                monitor-exit(r1)     // Catch:{ all -> 0x002c }
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.g2.b.b(int):void");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x001d, code lost:
            if (java.util.Objects.equals(r4.f4246e, r0) != false) goto L_0x0036;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x001f, code lost:
            r4.f4246e = r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0023, code lost:
            if ((r0 instanceof androidx.camera.core.impl.g2.a) == false) goto L_0x0031;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0025, code lost:
            r4.f4243b.onError(((androidx.camera.core.impl.g2.a) r0).a());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0031, code lost:
            r4.f4243b.a(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0036, code lost:
            monitor-enter(r4);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0039, code lost:
            if (r2 == r4.f4247f) goto L_0x004e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0041, code lost:
            if (r4.f4244c.get() != false) goto L_0x0044;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0044, code lost:
            r0 = r4.f4245d.get();
            r2 = r4.f4247f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x004c, code lost:
            monitor-exit(r4);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x004e, code lost:
            r4.f4248g = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0050, code lost:
            monitor-exit(r4);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0051, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r4 = this;
                monitor-enter(r4)
                java.util.concurrent.atomic.AtomicBoolean r0 = r4.f4244c     // Catch:{ all -> 0x0055 }
                boolean r0 = r0.get()     // Catch:{ all -> 0x0055 }
                r1 = 0
                if (r0 != 0) goto L_0x000e
                r4.f4248g = r1     // Catch:{ all -> 0x0055 }
                monitor-exit(r4)     // Catch:{ all -> 0x0055 }
                return
            L_0x000e:
                java.util.concurrent.atomic.AtomicReference<java.lang.Object> r0 = r4.f4245d     // Catch:{ all -> 0x0055 }
                java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x0055 }
                int r2 = r4.f4247f     // Catch:{ all -> 0x0055 }
                monitor-exit(r4)     // Catch:{ all -> 0x0055 }
            L_0x0017:
                java.lang.Object r3 = r4.f4246e
                boolean r3 = java.util.Objects.equals(r3, r0)
                if (r3 != 0) goto L_0x0036
                r4.f4246e = r0
                boolean r3 = r0 instanceof androidx.camera.core.impl.g2.a
                if (r3 == 0) goto L_0x0031
                androidx.camera.core.impl.u1$a<? super T> r3 = r4.f4243b
                androidx.camera.core.impl.g2$a r0 = (androidx.camera.core.impl.g2.a) r0
                java.lang.Throwable r0 = r0.a()
                r3.onError(r0)
                goto L_0x0036
            L_0x0031:
                androidx.camera.core.impl.u1$a<? super T> r3 = r4.f4243b
                r3.a(r0)
            L_0x0036:
                monitor-enter(r4)
                int r0 = r4.f4247f     // Catch:{ all -> 0x0052 }
                if (r2 == r0) goto L_0x004e
                java.util.concurrent.atomic.AtomicBoolean r0 = r4.f4244c     // Catch:{ all -> 0x0052 }
                boolean r0 = r0.get()     // Catch:{ all -> 0x0052 }
                if (r0 != 0) goto L_0x0044
                goto L_0x004e
            L_0x0044:
                java.util.concurrent.atomic.AtomicReference<java.lang.Object> r0 = r4.f4245d     // Catch:{ all -> 0x0052 }
                java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x0052 }
                int r2 = r4.f4247f     // Catch:{ all -> 0x0052 }
                monitor-exit(r4)     // Catch:{ all -> 0x0052 }
                goto L_0x0017
            L_0x004e:
                r4.f4248g = r1     // Catch:{ all -> 0x0052 }
                monitor-exit(r4)     // Catch:{ all -> 0x0052 }
                return
            L_0x0052:
                r0 = move-exception
                monitor-exit(r4)     // Catch:{ all -> 0x0052 }
                throw r0
            L_0x0055:
                r0 = move-exception
                monitor-exit(r4)     // Catch:{ all -> 0x0055 }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.g2.b.run():void");
        }
    }

    g2(@Nullable Object obj, boolean z10) {
        AtomicReference<Object> atomicReference;
        if (z10) {
            r.b(obj instanceof Throwable, "Initial errors must be Throwable");
            atomicReference = new AtomicReference<>(a.b((Throwable) obj));
        } else {
            atomicReference = new AtomicReference<>(obj);
        }
        this.f4235b = atomicReference;
    }

    @GuardedBy("mLock")
    private void d(@NonNull u1.a<? super T> aVar) {
        b remove = this.f4238e.remove(aVar);
        if (remove != null) {
            remove.a();
            this.f4239f.remove(remove);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002a, code lost:
        if (r1.hasNext() == false) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002c, code lost:
        r1.next().b(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0036, code lost:
        r1 = r3.f4234a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0038, code lost:
        monitor-enter(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003b, code lost:
        if (r3.f4236c != r4) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003d, code lost:
        r3.f4237d = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0040, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0041, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0042, code lost:
        r4 = r3.f4239f.iterator();
        r0 = r3.f4236c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x004a, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004b, code lost:
        r1 = r4;
        r4 = r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void g(@androidx.annotation.Nullable java.lang.Object r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f4234a
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r1 = r3.f4235b     // Catch:{ all -> 0x0051 }
            java.lang.Object r1 = r1.getAndSet(r4)     // Catch:{ all -> 0x0051 }
            boolean r4 = java.util.Objects.equals(r1, r4)     // Catch:{ all -> 0x0051 }
            if (r4 == 0) goto L_0x0011
            monitor-exit(r0)     // Catch:{ all -> 0x0051 }
            return
        L_0x0011:
            int r4 = r3.f4236c     // Catch:{ all -> 0x0051 }
            r1 = 1
            int r4 = r4 + r1
            r3.f4236c = r4     // Catch:{ all -> 0x0051 }
            boolean r2 = r3.f4237d     // Catch:{ all -> 0x0051 }
            if (r2 == 0) goto L_0x001d
            monitor-exit(r0)     // Catch:{ all -> 0x0051 }
            return
        L_0x001d:
            r3.f4237d = r1     // Catch:{ all -> 0x0051 }
            java.util.concurrent.CopyOnWriteArraySet<androidx.camera.core.impl.g2$b<T>> r1 = r3.f4239f     // Catch:{ all -> 0x0051 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x0051 }
            monitor-exit(r0)     // Catch:{ all -> 0x0051 }
        L_0x0026:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L_0x0036
            java.lang.Object r0 = r1.next()
            androidx.camera.core.impl.g2$b r0 = (androidx.camera.core.impl.g2.b) r0
            r0.b(r4)
            goto L_0x0026
        L_0x0036:
            java.lang.Object r1 = r3.f4234a
            monitor-enter(r1)
            int r0 = r3.f4236c     // Catch:{ all -> 0x004e }
            if (r0 != r4) goto L_0x0042
            r4 = 0
            r3.f4237d = r4     // Catch:{ all -> 0x004e }
            monitor-exit(r1)     // Catch:{ all -> 0x004e }
            return
        L_0x0042:
            java.util.concurrent.CopyOnWriteArraySet<androidx.camera.core.impl.g2$b<T>> r4 = r3.f4239f     // Catch:{ all -> 0x004e }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x004e }
            int r0 = r3.f4236c     // Catch:{ all -> 0x004e }
            monitor-exit(r1)     // Catch:{ all -> 0x004e }
            r1 = r4
            r4 = r0
            goto L_0x0026
        L_0x004e:
            r4 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x004e }
            throw r4
        L_0x0051:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0051 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.g2.g(java.lang.Object):void");
    }

    @NonNull
    public e3.a<T> a() {
        Object obj = this.f4235b.get();
        return obj instanceof a ? f.f(((a) obj).a()) : f.h(obj);
    }

    public void b(@NonNull Executor executor, @NonNull u1.a<? super T> aVar) {
        b bVar;
        synchronized (this.f4234a) {
            d(aVar);
            bVar = new b(this.f4235b, executor, aVar);
            this.f4238e.put(aVar, bVar);
            this.f4239f.add(bVar);
        }
        bVar.b(0);
    }

    public void c(@NonNull u1.a<? super T> aVar) {
        synchronized (this.f4234a) {
            d(aVar);
        }
    }

    /* access modifiers changed from: package-private */
    public void e(@Nullable T t10) {
        g(t10);
    }

    /* access modifiers changed from: package-private */
    public void f(@NonNull Throwable th2) {
        g(a.b(th2));
    }
}
