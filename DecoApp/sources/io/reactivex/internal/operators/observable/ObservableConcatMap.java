package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.observers.l;
import io.reactivex.plugins.a;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import pl.j;

public final class ObservableConcatMap<T, U> extends a<T, U> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends e0<? extends U>> f89217b;

    /* renamed from: c  reason: collision with root package name */
    final int f89218c;

    /* renamed from: d  reason: collision with root package name */
    final ErrorMode f89219d;

    static final class ConcatMapDelayErrorObserver<T, R> extends AtomicInteger implements g0<T>, b {
        private static final long serialVersionUID = -6951100001833242599L;
        volatile boolean active;
        final int bufferSize;
        volatile boolean cancelled;
        volatile boolean done;
        final g0<? super R> downstream;
        final AtomicThrowable error = new AtomicThrowable();
        final o<? super T, ? extends e0<? extends R>> mapper;
        final DelayErrorInnerObserver<R> observer;
        pl.o<T> queue;
        int sourceMode;
        final boolean tillTheEnd;
        b upstream;

        static final class DelayErrorInnerObserver<R> extends AtomicReference<b> implements g0<R> {
            private static final long serialVersionUID = 2620149119579502636L;
            final g0<? super R> downstream;
            final ConcatMapDelayErrorObserver<?, R> parent;

            DelayErrorInnerObserver(g0<? super R> g0Var, ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver) {
                this.downstream = g0Var;
                this.parent = concatMapDelayErrorObserver;
            }

            /* access modifiers changed from: package-private */
            public void a() {
                DisposableHelper.dispose(this);
            }

            public void onComplete() {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                concatMapDelayErrorObserver.active = false;
                concatMapDelayErrorObserver.a();
            }

            public void onError(Throwable th2) {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                if (concatMapDelayErrorObserver.error.addThrowable(th2)) {
                    if (!concatMapDelayErrorObserver.tillTheEnd) {
                        concatMapDelayErrorObserver.upstream.dispose();
                    }
                    concatMapDelayErrorObserver.active = false;
                    concatMapDelayErrorObserver.a();
                    return;
                }
                a.Y(th2);
            }

            public void onNext(R r10) {
                this.downstream.onNext(r10);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.replace(this, bVar);
            }
        }

        ConcatMapDelayErrorObserver(g0<? super R> g0Var, o<? super T, ? extends e0<? extends R>> oVar, int i10, boolean z10) {
            this.downstream = g0Var;
            this.mapper = oVar;
            this.bufferSize = i10;
            this.tillTheEnd = z10;
            this.observer = new DelayErrorInnerObserver<>(g0Var, this);
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                g0<? super R> g0Var = this.downstream;
                pl.o<T> oVar = this.queue;
                AtomicThrowable atomicThrowable = this.error;
                while (true) {
                    if (!this.active) {
                        if (!this.cancelled) {
                            if (!this.tillTheEnd && ((Throwable) atomicThrowable.get()) != null) {
                                oVar.clear();
                                this.cancelled = true;
                                break;
                            }
                            boolean z10 = this.done;
                            try {
                                T poll = oVar.poll();
                                boolean z11 = poll == null;
                                if (z10 && z11) {
                                    this.cancelled = true;
                                    Throwable terminate = atomicThrowable.terminate();
                                    if (terminate != null) {
                                        g0Var.onError(terminate);
                                        return;
                                    } else {
                                        g0Var.onComplete();
                                        return;
                                    }
                                } else if (!z11) {
                                    try {
                                        e0 e0Var = (e0) io.reactivex.internal.functions.a.g(this.mapper.apply(poll), "The mapper returned a null ObservableSource");
                                        if (e0Var instanceof Callable) {
                                            try {
                                                Object call = ((Callable) e0Var).call();
                                                if (call != null && !this.cancelled) {
                                                    g0Var.onNext(call);
                                                }
                                            } catch (Throwable th2) {
                                                io.reactivex.exceptions.a.b(th2);
                                                atomicThrowable.addThrowable(th2);
                                            }
                                        } else {
                                            this.active = true;
                                            e0Var.subscribe(this.observer);
                                        }
                                    } catch (Throwable th3) {
                                        io.reactivex.exceptions.a.b(th3);
                                        this.cancelled = true;
                                        this.upstream.dispose();
                                        oVar.clear();
                                        atomicThrowable.addThrowable(th3);
                                    }
                                }
                            } catch (Throwable th4) {
                                io.reactivex.exceptions.a.b(th4);
                                this.cancelled = true;
                                this.upstream.dispose();
                                atomicThrowable.addThrowable(th4);
                            }
                        } else {
                            oVar.clear();
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                g0Var.onError(atomicThrowable.terminate());
            }
        }

        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.observer.a();
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onComplete() {
            this.done = true;
            a();
        }

        public void onError(Throwable th2) {
            if (this.error.addThrowable(th2)) {
                this.done = true;
                a();
                return;
            }
            a.Y(th2);
        }

        public void onNext(T t10) {
            if (this.sourceMode == 0) {
                this.queue.offer(t10);
            }
            a();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof j) {
                    j jVar = (j) bVar;
                    int requestFusion = jVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = jVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        a();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
                        this.queue = jVar;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new io.reactivex.internal.queue.a(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }
    }

    static final class SourceObserver<T, U> extends AtomicInteger implements g0<T>, b {
        private static final long serialVersionUID = 8828587559905699186L;
        volatile boolean active;
        final int bufferSize;
        volatile boolean disposed;
        volatile boolean done;
        final g0<? super U> downstream;
        int fusionMode;
        final InnerObserver<U> inner;
        final o<? super T, ? extends e0<? extends U>> mapper;
        pl.o<T> queue;
        b upstream;

        static final class InnerObserver<U> extends AtomicReference<b> implements g0<U> {
            private static final long serialVersionUID = -7449079488798789337L;
            final g0<? super U> downstream;
            final SourceObserver<?, ?> parent;

            InnerObserver(g0<? super U> g0Var, SourceObserver<?, ?> sourceObserver) {
                this.downstream = g0Var;
                this.parent = sourceObserver;
            }

            /* access modifiers changed from: package-private */
            public void a() {
                DisposableHelper.dispose(this);
            }

            public void onComplete() {
                this.parent.b();
            }

            public void onError(Throwable th2) {
                this.parent.dispose();
                this.downstream.onError(th2);
            }

            public void onNext(U u10) {
                this.downstream.onNext(u10);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.replace(this, bVar);
            }
        }

        SourceObserver(g0<? super U> g0Var, o<? super T, ? extends e0<? extends U>> oVar, int i10) {
            this.downstream = g0Var;
            this.mapper = oVar;
            this.bufferSize = i10;
            this.inner = new InnerObserver<>(g0Var, this);
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                while (!this.disposed) {
                    if (!this.active) {
                        boolean z10 = this.done;
                        try {
                            T poll = this.queue.poll();
                            boolean z11 = poll == null;
                            if (z10 && z11) {
                                this.disposed = true;
                                this.downstream.onComplete();
                                return;
                            } else if (!z11) {
                                try {
                                    e0 e0Var = (e0) io.reactivex.internal.functions.a.g(this.mapper.apply(poll), "The mapper returned a null ObservableSource");
                                    this.active = true;
                                    e0Var.subscribe(this.inner);
                                } catch (Throwable th2) {
                                    io.reactivex.exceptions.a.b(th2);
                                    dispose();
                                    this.queue.clear();
                                    this.downstream.onError(th2);
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            io.reactivex.exceptions.a.b(th3);
                            dispose();
                            this.queue.clear();
                            this.downstream.onError(th3);
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                this.queue.clear();
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.active = false;
            a();
        }

        public void dispose() {
            this.disposed = true;
            this.inner.a();
            this.upstream.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public boolean isDisposed() {
            return this.disposed;
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                a();
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                a.Y(th2);
                return;
            }
            this.done = true;
            dispose();
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.done) {
                if (this.fusionMode == 0) {
                    this.queue.offer(t10);
                }
                a();
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof j) {
                    j jVar = (j) bVar;
                    int requestFusion = jVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.fusionMode = requestFusion;
                        this.queue = jVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        a();
                        return;
                    } else if (requestFusion == 2) {
                        this.fusionMode = requestFusion;
                        this.queue = jVar;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new io.reactivex.internal.queue.a(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableConcatMap(e0<T> e0Var, o<? super T, ? extends e0<? extends U>> oVar, int i10, ErrorMode errorMode) {
        super(e0Var);
        this.f89217b = oVar;
        this.f89219d = errorMode;
        this.f89218c = Math.max(8, i10);
    }

    public void subscribeActual(g0<? super U> g0Var) {
        if (!ObservableScalarXMap.b(this.f89489a, g0Var, this.f89217b)) {
            if (this.f89219d == ErrorMode.IMMEDIATE) {
                this.f89489a.subscribe(new SourceObserver(new l(g0Var), this.f89217b, this.f89218c));
            } else {
                this.f89489a.subscribe(new ConcatMapDelayErrorObserver(g0Var, this.f89217b, this.f89218c, this.f89219d == ErrorMode.END));
            }
        }
    }
}
