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

public final class FlowableIntervalRange extends j<Long> {

    /* renamed from: b  reason: collision with root package name */
    final h0 f88329b;

    /* renamed from: c  reason: collision with root package name */
    final long f88330c;

    /* renamed from: d  reason: collision with root package name */
    final long f88331d;

    /* renamed from: e  reason: collision with root package name */
    final long f88332e;

    /* renamed from: f  reason: collision with root package name */
    final long f88333f;

    /* renamed from: g  reason: collision with root package name */
    final TimeUnit f88334g;

    static final class IntervalRangeSubscriber extends AtomicLong implements q, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        long count;
        final p<? super Long> downstream;
        final long end;
        final AtomicReference<b> resource = new AtomicReference<>();

        IntervalRangeSubscriber(p<? super Long> pVar, long j10, long j11) {
            this.downstream = pVar;
            this.count = j10;
            this.end = j11;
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
            b bVar = this.resource.get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar != disposableHelper) {
                long j10 = get();
                if (j10 != 0) {
                    long j11 = this.count;
                    this.downstream.onNext(Long.valueOf(j11));
                    if (j11 == this.end) {
                        if (this.resource.get() != disposableHelper) {
                            this.downstream.onComplete();
                        }
                        DisposableHelper.dispose(this.resource);
                        return;
                    }
                    this.count = j11 + 1;
                    if (j10 != Long.MAX_VALUE) {
                        decrementAndGet();
                        return;
                    }
                    return;
                }
                p<? super Long> pVar = this.downstream;
                pVar.onError(new MissingBackpressureException("Can't deliver value " + this.count + " due to lack of requests"));
                DisposableHelper.dispose(this.resource);
            }
        }
    }

    public FlowableIntervalRange(long j10, long j11, long j12, long j13, TimeUnit timeUnit, h0 h0Var) {
        this.f88332e = j12;
        this.f88333f = j13;
        this.f88334g = timeUnit;
        this.f88329b = h0Var;
        this.f88330c = j10;
        this.f88331d = j11;
    }

    public void l6(p<? super Long> pVar) {
        IntervalRangeSubscriber intervalRangeSubscriber = new IntervalRangeSubscriber(pVar, this.f88330c, this.f88331d);
        pVar.onSubscribe(intervalRangeSubscriber);
        h0 h0Var = this.f88329b;
        if (h0Var instanceof l) {
            h0.c createWorker = h0Var.createWorker();
            intervalRangeSubscriber.a(createWorker);
            createWorker.schedulePeriodically(intervalRangeSubscriber, this.f88332e, this.f88333f, this.f88334g);
            return;
        }
        intervalRangeSubscriber.a(h0Var.schedulePeriodicallyDirect(intervalRangeSubscriber, this.f88332e, this.f88333f, this.f88334g));
    }
}
