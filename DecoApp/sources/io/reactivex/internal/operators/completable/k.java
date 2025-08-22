package io.reactivex.internal.operators.completable;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;

public final class k<T> extends io.reactivex.a {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f88128a;

    static final class a<T> implements g0<T> {

        /* renamed from: a  reason: collision with root package name */
        final d f88129a;

        a(d dVar) {
            this.f88129a = dVar;
        }

        public void onComplete() {
            this.f88129a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88129a.onError(th2);
        }

        public void onNext(T t10) {
        }

        public void onSubscribe(b bVar) {
            this.f88129a.onSubscribe(bVar);
        }
    }

    public k(e0<T> e0Var) {
        this.f88128a = e0Var;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        this.f88128a.subscribe(new a(dVar));
    }
}
