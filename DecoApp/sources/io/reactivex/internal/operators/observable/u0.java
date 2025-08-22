package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.q;
import io.reactivex.t;

public final class u0<T> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89795a;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89796a;

        /* renamed from: b  reason: collision with root package name */
        b f89797b;

        /* renamed from: c  reason: collision with root package name */
        T f89798c;

        a(t<? super T> tVar) {
            this.f89796a = tVar;
        }

        public void dispose() {
            this.f89797b.dispose();
            this.f89797b = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89797b == DisposableHelper.DISPOSED;
        }

        public void onComplete() {
            this.f89797b = DisposableHelper.DISPOSED;
            T t10 = this.f89798c;
            if (t10 != null) {
                this.f89798c = null;
                this.f89796a.onSuccess(t10);
                return;
            }
            this.f89796a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89797b = DisposableHelper.DISPOSED;
            this.f89798c = null;
            this.f89796a.onError(th2);
        }

        public void onNext(T t10) {
            this.f89798c = t10;
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89797b, bVar)) {
                this.f89797b = bVar;
                this.f89796a.onSubscribe(this);
            }
        }
    }

    public u0(e0<T> e0Var) {
        this.f89795a = e0Var;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f89795a.subscribe(new a(tVar));
    }
}
