package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.y;

public final class z0<T> extends a<T, y<T>> {

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super y<T>> f89876a;

        /* renamed from: b  reason: collision with root package name */
        b f89877b;

        a(g0<? super y<T>> g0Var) {
            this.f89876a = g0Var;
        }

        public void dispose() {
            this.f89877b.dispose();
        }

        public boolean isDisposed() {
            return this.f89877b.isDisposed();
        }

        public void onComplete() {
            this.f89876a.onNext(y.a());
            this.f89876a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89876a.onNext(y.b(th2));
            this.f89876a.onComplete();
        }

        public void onNext(T t10) {
            this.f89876a.onNext(y.c(t10));
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89877b, bVar)) {
                this.f89877b = bVar;
                this.f89876a.onSubscribe(this);
            }
        }
    }

    public z0(e0<T> e0Var) {
        super(e0Var);
    }

    public void subscribeActual(g0<? super y<T>> g0Var) {
        this.f89489a.subscribe(new a(g0Var));
    }
}
