package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableTimer extends j<Long> {

    /* renamed from: b  reason: collision with root package name */
    final h0 f88511b;

    /* renamed from: c  reason: collision with root package name */
    final long f88512c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f88513d;

    static final class TimerSubscriber extends AtomicReference<b> implements q, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        final p<? super Long> downstream;
        volatile boolean requested;

        TimerSubscriber(p<? super Long> pVar) {
            this.downstream = pVar;
        }

        public void a(b bVar) {
            DisposableHelper.trySet(this, bVar);
        }

        public void cancel() {
            DisposableHelper.dispose(this);
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                this.requested = true;
            }
        }

        public void run() {
            if (get() == DisposableHelper.DISPOSED) {
                return;
            }
            if (this.requested) {
                this.downstream.onNext(0L);
                lazySet(EmptyDisposable.INSTANCE);
                this.downstream.onComplete();
                return;
            }
            lazySet(EmptyDisposable.INSTANCE);
            this.downstream.onError(new MissingBackpressureException("Can't deliver value due to lack of requests"));
        }
    }

    public FlowableTimer(long j10, TimeUnit timeUnit, h0 h0Var) {
        this.f88512c = j10;
        this.f88513d = timeUnit;
        this.f88511b = h0Var;
    }

    public void l6(p<? super Long> pVar) {
        TimerSubscriber timerSubscriber = new TimerSubscriber(pVar);
        pVar.onSubscribe(timerSubscriber);
        timerSubscriber.a(this.f88511b.scheduleDirect(timerSubscriber, this.f88512c, this.f88513d));
    }
}
