package io.reactivex.internal.operators.mixed;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.t;
import io.reactivex.w;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import pl.n;

public final class ObservableConcatMapMaybe<T, R> extends z<R> {

    /* renamed from: a  reason: collision with root package name */
    final z<T> f89143a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends w<? extends R>> f89144b;

    /* renamed from: c  reason: collision with root package name */
    final ErrorMode f89145c;

    /* renamed from: d  reason: collision with root package name */
    final int f89146d;

    static final class ConcatMapMaybeMainObserver<T, R> extends AtomicInteger implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        static final int f89147a = 0;

        /* renamed from: b  reason: collision with root package name */
        static final int f89148b = 1;

        /* renamed from: c  reason: collision with root package name */
        static final int f89149c = 2;
        private static final long serialVersionUID = -9140123220065488293L;
        volatile boolean cancelled;
        volatile boolean done;
        final g0<? super R> downstream;
        final ErrorMode errorMode;
        final AtomicThrowable errors = new AtomicThrowable();
        final ConcatMapMaybeObserver<R> inner = new ConcatMapMaybeObserver<>(this);
        R item;
        final o<? super T, ? extends w<? extends R>> mapper;
        final n<T> queue;
        volatile int state;
        b upstream;

        static final class ConcatMapMaybeObserver<R> extends AtomicReference<b> implements t<R> {
            private static final long serialVersionUID = -3051469169682093892L;
            final ConcatMapMaybeMainObserver<?, R> parent;

            ConcatMapMaybeObserver(ConcatMapMaybeMainObserver<?, R> concatMapMaybeMainObserver) {
                this.parent = concatMapMaybeMainObserver;
            }

            /* access modifiers changed from: package-private */
            public void a() {
                DisposableHelper.dispose(this);
            }

            public void onComplete() {
                this.parent.b();
            }

            public void onError(Throwable th2) {
                this.parent.c(th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.replace(this, bVar);
            }

            public void onSuccess(R r10) {
                this.parent.d(r10);
            }
        }

        ConcatMapMaybeMainObserver(g0<? super R> g0Var, o<? super T, ? extends w<? extends R>> oVar, int i10, ErrorMode errorMode2) {
            this.downstream = g0Var;
            this.mapper = oVar;
            this.errorMode = errorMode2;
            this.queue = new a(i10);
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                g0<? super R> g0Var = this.downstream;
                ErrorMode errorMode2 = this.errorMode;
                n<T> nVar = this.queue;
                AtomicThrowable atomicThrowable = this.errors;
                int i10 = 1;
                while (true) {
                    if (this.cancelled) {
                        nVar.clear();
                        this.item = null;
                    } else {
                        int i11 = this.state;
                        if (atomicThrowable.get() == null || !(errorMode2 == ErrorMode.IMMEDIATE || (errorMode2 == ErrorMode.BOUNDARY && i11 == 0))) {
                            boolean z10 = false;
                            if (i11 == 0) {
                                boolean z11 = this.done;
                                T poll = nVar.poll();
                                if (poll == null) {
                                    z10 = true;
                                }
                                if (z11 && z10) {
                                    Throwable terminate = atomicThrowable.terminate();
                                    if (terminate == null) {
                                        g0Var.onComplete();
                                        return;
                                    } else {
                                        g0Var.onError(terminate);
                                        return;
                                    }
                                } else if (!z10) {
                                    try {
                                        w wVar = (w) io.reactivex.internal.functions.a.g(this.mapper.apply(poll), "The mapper returned a null MaybeSource");
                                        this.state = 1;
                                        wVar.a(this.inner);
                                    } catch (Throwable th2) {
                                        io.reactivex.exceptions.a.b(th2);
                                        this.upstream.dispose();
                                        nVar.clear();
                                        atomicThrowable.addThrowable(th2);
                                    }
                                }
                            } else if (i11 == 2) {
                                R r10 = this.item;
                                this.item = null;
                                g0Var.onNext(r10);
                                this.state = 0;
                            }
                        }
                    }
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                }
                nVar.clear();
                this.item = null;
                g0Var.onError(atomicThrowable.terminate());
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.state = 0;
            a();
        }

        /* access modifiers changed from: package-private */
        public void c(Throwable th2) {
            if (this.errors.addThrowable(th2)) {
                if (this.errorMode != ErrorMode.END) {
                    this.upstream.dispose();
                }
                this.state = 0;
                a();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        /* access modifiers changed from: package-private */
        public void d(R r10) {
            this.item = r10;
            this.state = 2;
            a();
        }

        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.inner.a();
            if (getAndIncrement() == 0) {
                this.queue.clear();
                this.item = null;
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onComplete() {
            this.done = true;
            a();
        }

        public void onError(Throwable th2) {
            if (this.errors.addThrowable(th2)) {
                if (this.errorMode == ErrorMode.IMMEDIATE) {
                    this.inner.a();
                }
                this.done = true;
                a();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            this.queue.offer(t10);
            a();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableConcatMapMaybe(z<T> zVar, o<? super T, ? extends w<? extends R>> oVar, ErrorMode errorMode, int i10) {
        this.f89143a = zVar;
        this.f89144b = oVar;
        this.f89145c = errorMode;
        this.f89146d = i10;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super R> g0Var) {
        if (!b.b(this.f89143a, this.f89144b, g0Var)) {
            this.f89143a.subscribe(new ConcatMapMaybeMainObserver(g0Var, this.f89144b, this.f89146d, this.f89145c));
        }
    }
}
