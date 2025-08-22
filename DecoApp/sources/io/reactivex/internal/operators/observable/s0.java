package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.z;
import pl.d;

public final class s0<T> extends io.reactivex.a implements d<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89759a;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final io.reactivex.d f89760a;

        /* renamed from: b  reason: collision with root package name */
        b f89761b;

        a(io.reactivex.d dVar) {
            this.f89760a = dVar;
        }

        public void dispose() {
            this.f89761b.dispose();
        }

        public boolean isDisposed() {
            return this.f89761b.isDisposed();
        }

        public void onComplete() {
            this.f89760a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89760a.onError(th2);
        }

        public void onNext(T t10) {
        }

        public void onSubscribe(b bVar) {
            this.f89761b = bVar;
            this.f89760a.onSubscribe(this);
        }
    }

    public s0(e0<T> e0Var) {
        this.f89759a = e0Var;
    }

    public void M0(io.reactivex.d dVar) {
        this.f89759a.subscribe(new a(dVar));
    }

    public z<T> b() {
        return io.reactivex.plugins.a.R(new r0(this.f89759a));
    }
}
