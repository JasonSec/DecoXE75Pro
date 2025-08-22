package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.observers.k;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.observers.d;
import java.util.Collection;
import java.util.concurrent.Callable;

public final class l<T, U extends Collection<? super T>, B> extends a<T, U> {

    /* renamed from: b  reason: collision with root package name */
    final e0<B> f89641b;

    /* renamed from: c  reason: collision with root package name */
    final Callable<U> f89642c;

    static final class a<T, U extends Collection<? super T>, B> extends d<B> {

        /* renamed from: b  reason: collision with root package name */
        final b<T, U, B> f89643b;

        a(b<T, U, B> bVar) {
            this.f89643b = bVar;
        }

        public void onComplete() {
            this.f89643b.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89643b.onError(th2);
        }

        public void onNext(B b10) {
            this.f89643b.k();
        }
    }

    static final class b<T, U extends Collection<? super T>, B> extends k<T, U, U> implements g0<T>, io.reactivex.disposables.b {
        final Callable<U> K;
        final e0<B> L;
        io.reactivex.disposables.b M;
        io.reactivex.disposables.b P;
        U Q;

        b(g0<? super U> g0Var, Callable<U> callable, e0<B> e0Var) {
            super(g0Var, new MpscLinkedQueue());
            this.K = callable;
            this.L = e0Var;
        }

        /* renamed from: d */
        public void j(g0<? super U> g0Var, U u10) {
            this.F.onNext(u10);
        }

        public void dispose() {
            if (!this.H) {
                this.H = true;
                this.P.dispose();
                this.M.dispose();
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
            try {
                U u10 = (Collection) io.reactivex.internal.functions.a.g(this.K.call(), "The buffer supplied is null");
                synchronized (this) {
                    U u11 = this.Q;
                    if (u11 != null) {
                        this.Q = u10;
                        b(u11, false, this);
                    }
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                dispose();
                this.F.onError(th2);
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.l.b.onComplete():void");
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
                try {
                    this.Q = (Collection) io.reactivex.internal.functions.a.g(this.K.call(), "The buffer supplied is null");
                    a aVar = new a(this);
                    this.P = aVar;
                    this.F.onSubscribe(this);
                    if (!this.H) {
                        this.L.subscribe(aVar);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.H = true;
                    bVar.dispose();
                    EmptyDisposable.error(th2, (g0<?>) this.F);
                }
            }
        }
    }

    public l(e0<T> e0Var, e0<B> e0Var2, Callable<U> callable) {
        super(e0Var);
        this.f89641b = e0Var2;
        this.f89642c = callable;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super U> g0Var) {
        this.f89489a.subscribe(new b(new io.reactivex.observers.l(g0Var), this.f89642c, this.f89641b));
    }
}
