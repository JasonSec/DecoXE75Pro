package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.InnerQueuedObserver;
import io.reactivex.internal.observers.j;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.a;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import ol.o;

public final class ObservableConcatMapEager<T, R> extends a<T, R> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends e0<? extends R>> f89220b;

    /* renamed from: c  reason: collision with root package name */
    final ErrorMode f89221c;

    /* renamed from: d  reason: collision with root package name */
    final int f89222d;

    /* renamed from: e  reason: collision with root package name */
    final int f89223e;

    static final class ConcatMapEagerMainObserver<T, R> extends AtomicInteger implements g0<T>, b, j<R> {
        private static final long serialVersionUID = 8080567949447303262L;
        int activeCount;
        volatile boolean cancelled;
        InnerQueuedObserver<R> current;
        volatile boolean done;
        final g0<? super R> downstream;
        final AtomicThrowable error = new AtomicThrowable();
        final ErrorMode errorMode;
        final o<? super T, ? extends e0<? extends R>> mapper;
        final int maxConcurrency;
        final ArrayDeque<InnerQueuedObserver<R>> observers = new ArrayDeque<>();
        final int prefetch;
        pl.o<T> queue;
        int sourceMode;
        b upstream;

        ConcatMapEagerMainObserver(g0<? super R> g0Var, o<? super T, ? extends e0<? extends R>> oVar, int i10, int i11, ErrorMode errorMode2) {
            this.downstream = g0Var;
            this.mapper = oVar;
            this.maxConcurrency = i10;
            this.prefetch = i11;
            this.errorMode = errorMode2;
        }

        public void a(InnerQueuedObserver<R> innerQueuedObserver, Throwable th2) {
            if (this.error.addThrowable(th2)) {
                if (this.errorMode == ErrorMode.IMMEDIATE) {
                    this.upstream.dispose();
                }
                innerQueuedObserver.setDone();
                drain();
                return;
            }
            a.Y(th2);
        }

        public void b(InnerQueuedObserver<R> innerQueuedObserver) {
            innerQueuedObserver.setDone();
            drain();
        }

        public void c(InnerQueuedObserver<R> innerQueuedObserver, R r10) {
            innerQueuedObserver.queue().offer(r10);
            drain();
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
            if (r0 != null) goto L_0x0004;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
            r0.dispose();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0007, code lost:
            r0 = r1.observers.poll();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:4:0x000f, code lost:
            if (r0 != null) goto L_0x0004;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x0011, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void d() {
            /*
                r1 = this;
                io.reactivex.internal.observers.InnerQueuedObserver<R> r0 = r1.current
                if (r0 == 0) goto L_0x0007
            L_0x0004:
                r0.dispose()
            L_0x0007:
                java.util.ArrayDeque<io.reactivex.internal.observers.InnerQueuedObserver<R>> r0 = r1.observers
                java.lang.Object r0 = r0.poll()
                io.reactivex.internal.observers.InnerQueuedObserver r0 = (io.reactivex.internal.observers.InnerQueuedObserver) r0
                if (r0 != 0) goto L_0x0004
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableConcatMapEager.ConcatMapEagerMainObserver.d():void");
        }

        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.dispose();
                e();
            }
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                pl.o<T> oVar = this.queue;
                ArrayDeque<InnerQueuedObserver<R>> arrayDeque = this.observers;
                g0<? super R> g0Var = this.downstream;
                ErrorMode errorMode2 = this.errorMode;
                int i10 = 1;
                while (true) {
                    int i11 = this.activeCount;
                    while (true) {
                        if (i11 == this.maxConcurrency) {
                            break;
                        } else if (this.cancelled) {
                            oVar.clear();
                            d();
                            return;
                        } else if (errorMode2 != ErrorMode.IMMEDIATE || ((Throwable) this.error.get()) == null) {
                            try {
                                T poll = oVar.poll();
                                if (poll == null) {
                                    break;
                                }
                                e0 e0Var = (e0) io.reactivex.internal.functions.a.g(this.mapper.apply(poll), "The mapper returned a null ObservableSource");
                                InnerQueuedObserver innerQueuedObserver = new InnerQueuedObserver(this, this.prefetch);
                                arrayDeque.offer(innerQueuedObserver);
                                e0Var.subscribe(innerQueuedObserver);
                                i11++;
                            } catch (Throwable th2) {
                                io.reactivex.exceptions.a.b(th2);
                                this.upstream.dispose();
                                oVar.clear();
                                d();
                                this.error.addThrowable(th2);
                                g0Var.onError(this.error.terminate());
                                return;
                            }
                        } else {
                            oVar.clear();
                            d();
                            g0Var.onError(this.error.terminate());
                            return;
                        }
                    }
                    this.activeCount = i11;
                    if (this.cancelled) {
                        oVar.clear();
                        d();
                        return;
                    } else if (errorMode2 != ErrorMode.IMMEDIATE || ((Throwable) this.error.get()) == null) {
                        InnerQueuedObserver<R> innerQueuedObserver2 = this.current;
                        if (innerQueuedObserver2 == null) {
                            if (errorMode2 != ErrorMode.BOUNDARY || ((Throwable) this.error.get()) == null) {
                                boolean z10 = this.done;
                                InnerQueuedObserver<R> poll2 = arrayDeque.poll();
                                boolean z11 = poll2 == null;
                                if (!z10 || !z11) {
                                    if (!z11) {
                                        this.current = poll2;
                                    }
                                    innerQueuedObserver2 = poll2;
                                } else if (((Throwable) this.error.get()) != null) {
                                    oVar.clear();
                                    d();
                                    g0Var.onError(this.error.terminate());
                                    return;
                                } else {
                                    g0Var.onComplete();
                                    return;
                                }
                            } else {
                                oVar.clear();
                                d();
                                g0Var.onError(this.error.terminate());
                                return;
                            }
                        }
                        if (innerQueuedObserver2 != null) {
                            pl.o<R> queue2 = innerQueuedObserver2.queue();
                            while (!this.cancelled) {
                                boolean isDone = innerQueuedObserver2.isDone();
                                if (errorMode2 != ErrorMode.IMMEDIATE || ((Throwable) this.error.get()) == null) {
                                    try {
                                        R poll3 = queue2.poll();
                                        boolean z12 = poll3 == null;
                                        if (isDone && z12) {
                                            this.current = null;
                                            this.activeCount--;
                                        } else if (!z12) {
                                            g0Var.onNext(poll3);
                                        }
                                    } catch (Throwable th3) {
                                        io.reactivex.exceptions.a.b(th3);
                                        this.error.addThrowable(th3);
                                    }
                                } else {
                                    oVar.clear();
                                    d();
                                    g0Var.onError(this.error.terminate());
                                    return;
                                }
                            }
                            oVar.clear();
                            d();
                            return;
                        }
                        i10 = addAndGet(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    } else {
                        oVar.clear();
                        d();
                        g0Var.onError(this.error.terminate());
                        return;
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            if (getAndIncrement() == 0) {
                do {
                    this.queue.clear();
                    d();
                } while (decrementAndGet() != 0);
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onComplete() {
            this.done = true;
            drain();
        }

        public void onError(Throwable th2) {
            if (this.error.addThrowable(th2)) {
                this.done = true;
                drain();
                return;
            }
            a.Y(th2);
        }

        public void onNext(T t10) {
            if (this.sourceMode == 0) {
                this.queue.offer(t10);
            }
            drain();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof pl.j) {
                    pl.j jVar = (pl.j) bVar;
                    int requestFusion = jVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = jVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
                        this.queue = jVar;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new io.reactivex.internal.queue.a(this.prefetch);
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableConcatMapEager(e0<T> e0Var, o<? super T, ? extends e0<? extends R>> oVar, ErrorMode errorMode, int i10, int i11) {
        super(e0Var);
        this.f89220b = oVar;
        this.f89221c = errorMode;
        this.f89222d = i10;
        this.f89223e = i11;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super R> g0Var) {
        this.f89489a.subscribe(new ConcatMapEagerMainObserver(g0Var, this.f89220b, this.f89222d, this.f89223e, this.f89221c));
    }
}
