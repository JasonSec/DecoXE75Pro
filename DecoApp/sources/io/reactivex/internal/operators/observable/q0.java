package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;

public final class q0<T> extends a<T, T> {

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89734a;

        /* renamed from: b  reason: collision with root package name */
        b f89735b;

        a(g0<? super T> g0Var) {
            this.f89734a = g0Var;
        }

        public void dispose() {
            this.f89735b.dispose();
        }

        public boolean isDisposed() {
            return this.f89735b.isDisposed();
        }

        public void onComplete() {
            this.f89734a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89734a.onError(th2);
        }

        public void onNext(T t10) {
            this.f89734a.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89735b, bVar)) {
                this.f89735b = bVar;
                this.f89734a.onSubscribe(this);
            }
        }
    }

    public q0(e0<T> e0Var) {
        super(e0Var);
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var));
    }
}
