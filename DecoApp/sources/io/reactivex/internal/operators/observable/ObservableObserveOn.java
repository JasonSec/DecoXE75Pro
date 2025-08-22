package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.exceptions.a;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.schedulers.l;
import pl.j;
import pl.o;

public final class ObservableObserveOn<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final h0 f89321b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f89322c;

    /* renamed from: d  reason: collision with root package name */
    final int f89323d;

    static final class ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements g0<T>, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;
        final int bufferSize;
        final boolean delayError;
        volatile boolean disposed;
        volatile boolean done;
        final g0<? super T> downstream;
        Throwable error;
        boolean outputFused;
        o<T> queue;
        int sourceMode;
        b upstream;
        final h0.c worker;

        ObserveOnObserver(g0<? super T> g0Var, h0.c cVar, boolean z10, int i10) {
            this.downstream = g0Var;
            this.worker = cVar;
            this.delayError = z10;
            this.bufferSize = i10;
        }

        /* access modifiers changed from: package-private */
        public boolean a(boolean z10, boolean z11, g0<? super T> g0Var) {
            if (this.disposed) {
                this.queue.clear();
                return true;
            } else if (!z10) {
                return false;
            } else {
                Throwable th2 = this.error;
                if (this.delayError) {
                    if (!z11) {
                        return false;
                    }
                    this.disposed = true;
                    if (th2 != null) {
                        g0Var.onError(th2);
                    } else {
                        g0Var.onComplete();
                    }
                    this.worker.dispose();
                    return true;
                } else if (th2 != null) {
                    this.disposed = true;
                    this.queue.clear();
                    g0Var.onError(th2);
                    this.worker.dispose();
                    return true;
                } else if (!z11) {
                    return false;
                } else {
                    this.disposed = true;
                    g0Var.onComplete();
                    this.worker.dispose();
                    return true;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            int i10 = 1;
            while (!this.disposed) {
                boolean z10 = this.done;
                Throwable th2 = this.error;
                if (this.delayError || !z10 || th2 == null) {
                    this.downstream.onNext(null);
                    if (z10) {
                        this.disposed = true;
                        Throwable th3 = this.error;
                        if (th3 != null) {
                            this.downstream.onError(th3);
                        } else {
                            this.downstream.onComplete();
                        }
                    } else {
                        i10 = addAndGet(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    }
                } else {
                    this.disposed = true;
                    this.downstream.onError(this.error);
                }
                this.worker.dispose();
                return;
            }
        }

        public void clear() {
            this.queue.clear();
        }

        /* access modifiers changed from: package-private */
        public void d() {
            o<T> oVar = this.queue;
            g0<? super T> g0Var = this.downstream;
            int i10 = 1;
            while (!a(this.done, oVar.isEmpty(), g0Var)) {
                while (true) {
                    boolean z10 = this.done;
                    try {
                        T poll = oVar.poll();
                        boolean z11 = poll == null;
                        if (!a(z10, z11, g0Var)) {
                            if (z11) {
                                i10 = addAndGet(-i10);
                                if (i10 == 0) {
                                    return;
                                }
                            } else {
                                g0Var.onNext(poll);
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        a.b(th2);
                        this.disposed = true;
                        this.upstream.dispose();
                        oVar.clear();
                        g0Var.onError(th2);
                        this.worker.dispose();
                        return;
                    }
                }
            }
        }

        public void dispose() {
            if (!this.disposed) {
                this.disposed = true;
                this.upstream.dispose();
                this.worker.dispose();
                if (!this.outputFused && getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            if (getAndIncrement() == 0) {
                this.worker.schedule(this);
            }
        }

        public boolean isDisposed() {
            return this.disposed;
        }

        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                e();
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.error = th2;
            this.done = true;
            e();
        }

        public void onNext(T t10) {
            if (!this.done) {
                if (this.sourceMode != 2) {
                    this.queue.offer(t10);
                }
                e();
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof j) {
                    j jVar = (j) bVar;
                    int requestFusion = jVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = jVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        e();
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

        @Nullable
        public T poll() throws Exception {
            return this.queue.poll();
        }

        public int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        public void run() {
            if (this.outputFused) {
                b();
            } else {
                d();
            }
        }
    }

    public ObservableObserveOn(e0<T> e0Var, h0 h0Var, boolean z10, int i10) {
        super(e0Var);
        this.f89321b = h0Var;
        this.f89322c = z10;
        this.f89323d = i10;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        h0 h0Var = this.f89321b;
        if (h0Var instanceof l) {
            this.f89489a.subscribe(g0Var);
            return;
        }
        this.f89489a.subscribe(new ObserveOnObserver(g0Var, h0Var.createWorker(), this.f89322c, this.f89323d));
    }
}
