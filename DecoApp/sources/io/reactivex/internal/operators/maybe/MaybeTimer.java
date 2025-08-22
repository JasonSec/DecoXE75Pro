package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.q;
import io.reactivex.t;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeTimer extends q<Long> {

    /* renamed from: a  reason: collision with root package name */
    final long f88974a;

    /* renamed from: b  reason: collision with root package name */
    final TimeUnit f88975b;

    /* renamed from: c  reason: collision with root package name */
    final h0 f88976c;

    static final class TimerDisposable extends AtomicReference<b> implements b, Runnable {
        private static final long serialVersionUID = 2875964065294031672L;
        final t<? super Long> downstream;

        TimerDisposable(t<? super Long> tVar) {
            this.downstream = tVar;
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

    public MaybeTimer(long j10, TimeUnit timeUnit, h0 h0Var) {
        this.f88974a = j10;
        this.f88975b = timeUnit;
        this.f88976c = h0Var;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super Long> tVar) {
        TimerDisposable timerDisposable = new TimerDisposable(tVar);
        tVar.onSubscribe(timerDisposable);
        timerDisposable.a(this.f88976c.scheduleDirect(timerDisposable, this.f88974a, this.f88975b));
    }
}
