package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableTimer extends z<Long> {

    /* renamed from: a  reason: collision with root package name */
    final h0 f89448a;

    /* renamed from: b  reason: collision with root package name */
    final long f89449b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f89450c;

    static final class TimerObserver extends AtomicReference<b> implements b, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        final g0<? super Long> downstream;

        TimerObserver(g0<? super Long> g0Var) {
            this.downstream = g0Var;
        }

        public void a(b bVar) {
            DisposableHelper.trySet(this, bVar);
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        public void run() {
            if (!isDisposed()) {
                this.downstream.onNext(0L);
                lazySet(EmptyDisposable.INSTANCE);
                this.downstream.onComplete();
            }
        }
    }

    public ObservableTimer(long j10, TimeUnit timeUnit, h0 h0Var) {
        this.f89449b = j10;
        this.f89450c = timeUnit;
        this.f89448a = h0Var;
    }

    public void subscribeActual(g0<? super Long> g0Var) {
        TimerObserver timerObserver = new TimerObserver(g0Var);
        g0Var.onSubscribe(timerObserver);
        timerObserver.a(this.f89448a.scheduleDirect(timerObserver, this.f89449b, this.f89450c));
    }
}
