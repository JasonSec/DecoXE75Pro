package io.reactivex.internal.operators.completable;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.l0;
import io.reactivex.o0;

public final class n<T> extends io.reactivex.a {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f88134a;

    static final class a<T> implements l0<T> {

        /* renamed from: a  reason: collision with root package name */
        final d f88135a;

        a(d dVar) {
            this.f88135a = dVar;
        }

        public void onError(Throwable th2) {
            this.f88135a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            this.f88135a.onSubscribe(bVar);
        }

        public void onSuccess(T t10) {
            this.f88135a.onComplete();
        }
    }

    public n(o0<T> o0Var) {
        this.f88134a = o0Var;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        this.f88134a.a(new a(dVar));
    }
}
