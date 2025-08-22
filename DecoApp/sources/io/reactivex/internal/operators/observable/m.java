package io.reactivex.internal.operators.observable;

import androidx.camera.view.o;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.observers.k;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.n;
import io.reactivex.observers.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class m<T, U extends Collection<? super T>> extends a<T, U> {

    /* renamed from: b  reason: collision with root package name */
    final long f89654b;

    /* renamed from: c  reason: collision with root package name */
    final long f89655c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f89656d;

    /* renamed from: e  reason: collision with root package name */
    final h0 f89657e;

    /* renamed from: f  reason: collision with root package name */
    final Callable<U> f89658f;

    /* renamed from: g  reason: collision with root package name */
    final int f89659g;

    /* renamed from: h  reason: collision with root package name */
    final boolean f89660h;

    static final class a<T, U extends Collection<? super T>> extends k<T, U, U> implements Runnable, io.reactivex.disposables.b {
        final Callable<U> K;
        final long L;
        final TimeUnit M;
        final int P;
        final boolean Q;
        final h0.c S;
        U W;
        io.reactivex.disposables.b X;
        io.reactivex.disposables.b Y;
        long Z;

        /* renamed from: b1  reason: collision with root package name */
        long f89661b1;

        a(g0<? super U> g0Var, Callable<U> callable, long j10, TimeUnit timeUnit, int i10, boolean z10, h0.c cVar) {
            super(g0Var, new MpscLinkedQueue());
            this.K = callable;
            this.L = j10;
            this.M = timeUnit;
            this.P = i10;
            this.Q = z10;
            this.S = cVar;
        }

        /* renamed from: d */
        public void j(g0<? super U> g0Var, U u10) {
            g0Var.onNext(u10);
        }

        public void dispose() {
            if (!this.H) {
                this.H = true;
                this.Y.dispose();
                this.S.dispose();
                synchronized (this) {
                    this.W = null;
                }
            }
        }

        public boolean isDisposed() {
            return this.H;
        }

        public void onComplete() {
            U u10;
            this.S.dispose();
            synchronized (this) {
                u10 = this.W;
                this.W = null;
            }
            if (u10 != null) {
                this.G.offer(u10);
                this.I = true;
                if (g()) {
                    n.d(this.G, this.F, false, this, this);
                }
            }
        }

        public void onError(Throwable th2) {
            synchronized (this) {
                this.W = null;
            }
            this.F.onError(th2);
            this.S.dispose();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0021, code lost:
            if (r7.Q == false) goto L_0x0028;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0023, code lost:
            r7.X.dispose();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0028, code lost:
            c(r0, false, r7);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
            r8 = (java.util.Collection) io.reactivex.internal.functions.a.g(r7.K.call(), "The buffer supplied is null");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x003a, code lost:
            monitor-enter(r7);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
            r7.W = r8;
            r7.f89661b1++;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0042, code lost:
            monitor-exit(r7);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0045, code lost:
            if (r7.Q == false) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0047, code lost:
            r0 = r7.S;
            r4 = r7.L;
            r7.X = r0.schedulePeriodically(r7, r4, r4, r7.M);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0059, code lost:
            r8 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x005a, code lost:
            io.reactivex.exceptions.a.b(r8);
            r7.F.onError(r8);
            dispose();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x0065, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:?, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onNext(T r8) {
            /*
                r7 = this;
                monitor-enter(r7)
                U r0 = r7.W     // Catch:{ all -> 0x0066 }
                if (r0 != 0) goto L_0x0007
                monitor-exit(r7)     // Catch:{ all -> 0x0066 }
                return
            L_0x0007:
                r0.add(r8)     // Catch:{ all -> 0x0066 }
                int r8 = r0.size()     // Catch:{ all -> 0x0066 }
                int r1 = r7.P     // Catch:{ all -> 0x0066 }
                if (r8 >= r1) goto L_0x0014
                monitor-exit(r7)     // Catch:{ all -> 0x0066 }
                return
            L_0x0014:
                r8 = 0
                r7.W = r8     // Catch:{ all -> 0x0066 }
                long r1 = r7.Z     // Catch:{ all -> 0x0066 }
                r3 = 1
                long r1 = r1 + r3
                r7.Z = r1     // Catch:{ all -> 0x0066 }
                monitor-exit(r7)     // Catch:{ all -> 0x0066 }
                boolean r8 = r7.Q
                if (r8 == 0) goto L_0x0028
                io.reactivex.disposables.b r8 = r7.X
                r8.dispose()
            L_0x0028:
                r8 = 0
                r7.c(r0, r8, r7)
                java.util.concurrent.Callable<U> r8 = r7.K     // Catch:{ all -> 0x0059 }
                java.lang.Object r8 = r8.call()     // Catch:{ all -> 0x0059 }
                java.lang.String r0 = "The buffer supplied is null"
                java.lang.Object r8 = io.reactivex.internal.functions.a.g(r8, r0)     // Catch:{ all -> 0x0059 }
                java.util.Collection r8 = (java.util.Collection) r8     // Catch:{ all -> 0x0059 }
                monitor-enter(r7)
                r7.W = r8     // Catch:{ all -> 0x0056 }
                long r0 = r7.f89661b1     // Catch:{ all -> 0x0056 }
                long r0 = r0 + r3
                r7.f89661b1 = r0     // Catch:{ all -> 0x0056 }
                monitor-exit(r7)     // Catch:{ all -> 0x0056 }
                boolean r8 = r7.Q
                if (r8 == 0) goto L_0x0055
                io.reactivex.h0$c r0 = r7.S
                long r4 = r7.L
                java.util.concurrent.TimeUnit r6 = r7.M
                r1 = r7
                r2 = r4
                io.reactivex.disposables.b r8 = r0.schedulePeriodically(r1, r2, r4, r6)
                r7.X = r8
            L_0x0055:
                return
            L_0x0056:
                r8 = move-exception
                monitor-exit(r7)     // Catch:{ all -> 0x0056 }
                throw r8
            L_0x0059:
                r8 = move-exception
                io.reactivex.exceptions.a.b(r8)
                io.reactivex.g0<? super V> r0 = r7.F
                r0.onError(r8)
                r7.dispose()
                return
            L_0x0066:
                r8 = move-exception
                monitor-exit(r7)     // Catch:{ all -> 0x0066 }
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.m.a.onNext(java.lang.Object):void");
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.Y, bVar)) {
                this.Y = bVar;
                try {
                    this.W = (Collection) io.reactivex.internal.functions.a.g(this.K.call(), "The buffer supplied is null");
                    this.F.onSubscribe(this);
                    h0.c cVar = this.S;
                    long j10 = this.L;
                    this.X = cVar.schedulePeriodically(this, j10, j10, this.M);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    bVar.dispose();
                    EmptyDisposable.error(th2, (g0<?>) this.F);
                    this.S.dispose();
                }
            }
        }

        public void run() {
            try {
                U u10 = (Collection) io.reactivex.internal.functions.a.g(this.K.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    U u11 = this.W;
                    if (u11 != null) {
                        if (this.Z == this.f89661b1) {
                            this.W = u10;
                            c(u11, false, this);
                        }
                    }
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                dispose();
                this.F.onError(th2);
            }
        }
    }

    static final class b<T, U extends Collection<? super T>> extends k<T, U, U> implements Runnable, io.reactivex.disposables.b {
        final Callable<U> K;
        final long L;
        final TimeUnit M;
        final h0 P;
        io.reactivex.disposables.b Q;
        U S;
        final AtomicReference<io.reactivex.disposables.b> W = new AtomicReference<>();

        b(g0<? super U> g0Var, Callable<U> callable, long j10, TimeUnit timeUnit, h0 h0Var) {
            super(g0Var, new MpscLinkedQueue());
            this.K = callable;
            this.L = j10;
            this.M = timeUnit;
            this.P = h0Var;
        }

        /* renamed from: d */
        public void j(g0<? super U> g0Var, U u10) {
            this.F.onNext(u10);
        }

        public void dispose() {
            DisposableHelper.dispose(this.W);
            this.Q.dispose();
        }

        public boolean isDisposed() {
            return this.W.get() == DisposableHelper.DISPOSED;
        }

        public void onComplete() {
            U u10;
            synchronized (this) {
                u10 = this.S;
                this.S = null;
            }
            if (u10 != null) {
                this.G.offer(u10);
                this.I = true;
                if (g()) {
                    n.d(this.G, this.F, false, (io.reactivex.disposables.b) null, this);
                }
            }
            DisposableHelper.dispose(this.W);
        }

        public void onError(Throwable th2) {
            synchronized (this) {
                this.S = null;
            }
            this.F.onError(th2);
            DisposableHelper.dispose(this.W);
        }

        public void onNext(T t10) {
            synchronized (this) {
                U u10 = this.S;
                if (u10 != null) {
                    u10.add(t10);
                }
            }
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.Q, bVar)) {
                this.Q = bVar;
                try {
                    this.S = (Collection) io.reactivex.internal.functions.a.g(this.K.call(), "The buffer supplied is null");
                    this.F.onSubscribe(this);
                    if (!this.H) {
                        h0 h0Var = this.P;
                        long j10 = this.L;
                        io.reactivex.disposables.b schedulePeriodicallyDirect = h0Var.schedulePeriodicallyDirect(this, j10, j10, this.M);
                        if (!o.a(this.W, (Object) null, schedulePeriodicallyDirect)) {
                            schedulePeriodicallyDirect.dispose();
                        }
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    dispose();
                    EmptyDisposable.error(th2, (g0<?>) this.F);
                }
            }
        }

        public void run() {
            U u10;
            try {
                U u11 = (Collection) io.reactivex.internal.functions.a.g(this.K.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    u10 = this.S;
                    if (u10 != null) {
                        this.S = u11;
                    }
                }
                if (u10 == null) {
                    DisposableHelper.dispose(this.W);
                } else {
                    b(u10, false, this);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.F.onError(th2);
                dispose();
            }
        }
    }

    static final class c<T, U extends Collection<? super T>> extends k<T, U, U> implements Runnable, io.reactivex.disposables.b {
        final Callable<U> K;
        final long L;
        final long M;
        final TimeUnit P;
        final h0.c Q;
        final List<U> S = new LinkedList();
        io.reactivex.disposables.b W;

        final class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private final U f89662a;

            a(U u10) {
                this.f89662a = u10;
            }

            public void run() {
                synchronized (c.this) {
                    c.this.S.remove(this.f89662a);
                }
                c cVar = c.this;
                cVar.c(this.f89662a, false, cVar.Q);
            }
        }

        final class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private final U f89664a;

            b(U u10) {
                this.f89664a = u10;
            }

            public void run() {
                synchronized (c.this) {
                    c.this.S.remove(this.f89664a);
                }
                c cVar = c.this;
                cVar.c(this.f89664a, false, cVar.Q);
            }
        }

        c(g0<? super U> g0Var, Callable<U> callable, long j10, long j11, TimeUnit timeUnit, h0.c cVar) {
            super(g0Var, new MpscLinkedQueue());
            this.K = callable;
            this.L = j10;
            this.M = j11;
            this.P = timeUnit;
            this.Q = cVar;
        }

        /* renamed from: d */
        public void j(g0<? super U> g0Var, U u10) {
            g0Var.onNext(u10);
        }

        public void dispose() {
            if (!this.H) {
                this.H = true;
                m();
                this.W.dispose();
                this.Q.dispose();
            }
        }

        public boolean isDisposed() {
            return this.H;
        }

        /* access modifiers changed from: package-private */
        public void m() {
            synchronized (this) {
                this.S.clear();
            }
        }

        public void onComplete() {
            ArrayList<Collection> arrayList;
            synchronized (this) {
                arrayList = new ArrayList<>(this.S);
                this.S.clear();
            }
            for (Collection offer : arrayList) {
                this.G.offer(offer);
            }
            this.I = true;
            if (g()) {
                n.d(this.G, this.F, false, this.Q, this);
            }
        }

        public void onError(Throwable th2) {
            this.I = true;
            m();
            this.F.onError(th2);
            this.Q.dispose();
        }

        public void onNext(T t10) {
            synchronized (this) {
                for (U add : this.S) {
                    add.add(t10);
                }
            }
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.W, bVar)) {
                this.W = bVar;
                try {
                    Collection collection = (Collection) io.reactivex.internal.functions.a.g(this.K.call(), "The buffer supplied is null");
                    this.S.add(collection);
                    this.F.onSubscribe(this);
                    h0.c cVar = this.Q;
                    long j10 = this.M;
                    cVar.schedulePeriodically(this, j10, j10, this.P);
                    this.Q.schedule(new b(collection), this.L, this.P);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    bVar.dispose();
                    EmptyDisposable.error(th2, (g0<?>) this.F);
                    this.Q.dispose();
                }
            }
        }

        public void run() {
            if (!this.H) {
                try {
                    Collection collection = (Collection) io.reactivex.internal.functions.a.g(this.K.call(), "The bufferSupplier returned a null buffer");
                    synchronized (this) {
                        if (!this.H) {
                            this.S.add(collection);
                            this.Q.schedule(new a(collection), this.L, this.P);
                        }
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.F.onError(th2);
                    dispose();
                }
            }
        }
    }

    public m(e0<T> e0Var, long j10, long j11, TimeUnit timeUnit, h0 h0Var, Callable<U> callable, int i10, boolean z10) {
        super(e0Var);
        this.f89654b = j10;
        this.f89655c = j11;
        this.f89656d = timeUnit;
        this.f89657e = h0Var;
        this.f89658f = callable;
        this.f89659g = i10;
        this.f89660h = z10;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super U> g0Var) {
        if (this.f89654b == this.f89655c && this.f89659g == Integer.MAX_VALUE) {
            this.f89489a.subscribe(new b(new l(g0Var), this.f89658f, this.f89654b, this.f89656d, this.f89657e));
            return;
        }
        h0.c createWorker = this.f89657e.createWorker();
        if (this.f89654b == this.f89655c) {
            this.f89489a.subscribe(new a(new l(g0Var), this.f89658f, this.f89654b, this.f89656d, this.f89659g, this.f89660h, createWorker));
        } else {
            this.f89489a.subscribe(new c(new l(g0Var), this.f89658f, this.f89654b, this.f89655c, this.f89656d, createWorker));
        }
    }
}
