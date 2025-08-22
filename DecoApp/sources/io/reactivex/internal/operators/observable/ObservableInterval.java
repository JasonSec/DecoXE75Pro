package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.schedulers.l;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableInterval extends z<Long> {

    /* renamed from: a  reason: collision with root package name */
    final h0 f89296a;

    /* renamed from: b  reason: collision with root package name */
    final long f89297b;

    /* renamed from: c  reason: collision with root package name */
    final long f89298c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f89299d;

    static final class IntervalObserver extends AtomicReference<b> implements b, Runnable {
        private static final long serialVersionUID = 346773832286157679L;
        long count;
        final g0<? super Long> downstream;

        IntervalObserver(g0<? super Long> g0Var) {
            this.downstream = g0Var;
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
            if (get() != DisposableHelper.DISPOSED) {
                g0<? super Long> g0Var = this.downstream;
                long j10 = this.count;
                this.count = 1 + j10;
                g0Var.onNext(Long.valueOf(j10));
            }
        }
    }

    public ObservableInterval(long j10, long j11, TimeUnit timeUnit, h0 h0Var) {
        this.f89297b = j10;
        this.f89298c = j11;
        this.f89299d = timeUnit;
        this.f89296a = h0Var;
    }

    public void subscribeActual(g0<? super Long> g0Var) {
        IntervalObserver intervalObserver = new IntervalObserver(g0Var);
        g0Var.onSubscribe(intervalObserver);
        h0 h0Var = this.f89296a;
        if (h0Var instanceof l) {
            h0.c createWorker = h0Var.createWorker();
            intervalObserver.a(createWorker);
            createWorker.schedulePeriodically(intervalObserver, this.f89297b, this.f89298c, this.f89299d);
            return;
        }
        intervalObserver.a(h0Var.schedulePeriodicallyDirect(intervalObserver, this.f89297b, this.f89298c, this.f89299d));
    }
}
