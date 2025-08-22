package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.schedulers.l;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableIntervalRange extends z<Long> {

    /* renamed from: a  reason: collision with root package name */
    final h0 f89300a;

    /* renamed from: b  reason: collision with root package name */
    final long f89301b;

    /* renamed from: c  reason: collision with root package name */
    final long f89302c;

    /* renamed from: d  reason: collision with root package name */
    final long f89303d;

    /* renamed from: e  reason: collision with root package name */
    final long f89304e;

    /* renamed from: f  reason: collision with root package name */
    final TimeUnit f89305f;

    static final class IntervalRangeObserver extends AtomicReference<b> implements b, Runnable {
        private static final long serialVersionUID = 1891866368734007884L;
        long count;
        final g0<? super Long> downstream;
        final long end;

        IntervalRangeObserver(g0<? super Long> g0Var, long j10, long j11) {
            this.downstream = g0Var;
            this.count = j10;
            this.end = j11;
        }

        public void a(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        public void run() {
            if (!isDisposed()) {
                long j10 = this.count;
                this.downstream.onNext(Long.valueOf(j10));
                if (j10 == this.end) {
                    DisposableHelper.dispose(this);
                    this.downstream.onComplete();
                    return;
                }
                this.count = j10 + 1;
            }
        }
    }

    public ObservableIntervalRange(long j10, long j11, long j12, long j13, TimeUnit timeUnit, h0 h0Var) {
        this.f89303d = j12;
        this.f89304e = j13;
        this.f89305f = timeUnit;
        this.f89300a = h0Var;
        this.f89301b = j10;
        this.f89302c = j11;
    }

    public void subscribeActual(g0<? super Long> g0Var) {
        IntervalRangeObserver intervalRangeObserver = new IntervalRangeObserver(g0Var, this.f89301b, this.f89302c);
        g0Var.onSubscribe(intervalRangeObserver);
        h0 h0Var = this.f89300a;
        if (h0Var instanceof l) {
            h0.c createWorker = h0Var.createWorker();
            intervalRangeObserver.a(createWorker);
            createWorker.schedulePeriodically(intervalRangeObserver, this.f89303d, this.f89304e, this.f89305f);
            return;
        }
        intervalRangeObserver.a(h0Var.schedulePeriodicallyDirect(intervalRangeObserver, this.f89303d, this.f89304e, this.f89305f));
    }
}
