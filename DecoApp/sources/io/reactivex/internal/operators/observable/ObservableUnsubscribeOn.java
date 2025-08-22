package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ObservableUnsubscribeOn<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final h0 f89451b;

    static final class UnsubscribeObserver<T> extends AtomicBoolean implements g0<T>, b {
        private static final long serialVersionUID = 1015244841293359600L;
        final g0<? super T> downstream;
        final h0 scheduler;
        b upstream;

        final class a implements Runnable {
            a() {
            }

            public void run() {
                UnsubscribeObserver.this.upstream.dispose();
            }
        }

        UnsubscribeObserver(g0<? super T> g0Var, h0 h0Var) {
            this.downstream = g0Var;
            this.scheduler = h0Var;
        }

        public void dispose() {
            if (compareAndSet(false, true)) {
                this.scheduler.scheduleDirect(new a());
            }
        }

        public boolean isDisposed() {
            return get();
        }

        public void onComplete() {
            if (!get()) {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (get()) {
                io.reactivex.plugins.a.Y(th2);
            } else {
                this.downstream.onError(th2);
            }
        }

        public void onNext(T t10) {
            if (!get()) {
                this.downstream.onNext(t10);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableUnsubscribeOn(e0<T> e0Var, h0 h0Var) {
        super(e0Var);
        this.f89451b = h0Var;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new UnsubscribeObserver(g0Var, this.f89451b));
    }
}
