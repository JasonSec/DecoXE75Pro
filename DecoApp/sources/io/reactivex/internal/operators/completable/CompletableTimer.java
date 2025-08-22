package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableTimer extends a {

    /* renamed from: a  reason: collision with root package name */
    final long f88091a;

    /* renamed from: b  reason: collision with root package name */
    final TimeUnit f88092b;

    /* renamed from: c  reason: collision with root package name */
    final h0 f88093c;

    static final class TimerDisposable extends AtomicReference<b> implements b, Runnable {
        private static final long serialVersionUID = 3167244060586201109L;
        final d downstream;

        TimerDisposable(d dVar) {
            this.downstream = dVar;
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
            this.downstream.onComplete();
        }
    }

    public CompletableTimer(long j10, TimeUnit timeUnit, h0 h0Var) {
        this.f88091a = j10;
        this.f88092b = timeUnit;
        this.f88093c = h0Var;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        TimerDisposable timerDisposable = new TimerDisposable(dVar);
        dVar.onSubscribe(timerDisposable);
        timerDisposable.a(this.f88093c.scheduleDirect(timerDisposable, this.f88091a, this.f88092b));
    }
}
