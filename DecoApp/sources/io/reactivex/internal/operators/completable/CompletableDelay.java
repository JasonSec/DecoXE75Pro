package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableDelay extends a {

    /* renamed from: a  reason: collision with root package name */
    final g f88071a;

    /* renamed from: b  reason: collision with root package name */
    final long f88072b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f88073c;

    /* renamed from: d  reason: collision with root package name */
    final h0 f88074d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f88075e;

    static final class Delay extends AtomicReference<b> implements d, Runnable, b {
        private static final long serialVersionUID = 465972761105851022L;
        final long delay;
        final boolean delayError;
        final d downstream;
        Throwable error;
        final h0 scheduler;
        final TimeUnit unit;

        Delay(d dVar, long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
            this.downstream = dVar;
            this.delay = j10;
            this.unit = timeUnit;
            this.scheduler = h0Var;
            this.delayError = z10;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this, this.delay, this.unit));
        }

        public void onError(Throwable th2) {
            this.error = th2;
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this, this.delayError ? this.delay : 0, this.unit));
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        public void run() {
            Throwable th2 = this.error;
            this.error = null;
            if (th2 != null) {
                this.downstream.onError(th2);
            } else {
                this.downstream.onComplete();
            }
        }
    }

    public CompletableDelay(g gVar, long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        this.f88071a = gVar;
        this.f88072b = j10;
        this.f88073c = timeUnit;
        this.f88074d = h0Var;
        this.f88075e = z10;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        this.f88071a.e(new Delay(dVar, this.f88072b, this.f88073c, this.f88074d, this.f88075e));
    }
}
