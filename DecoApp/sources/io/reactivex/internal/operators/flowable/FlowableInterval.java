package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.schedulers.l;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableInterval extends j<Long> {

    /* renamed from: b  reason: collision with root package name */
    final h0 f88325b;

    /* renamed from: c  reason: collision with root package name */
    final long f88326c;

    /* renamed from: d  reason: collision with root package name */
    final long f88327d;

    /* renamed from: e  reason: collision with root package name */
    final TimeUnit f88328e;

    static final class IntervalSubscriber extends AtomicLong implements q, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        long count;
        final p<? super Long> downstream;
        final AtomicReference<b> resource = new AtomicReference<>();

        IntervalSubscriber(p<? super Long> pVar) {
            this.downstream = pVar;
        }

        public void a(b bVar) {
            DisposableHelper.setOnce(this.resource, bVar);
        }

        public void cancel() {
            DisposableHelper.dispose(this.resource);
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                io.reactivex.internal.util.b.a(this, j10);
            }
        }

        public void run() {
            if (this.resource.get() == DisposableHelper.DISPOSED) {
                return;
            }
            if (get() != 0) {
                p<? super Long> pVar = this.downstream;
                long j10 = this.count;
                this.count = j10 + 1;
                pVar.onNext(Long.valueOf(j10));
                io.reactivex.internal.util.b.e(this, 1);
                return;
            }
            p<? super Long> pVar2 = this.downstream;
            pVar2.onError(new MissingBackpressureException("Can't deliver value " + this.count + " due to lack of requests"));
            DisposableHelper.dispose(this.resource);
        }
    }

    public FlowableInterval(long j10, long j11, TimeUnit timeUnit, h0 h0Var) {
        this.f88326c = j10;
        this.f88327d = j11;
        this.f88328e = timeUnit;
        this.f88325b = h0Var;
    }

    public void l6(p<? super Long> pVar) {
        IntervalSubscriber intervalSubscriber = new IntervalSubscriber(pVar);
        pVar.onSubscribe(intervalSubscriber);
        h0 h0Var = this.f88325b;
        if (h0Var instanceof l) {
            h0.c createWorker = h0Var.createWorker();
            intervalSubscriber.a(createWorker);
            createWorker.schedulePeriodically(intervalSubscriber, this.f88326c, this.f88327d, this.f88328e);
            return;
        }
        intervalSubscriber.a(h0Var.schedulePeriodicallyDirect(intervalSubscriber, this.f88326c, this.f88327d, this.f88328e));
    }
}
