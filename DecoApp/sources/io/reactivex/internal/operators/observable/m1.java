package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;

public final class m1<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final long f89673b;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89674a;

        /* renamed from: b  reason: collision with root package name */
        long f89675b;

        /* renamed from: c  reason: collision with root package name */
        b f89676c;

        a(g0<? super T> g0Var, long j10) {
            this.f89674a = g0Var;
            this.f89675b = j10;
        }

        public void dispose() {
            this.f89676c.dispose();
        }

        public boolean isDisposed() {
            return this.f89676c.isDisposed();
        }

        public void onComplete() {
            this.f89674a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89674a.onError(th2);
        }

        public void onNext(T t10) {
            long j10 = this.f89675b;
            if (j10 != 0) {
                this.f89675b = j10 - 1;
            } else {
                this.f89674a.onNext(t10);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89676c, bVar)) {
                this.f89676c = bVar;
                this.f89674a.onSubscribe(this);
            }
        }
    }

    public m1(e0<T> e0Var, long j10) {
        super(e0Var);
        this.f89673b = j10;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89673b));
    }
}
