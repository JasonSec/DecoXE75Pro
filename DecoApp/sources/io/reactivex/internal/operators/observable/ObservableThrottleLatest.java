package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableThrottleLatest<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final long f89433b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f89434c;

    /* renamed from: d  reason: collision with root package name */
    final h0 f89435d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f89436e;

    static final class ThrottleLatestObserver<T> extends AtomicInteger implements g0<T>, b, Runnable {
        private static final long serialVersionUID = -8296689127439125014L;
        volatile boolean cancelled;
        volatile boolean done;
        final g0<? super T> downstream;
        final boolean emitLast;
        Throwable error;
        final AtomicReference<T> latest = new AtomicReference<>();
        final long timeout;
        volatile boolean timerFired;
        boolean timerRunning;
        final TimeUnit unit;
        b upstream;
        final h0.c worker;

        ThrottleLatestObserver(g0<? super T> g0Var, long j10, TimeUnit timeUnit, h0.c cVar, boolean z10) {
            this.downstream = g0Var;
            this.timeout = j10;
            this.unit = timeUnit;
            this.worker = cVar;
            this.emitLast = z10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                AtomicReference<T> atomicReference = this.latest;
                g0<? super T> g0Var = this.downstream;
                int i10 = 1;
                while (!this.cancelled) {
                    boolean z10 = this.done;
                    if (!z10 || this.error == null) {
                        boolean z11 = atomicReference.get() == null;
                        if (z10) {
                            T andSet = atomicReference.getAndSet((Object) null);
                            if (!z11 && this.emitLast) {
                                g0Var.onNext(andSet);
                            }
                            g0Var.onComplete();
                        } else {
                            if (z11) {
                                if (this.timerFired) {
                                    this.timerRunning = false;
                                    this.timerFired = false;
                                }
                            } else if (!this.timerRunning || this.timerFired) {
                                g0Var.onNext(atomicReference.getAndSet((Object) null));
                                this.timerFired = false;
                                this.timerRunning = true;
                                this.worker.schedule(this, this.timeout, this.unit);
                            }
                            i10 = addAndGet(-i10);
                            if (i10 == 0) {
                                return;
                            }
                        }
                    } else {
                        atomicReference.lazySet((Object) null);
                        g0Var.onError(this.error);
                    }
                    this.worker.dispose();
                    return;
                }
                atomicReference.lazySet((Object) null);
            }
        }

        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.worker.dispose();
            if (getAndIncrement() == 0) {
                this.latest.lazySet((Object) null);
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
            this.error = th2;
            this.done = true;
            a();
        }

        public void onNext(T t10) {
            this.latest.set(t10);
            a();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void run() {
            this.timerFired = true;
            a();
        }
    }

    public ObservableThrottleLatest(z<T> zVar, long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        super(zVar);
        this.f89433b = j10;
        this.f89434c = timeUnit;
        this.f89435d = h0Var;
        this.f89436e = z10;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new ThrottleLatestObserver(g0Var, this.f89433b, this.f89434c, this.f89435d.createWorker(), this.f89436e));
    }
}
