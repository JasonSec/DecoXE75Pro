package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableObserveOn extends a {

    /* renamed from: a  reason: collision with root package name */
    final g f88083a;

    /* renamed from: b  reason: collision with root package name */
    final h0 f88084b;

    static final class ObserveOnCompletableObserver extends AtomicReference<b> implements d, b, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;
        final d downstream;
        Throwable error;
        final h0 scheduler;

        ObserveOnCompletableObserver(d dVar, h0 h0Var) {
            this.downstream = dVar;
            this.scheduler = h0Var;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }

        public void onError(Throwable th2) {
            this.error = th2;
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        public void run() {
            Throwable th2 = this.error;
            if (th2 != null) {
                this.error = null;
                this.downstream.onError(th2);
                return;
            }
            this.downstream.onComplete();
        }
    }

    public CompletableObserveOn(g gVar, h0 h0Var) {
        this.f88083a = gVar;
        this.f88084b = h0Var;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        this.f88083a.e(new ObserveOnCompletableObserver(dVar, this.f88084b));
    }
}
