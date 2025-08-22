package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;

public final class p<T> extends a<T, Long> {

    static final class a implements g0<Object>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super Long> f89712a;

        /* renamed from: b  reason: collision with root package name */
        b f89713b;

        /* renamed from: c  reason: collision with root package name */
        long f89714c;

        a(g0<? super Long> g0Var) {
            this.f89712a = g0Var;
        }

        public void dispose() {
            this.f89713b.dispose();
        }

        public boolean isDisposed() {
            return this.f89713b.isDisposed();
        }

        public void onComplete() {
            this.f89712a.onNext(Long.valueOf(this.f89714c));
            this.f89712a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89712a.onError(th2);
        }

        public void onNext(Object obj) {
            this.f89714c++;
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89713b, bVar)) {
                this.f89713b = bVar;
                this.f89712a.onSubscribe(this);
            }
        }
    }

    public p(e0<T> e0Var) {
        super(e0Var);
    }

    public void subscribeActual(g0<? super Long> g0Var) {
        this.f89489a.subscribe(new a(g0Var));
    }
}
