package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.h0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleTimer extends i0<Long> {

    /* renamed from: a  reason: collision with root package name */
    final long f90042a;

    /* renamed from: b  reason: collision with root package name */
    final TimeUnit f90043b;

    /* renamed from: c  reason: collision with root package name */
    final h0 f90044c;

    static final class TimerDisposable extends AtomicReference<b> implements b, Runnable {
        private static final long serialVersionUID = 8465401857522493082L;
        final l0<? super Long> downstream;

        TimerDisposable(l0<? super Long> l0Var) {
            this.downstream = l0Var;
        }

        /* access modifiers changed from: package-private */
        public void a(b bVar) {
            DisposableHelper.replace(this, bVar);
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void run() {
            this.downstream.onSuccess(0L);
        }
    }

    public SingleTimer(long j10, TimeUnit timeUnit, h0 h0Var) {
        this.f90042a = j10;
        this.f90043b = timeUnit;
        this.f90044c = h0Var;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super Long> l0Var) {
        TimerDisposable timerDisposable = new TimerDisposable(l0Var);
        l0Var.onSubscribe(timerDisposable);
        timerDisposable.a(this.f90044c.scheduleDirect(timerDisposable, this.f90042a, this.f90043b));
    }
}
