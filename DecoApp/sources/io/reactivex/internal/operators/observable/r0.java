package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;

public final class r0<T> extends a<T, T> {

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89753a;

        /* renamed from: b  reason: collision with root package name */
        b f89754b;

        a(g0<? super T> g0Var) {
            this.f89753a = g0Var;
        }

        public void dispose() {
            this.f89754b.dispose();
        }

        public boolean isDisposed() {
            return this.f89754b.isDisposed();
        }

        public void onComplete() {
            this.f89753a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89753a.onError(th2);
        }

        public void onNext(T t10) {
        }

        public void onSubscribe(b bVar) {
            this.f89754b = bVar;
            this.f89753a.onSubscribe(this);
        }
    }

    public r0(e0<T> e0Var) {
        super(e0Var);
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var));
    }
}
