package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSubscribeOn<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final h0 f89415b;

    static final class SubscribeOnObserver<T> extends AtomicReference<b> implements g0<T>, b {
        private static final long serialVersionUID = 8094547886072529208L;
        final g0<? super T> downstream;
        final AtomicReference<b> upstream = new AtomicReference<>();

        SubscribeOnObserver(g0<? super T> g0Var) {
            this.downstream = g0Var;
        }

        /* access modifiers changed from: package-private */
        public void a(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            this.downstream.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this.upstream, bVar);
        }
    }

    final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final SubscribeOnObserver<T> f89416a;

        a(SubscribeOnObserver<T> subscribeOnObserver) {
            this.f89416a = subscribeOnObserver;
        }

        public void run() {
            ObservableSubscribeOn.this.f89489a.subscribe(this.f89416a);
        }
    }

    public ObservableSubscribeOn(e0<T> e0Var, h0 h0Var) {
        super(e0Var);
        this.f89415b = h0Var;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(g0Var);
        g0Var.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.a(this.f89415b.scheduleDirect(new a(subscribeOnObserver)));
    }
}
