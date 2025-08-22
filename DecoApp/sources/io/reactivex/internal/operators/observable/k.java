package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.observers.d;
import io.reactivex.observers.l;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

public final class k<T, U extends Collection<? super T>, B> extends a<T, U> {

    /* renamed from: b  reason: collision with root package name */
    final Callable<? extends e0<B>> f89631b;

    /* renamed from: c  reason: collision with root package name */
    final Callable<U> f89632c;

    static final class a<T, U extends Collection<? super T>, B> extends d<B> {

        /* renamed from: b  reason: collision with root package name */
        final b<T, U, B> f89633b;

        /* renamed from: c  reason: collision with root package name */
        boolean f89634c;

        a(b<T, U, B> bVar) {
            this.f89633b = bVar;
        }

        public void onComplete() {
            if (!this.f89634c) {
                this.f89634c = true;
                this.f89633b.l();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89634c) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89634c = true;
            this.f89633b.onError(th2);
        }

        public void onNext(B b10) {
            if (!this.f89634c) {
                this.f89634c = true;
                dispose();
                this.f89633b.l();
            }
        }
    }

    static final class b<T, U extends Collection<? super T>, B> extends io.reactivex.internal.observers.k<T, U, U> implements g0<T>, io.reactivex.disposables.b {
        final Callable<U> K;
        final Callable<? extends e0<B>> L;
        io.reactivex.disposables.b M;
        final AtomicReference<io.reactivex.disposables.b> P = new AtomicReference<>();
        U Q;

        b(g0<? super U> g0Var, Callable<U> callable, Callable<? extends e0<B>> callable2) {
            super(g0Var, new MpscLinkedQueue());
            this.K = callable;
            this.L = callable2;
        }

        /* renamed from: d */
        public void j(g0<? super U> g0Var, U u10) {
            this.F.onNext(u10);
        }

        public void dispose() {
            if (!this.H) {
                this.H = true;
                this.M.dispose();
                k();
                if (g()) {
                    this.G.clear();
                }
            }
        }

        public boolean isDisposed() {
            return this.H;
        }

        /* access modifiers changed from: package-private */
        public void k() {
            DisposableHelper.dispose(this.P);
        }

        /* access modifiers changed from: package-private */
        public void l() {
            try {
                U u10 = (Collection) io.reactivex.internal.functions.a.g(this.K.call(), "The buffer supplied is null");
                try {
                    e0 e0Var = (e0) io.reactivex.internal.functions.a.g(this.L.call(), "The boundary ObservableSource supplied is null");
                    a aVar = new a(this);
                    if (DisposableHelper.replace(this.P, aVar)) {
                        synchronized (this) {
                            U u11 = this.Q;
                            if (u11 != null) {
                                this.Q = u10;
                                e0Var.subscribe(aVar);
                                b(u11, false, this);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    io.reactivex.exceptions.a.b(th);
                    this.H = true;
                    this.M.dispose();
                    this.F.onError(th);
                }
            } catch (Throwable th3) {
                th = th3;
                io.reactivex.exceptions.a.b(th);
                dispose();
                this.F.onError(th);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0019, code lost:
            io.reactivex.internal.util.n.d(r3.G, r3.F, false, r3, r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x000b, code lost:
            r3.G.offer(r0);
            r3.I = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0017, code lost:
            if (g() == false) goto L_?;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onComplete() {
            /*
                r3 = this;
                monitor-enter(r3)
                U r0 = r3.Q     // Catch:{ all -> 0x0022 }
                if (r0 != 0) goto L_0x0007
                monitor-exit(r3)     // Catch:{ all -> 0x0022 }
                return
            L_0x0007:
                r1 = 0
                r3.Q = r1     // Catch:{ all -> 0x0022 }
                monitor-exit(r3)     // Catch:{ all -> 0x0022 }
                pl.n<U> r1 = r3.G
                r1.offer(r0)
                r0 = 1
                r3.I = r0
                boolean r0 = r3.g()
                if (r0 == 0) goto L_0x0021
                pl.n<U> r0 = r3.G
                io.reactivex.g0<? super V> r1 = r3.F
                r2 = 0
                io.reactivex.internal.util.n.d(r0, r1, r2, r3, r3)
            L_0x0021:
                return
            L_0x0022:
                r0 = move-exception
                monitor-exit(r3)     // Catch:{ all -> 0x0022 }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.k.b.onComplete():void");
        }

        public void onError(Throwable th2) {
            dispose();
            this.F.onError(th2);
        }

        public void onNext(T t10) {
            synchronized (this) {
                U u10 = this.Q;
                if (u10 != null) {
                    u10.add(t10);
                }
            }
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.M, bVar)) {
                this.M = bVar;
                g0<? super V> g0Var = this.F;
                try {
                    this.Q = (Collection) io.reactivex.internal.functions.a.g(this.K.call(), "The buffer supplied is null");
                    e0 e0Var = (e0) io.reactivex.internal.functions.a.g(this.L.call(), "The boundary ObservableSource supplied is null");
                    a aVar = new a(this);
                    this.P.set(aVar);
                    g0Var.onSubscribe(this);
                    if (!this.H) {
                        e0Var.subscribe(aVar);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.H = true;
                    bVar.dispose();
                    EmptyDisposable.error(th2, (g0<?>) g0Var);
                }
            }
        }
    }

    public k(e0<T> e0Var, Callable<? extends e0<B>> callable, Callable<U> callable2) {
        super(e0Var);
        this.f89631b = callable;
        this.f89632c = callable2;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super U> g0Var) {
        this.f89489a.subscribe(new b(new l(g0Var), this.f89632c, this.f89631b));
    }
}
