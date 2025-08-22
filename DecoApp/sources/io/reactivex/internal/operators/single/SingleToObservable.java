package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.l0;
import io.reactivex.o0;
import io.reactivex.z;

public final class SingleToObservable<T> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<? extends T> f90046a;

    static final class SingleToObservableObserver<T> extends DeferredScalarDisposable<T> implements l0<T> {
        private static final long serialVersionUID = 3786543492451018833L;
        b upstream;

        SingleToObservableObserver(g0<? super T> g0Var) {
            super(g0Var);
        }

        public void dispose() {
            super.dispose();
            this.upstream.dispose();
        }

        public void onError(Throwable th2) {
            error(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            complete(t10);
        }
    }

    public SingleToObservable(o0<? extends T> o0Var) {
        this.f90046a = o0Var;
    }

    public static <T> l0<T> f(g0<? super T> g0Var) {
        return new SingleToObservableObserver(g0Var);
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f90046a.a(f(g0Var));
    }
}
