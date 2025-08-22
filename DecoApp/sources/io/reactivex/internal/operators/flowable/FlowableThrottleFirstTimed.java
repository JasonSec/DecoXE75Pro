package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.h0;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.plugins.a;
import io.reactivex.subscribers.e;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableThrottleFirstTimed<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final long f88493c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f88494d;

    /* renamed from: e  reason: collision with root package name */
    final h0 f88495e;

    static final class DebounceTimedSubscriber<T> extends AtomicLong implements o<T>, q, Runnable {
        private static final long serialVersionUID = -9102637559663639004L;
        boolean done;
        final p<? super T> downstream;
        volatile boolean gate;
        final long timeout;
        final SequentialDisposable timer = new SequentialDisposable();
        final TimeUnit unit;
        q upstream;
        final h0.c worker;

        DebounceTimedSubscriber(p<? super T> pVar, long j10, TimeUnit timeUnit, h0.c cVar) {
            this.downstream = pVar;
            this.timeout = j10;
            this.unit = timeUnit;
            this.worker = cVar;
        }

        public void cancel() {
            this.upstream.cancel();
            this.worker.dispose();
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.downstream.onComplete();
                this.worker.dispose();
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                a.Y(th2);
                return;
            }
            this.done = true;
            this.downstream.onError(th2);
            this.worker.dispose();
        }

        public void onNext(T t10) {
            if (!this.done && !this.gate) {
                this.gate = true;
                if (get() != 0) {
                    this.downstream.onNext(t10);
                    b.e(this, 1);
                    io.reactivex.disposables.b bVar = (io.reactivex.disposables.b) this.timer.get();
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    this.timer.replace(this.worker.schedule(this, this.timeout, this.unit));
                    return;
                }
                this.done = true;
                cancel();
                this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
            }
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
                b.a(this, j10);
            }
        }

        public void run() {
            this.gate = false;
        }
    }

    public FlowableThrottleFirstTimed(j<T> jVar, long j10, TimeUnit timeUnit, h0 h0Var) {
        super(jVar);
        this.f88493c = j10;
        this.f88494d = timeUnit;
        this.f88495e = h0Var;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new DebounceTimedSubscriber(new e(pVar), this.f88493c, this.f88494d, this.f88495e.createWorker()));
    }
}
