package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.g;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableTakeUntil<T, U> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final e0<? extends U> f89429b;

    static final class TakeUntilMainObserver<T, U> extends AtomicInteger implements g0<T>, b {
        private static final long serialVersionUID = 1418547743690811973L;
        final g0<? super T> downstream;
        final AtomicThrowable error = new AtomicThrowable();
        final TakeUntilMainObserver<T, U>.OtherObserver otherObserver = new OtherObserver();
        final AtomicReference<b> upstream = new AtomicReference<>();

        final class OtherObserver extends AtomicReference<b> implements g0<U> {
            private static final long serialVersionUID = -8693423678067375039L;

            OtherObserver() {
            }

            public void onComplete() {
                TakeUntilMainObserver.this.a();
            }

            public void onError(Throwable th2) {
                TakeUntilMainObserver.this.b(th2);
            }

            public void onNext(U u10) {
                DisposableHelper.dispose(this);
                TakeUntilMainObserver.this.a();
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        TakeUntilMainObserver(g0<? super T> g0Var) {
            this.downstream = g0Var;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            DisposableHelper.dispose(this.upstream);
            g.a(this.downstream, this, this.error);
        }

        /* access modifiers changed from: package-private */
        public void b(Throwable th2) {
            DisposableHelper.dispose(this.upstream);
            g.c(this.downstream, th2, this, this.error);
        }

        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this.otherObserver);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        public void onComplete() {
            DisposableHelper.dispose(this.otherObserver);
            g.a(this.downstream, this, this.error);
        }

        public void onError(Throwable th2) {
            DisposableHelper.dispose(this.otherObserver);
            g.c(this.downstream, th2, this, this.error);
        }

        public void onNext(T t10) {
            g.e(this.downstream, t10, this, this.error);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this.upstream, bVar);
        }
    }

    public ObservableTakeUntil(e0<T> e0Var, e0<? extends U> e0Var2) {
        super(e0Var);
        this.f89429b = e0Var2;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(g0Var);
        g0Var.onSubscribe(takeUntilMainObserver);
        this.f89429b.subscribe(takeUntilMainObserver.otherObserver);
        this.f89489a.subscribe(takeUntilMainObserver);
    }
}
