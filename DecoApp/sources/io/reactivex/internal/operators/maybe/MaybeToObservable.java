package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.t;
import io.reactivex.w;
import io.reactivex.z;
import pl.f;

public final class MaybeToObservable<T> extends z<T> implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    final w<T> f88978a;

    static final class MaybeToObservableObserver<T> extends DeferredScalarDisposable<T> implements t<T> {
        private static final long serialVersionUID = 7603343402964826922L;
        b upstream;

        MaybeToObservableObserver(g0<? super T> g0Var) {
            super(g0Var);
        }

        public void dispose() {
            super.dispose();
            this.upstream.dispose();
        }

        public void onComplete() {
            complete();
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

    public MaybeToObservable(w<T> wVar) {
        this.f88978a = wVar;
    }

    public static <T> t<T> f(g0<? super T> g0Var) {
        return new MaybeToObservableObserver(g0Var);
    }

    public w<T> source() {
        return this.f88978a;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f88978a.a(f(g0Var));
    }
}
