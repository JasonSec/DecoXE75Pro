package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.h0;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.o;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableThrottleLatest<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final long f88496c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f88497d;

    /* renamed from: e  reason: collision with root package name */
    final h0 f88498e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f88499f;

    static final class ThrottleLatestSubscriber<T> extends AtomicInteger implements o<T>, q, Runnable {
        private static final long serialVersionUID = -8296689127439125014L;
        volatile boolean cancelled;
        volatile boolean done;
        final p<? super T> downstream;
        final boolean emitLast;
        long emitted;
        Throwable error;
        final AtomicReference<T> latest = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();
        final long timeout;
        volatile boolean timerFired;
        boolean timerRunning;
        final TimeUnit unit;
        q upstream;
        final h0.c worker;

        ThrottleLatestSubscriber(p<? super T> pVar, long j10, TimeUnit timeUnit, h0.c cVar, boolean z10) {
            this.downstream = pVar;
            this.timeout = j10;
            this.unit = timeUnit;
            this.worker = cVar;
            this.emitLast = z10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            Throwable missingBackpressureException;
            if (getAndIncrement() == 0) {
                AtomicReference<T> atomicReference = this.latest;
                AtomicLong atomicLong = this.requested;
                p<? super T> pVar = this.downstream;
                int i10 = 1;
                while (!this.cancelled) {
                    boolean z10 = this.done;
                    if (!z10 || this.error == null) {
                        boolean z11 = atomicReference.get() == null;
                        if (z10) {
                            if (z11 || !this.emitLast) {
                                atomicReference.lazySet((Object) null);
                            } else {
                                T andSet = atomicReference.getAndSet((Object) null);
                                long j10 = this.emitted;
                                if (j10 != atomicLong.get()) {
                                    this.emitted = j10 + 1;
                                    pVar.onNext(andSet);
                                } else {
                                    missingBackpressureException = new MissingBackpressureException("Could not emit final value due to lack of requests");
                                }
                            }
                            pVar.onComplete();
                            this.worker.dispose();
                            return;
                        }
                        if (z11) {
                            if (this.timerFired) {
                                this.timerRunning = false;
                                this.timerFired = false;
                            }
                        } else if (!this.timerRunning || this.timerFired) {
                            T andSet2 = atomicReference.getAndSet((Object) null);
                            long j11 = this.emitted;
                            if (j11 != atomicLong.get()) {
                                pVar.onNext(andSet2);
                                this.emitted = j11 + 1;
                                this.timerFired = false;
                                this.timerRunning = true;
                                this.worker.schedule(this, this.timeout, this.unit);
                            } else {
                                this.upstream.cancel();
                                missingBackpressureException = new MissingBackpressureException("Could not emit value due to lack of requests");
                            }
                        }
                        i10 = addAndGet(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    } else {
                        atomicReference.lazySet((Object) null);
                        missingBackpressureException = this.error;
                    }
                    pVar.onError(missingBackpressureException);
                    this.worker.dispose();
                    return;
                }
                atomicReference.lazySet((Object) null);
            }
        }

        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.worker.dispose();
            if (getAndIncrement() == 0) {
                this.latest.lazySet((Object) null);
            }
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

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
            }
        }

        public void run() {
            this.timerFired = true;
            a();
        }
    }

    public FlowableThrottleLatest(j<T> jVar, long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        super(jVar);
        this.f88496c = j10;
        this.f88497d = timeUnit;
        this.f88498e = h0Var;
        this.f88499f = z10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new ThrottleLatestSubscriber(pVar, this.f88496c, this.f88497d, this.f88498e.createWorker(), this.f88499f));
    }
}
