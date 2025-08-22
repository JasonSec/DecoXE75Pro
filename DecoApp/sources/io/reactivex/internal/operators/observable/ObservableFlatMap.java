package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.a;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import pl.j;
import pl.n;

public final class ObservableFlatMap<T, U> extends a<T, U> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends e0<? extends U>> f89241b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f89242c;

    /* renamed from: d  reason: collision with root package name */
    final int f89243d;

    /* renamed from: e  reason: collision with root package name */
    final int f89244e;

    static final class InnerObserver<T, U> extends AtomicReference<b> implements g0<U> {
        private static final long serialVersionUID = -4606175640614850599L;
        volatile boolean done;
        int fusionMode;

        /* renamed from: id  reason: collision with root package name */
        final long f89245id;
        final MergeObserver<T, U> parent;
        volatile pl.o<U> queue;

        InnerObserver(MergeObserver<T, U> mergeObserver, long j10) {
            this.f89245id = j10;
            this.parent = mergeObserver;
        }

        public void a() {
            DisposableHelper.dispose(this);
        }

        public void onComplete() {
            this.done = true;
            this.parent.d();
        }

        public void onError(Throwable th2) {
            if (this.parent.errors.addThrowable(th2)) {
                MergeObserver<T, U> mergeObserver = this.parent;
                if (!mergeObserver.delayErrors) {
                    mergeObserver.c();
                }
                this.done = true;
                this.parent.d();
                return;
            }
            a.Y(th2);
        }

        public void onNext(U u10) {
            if (this.fusionMode == 0) {
                this.parent.i(u10, this);
            } else {
                this.parent.d();
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar) && (bVar instanceof j)) {
                j jVar = (j) bVar;
                int requestFusion = jVar.requestFusion(7);
                if (requestFusion == 1) {
                    this.fusionMode = requestFusion;
                    this.queue = jVar;
                    this.done = true;
                    this.parent.d();
                } else if (requestFusion == 2) {
                    this.fusionMode = requestFusion;
                    this.queue = jVar;
                }
            }
        }
    }

    static final class MergeObserver<T, U> extends AtomicInteger implements b, g0<T> {

        /* renamed from: a  reason: collision with root package name */
        static final InnerObserver<?, ?>[] f89246a = new InnerObserver[0];

        /* renamed from: b  reason: collision with root package name */
        static final InnerObserver<?, ?>[] f89247b = new InnerObserver[0];
        private static final long serialVersionUID = -2117620485640801370L;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final g0<? super U> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        long lastId;
        int lastIndex;
        final o<? super T, ? extends e0<? extends U>> mapper;
        final int maxConcurrency;
        final AtomicReference<InnerObserver<?, ?>[]> observers;
        volatile n<U> queue;
        Queue<e0<? extends U>> sources;
        long uniqueId;
        b upstream;
        int wip;

        MergeObserver(g0<? super U> g0Var, o<? super T, ? extends e0<? extends U>> oVar, boolean z10, int i10, int i11) {
            this.downstream = g0Var;
            this.mapper = oVar;
            this.delayErrors = z10;
            this.maxConcurrency = i10;
            this.bufferSize = i11;
            if (i10 != Integer.MAX_VALUE) {
                this.sources = new ArrayDeque(i10);
            }
            this.observers = new AtomicReference<>(f89246a);
        }

        /* access modifiers changed from: package-private */
        public boolean a(InnerObserver<T, U> innerObserver) {
            InnerObserver<?, ?>[] innerObserverArr;
            InnerObserver[] innerObserverArr2;
            do {
                innerObserverArr = (InnerObserver[]) this.observers.get();
                if (innerObserverArr == f89247b) {
                    innerObserver.a();
                    return false;
                }
                int length = innerObserverArr.length;
                innerObserverArr2 = new InnerObserver[(length + 1)];
                System.arraycopy(innerObserverArr, 0, innerObserverArr2, 0, length);
                innerObserverArr2[length] = innerObserver;
            } while (!androidx.camera.view.o.a(this.observers, innerObserverArr, innerObserverArr2));
            return true;
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            if (this.cancelled) {
                return true;
            }
            Throwable th2 = (Throwable) this.errors.get();
            if (this.delayErrors || th2 == null) {
                return false;
            }
            c();
            Throwable terminate = this.errors.terminate();
            if (terminate != ExceptionHelper.f90335a) {
                this.downstream.onError(terminate);
            }
            return true;
        }

        /* access modifiers changed from: package-private */
        public boolean c() {
            InnerObserver<?, ?>[] innerObserverArr;
            this.upstream.dispose();
            InnerObserver<?, ?>[] innerObserverArr2 = (InnerObserver[]) this.observers.get();
            InnerObserver<?, ?>[] innerObserverArr3 = f89247b;
            if (innerObserverArr2 == innerObserverArr3 || (innerObserverArr = (InnerObserver[]) this.observers.getAndSet(innerObserverArr3)) == innerObserverArr3) {
                return false;
            }
            for (InnerObserver<?, ?> a10 : innerObserverArr) {
                a10.a();
            }
            return true;
        }

        /* access modifiers changed from: package-private */
        public void d() {
            if (getAndIncrement() == 0) {
                e();
            }
        }

        public void dispose() {
            Throwable terminate;
            if (!this.cancelled) {
                this.cancelled = true;
                if (c() && (terminate = this.errors.terminate()) != null && terminate != ExceptionHelper.f90335a) {
                    a.Y(terminate);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            int i10;
            int i11;
            g0<? super U> g0Var = this.downstream;
            int i12 = 1;
            while (!b()) {
                n<U> nVar = this.queue;
                int i13 = 0;
                if (nVar != null) {
                    while (!b()) {
                        U poll = nVar.poll();
                        if (poll != null) {
                            g0Var.onNext(poll);
                            i13++;
                        }
                    }
                    return;
                }
                if (i13 == 0) {
                    boolean z10 = this.done;
                    n<U> nVar2 = this.queue;
                    InnerObserver[] innerObserverArr = (InnerObserver[]) this.observers.get();
                    int length = innerObserverArr.length;
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        synchronized (this) {
                            i10 = this.sources.size();
                        }
                    } else {
                        i10 = 0;
                    }
                    if (!z10 || !((nVar2 == null || nVar2.isEmpty()) && length == 0 && i10 == 0)) {
                        if (length != 0) {
                            long j10 = this.lastId;
                            int i14 = this.lastIndex;
                            if (length <= i14 || innerObserverArr[i14].f89245id != j10) {
                                if (length <= i14) {
                                    i14 = 0;
                                }
                                for (int i15 = 0; i15 < length && innerObserverArr[i14].f89245id != j10; i15++) {
                                    i14++;
                                    if (i14 == length) {
                                        i14 = 0;
                                    }
                                }
                                this.lastIndex = i14;
                                this.lastId = innerObserverArr[i14].f89245id;
                            }
                            int i16 = 0;
                            while (i16 < length) {
                                if (!b()) {
                                    InnerObserver innerObserver = innerObserverArr[i14];
                                    pl.o<U> oVar = innerObserver.queue;
                                    if (oVar != null) {
                                        while (true) {
                                            try {
                                                U poll2 = oVar.poll();
                                                if (poll2 == null) {
                                                    break;
                                                }
                                                g0Var.onNext(poll2);
                                                if (b()) {
                                                    return;
                                                }
                                            } catch (Throwable th2) {
                                                io.reactivex.exceptions.a.b(th2);
                                                innerObserver.a();
                                                this.errors.addThrowable(th2);
                                                if (!b()) {
                                                    f(innerObserver);
                                                    i13++;
                                                    i11 = i14 + 1;
                                                    if (i11 != length) {
                                                    }
                                                } else {
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                    boolean z11 = innerObserver.done;
                                    pl.o<U> oVar2 = innerObserver.queue;
                                    if (z11 && (oVar2 == null || oVar2.isEmpty())) {
                                        f(innerObserver);
                                        if (!b()) {
                                            i13++;
                                        } else {
                                            return;
                                        }
                                    }
                                    i11 = i14 + 1;
                                    if (i11 != length) {
                                        i16++;
                                    }
                                    i11 = 0;
                                    i16++;
                                } else {
                                    return;
                                }
                            }
                            this.lastIndex = i14;
                            this.lastId = innerObserverArr[i14].f89245id;
                        }
                        if (i13 == 0) {
                            i12 = addAndGet(-i12);
                            if (i12 == 0) {
                                return;
                            }
                        } else if (this.maxConcurrency == Integer.MAX_VALUE) {
                        }
                    } else {
                        Throwable terminate = this.errors.terminate();
                        if (terminate == ExceptionHelper.f90335a) {
                            return;
                        }
                        if (terminate == null) {
                            g0Var.onComplete();
                            return;
                        } else {
                            g0Var.onError(terminate);
                            return;
                        }
                    }
                } else if (this.maxConcurrency == Integer.MAX_VALUE) {
                }
                h(i13);
            }
        }

        /* access modifiers changed from: package-private */
        public void f(InnerObserver<T, U> innerObserver) {
            InnerObserver<T, U>[] innerObserverArr;
            InnerObserver<?, ?>[] innerObserverArr2;
            do {
                innerObserverArr = (InnerObserver[]) this.observers.get();
                int length = innerObserverArr.length;
                if (length != 0) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            i10 = -1;
                            break;
                        } else if (innerObserverArr[i10] == innerObserver) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                    if (i10 >= 0) {
                        if (length == 1) {
                            innerObserverArr2 = f89246a;
                        } else {
                            InnerObserver<?, ?>[] innerObserverArr3 = new InnerObserver[(length - 1)];
                            System.arraycopy(innerObserverArr, 0, innerObserverArr3, 0, i10);
                            System.arraycopy(innerObserverArr, i10 + 1, innerObserverArr3, i10, (length - i10) - 1);
                            innerObserverArr2 = innerObserverArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!androidx.camera.view.o.a(this.observers, innerObserverArr, innerObserverArr2));
        }

        /* access modifiers changed from: package-private */
        public void g(e0<? extends U> e0Var) {
            boolean z10;
            while (e0Var instanceof Callable) {
                if (j((Callable) e0Var) && this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        e0Var = this.sources.poll();
                        if (e0Var == null) {
                            z10 = true;
                            this.wip--;
                        } else {
                            z10 = false;
                        }
                    }
                    if (z10) {
                        d();
                        return;
                    }
                } else {
                    return;
                }
            }
            long j10 = this.uniqueId;
            this.uniqueId = 1 + j10;
            InnerObserver innerObserver = new InnerObserver(this, j10);
            if (a(innerObserver)) {
                e0Var.subscribe(innerObserver);
            }
        }

        /* access modifiers changed from: package-private */
        public void h(int i10) {
            while (true) {
                int i11 = i10 - 1;
                if (i10 != 0) {
                    synchronized (this) {
                        e0 poll = this.sources.poll();
                        if (poll == null) {
                            this.wip--;
                        } else {
                            g(poll);
                        }
                    }
                    i10 = i11;
                } else {
                    return;
                }
            }
            while (true) {
            }
        }

        /* access modifiers changed from: package-private */
        public void i(U u10, InnerObserver<T, U> innerObserver) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                pl.o oVar = innerObserver.queue;
                if (oVar == null) {
                    oVar = new io.reactivex.internal.queue.a(this.bufferSize);
                    innerObserver.queue = oVar;
                }
                oVar.offer(u10);
                if (getAndIncrement() != 0) {
                    return;
                }
            } else {
                this.downstream.onNext(u10);
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            e();
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        /* access modifiers changed from: package-private */
        public boolean j(Callable<? extends U> callable) {
            try {
                Object call = callable.call();
                if (call == null) {
                    return true;
                }
                if (get() != 0 || !compareAndSet(0, 1)) {
                    n<U> nVar = this.queue;
                    if (nVar == null) {
                        nVar = this.maxConcurrency == Integer.MAX_VALUE ? new io.reactivex.internal.queue.a<>(this.bufferSize) : new SpscArrayQueue<>(this.maxConcurrency);
                        this.queue = nVar;
                    }
                    if (!nVar.offer(call)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return true;
                    } else if (getAndIncrement() != 0) {
                        return false;
                    }
                } else {
                    this.downstream.onNext(call);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                }
                e();
                return true;
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.errors.addThrowable(th2);
                d();
                return true;
            }
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                d();
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                a.Y(th2);
            } else if (this.errors.addThrowable(th2)) {
                this.done = true;
                d();
            } else {
                a.Y(th2);
            }
        }

        public void onNext(T t10) {
            if (!this.done) {
                try {
                    e0 e0Var = (e0) io.reactivex.internal.functions.a.g(this.mapper.apply(t10), "The mapper returned a null ObservableSource");
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        synchronized (this) {
                            int i10 = this.wip;
                            if (i10 == this.maxConcurrency) {
                                this.sources.offer(e0Var);
                                return;
                            }
                            this.wip = i10 + 1;
                        }
                    }
                    g(e0Var);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.upstream.dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableFlatMap(e0<T> e0Var, o<? super T, ? extends e0<? extends U>> oVar, boolean z10, int i10, int i11) {
        super(e0Var);
        this.f89241b = oVar;
        this.f89242c = z10;
        this.f89243d = i10;
        this.f89244e = i11;
    }

    public void subscribeActual(g0<? super U> g0Var) {
        if (!ObservableScalarXMap.b(this.f89489a, g0Var, this.f89241b)) {
            this.f89489a.subscribe(new MergeObserver(g0Var, this.f89241b, this.f89242c, this.f89243d, this.f89244e));
        }
    }
}
