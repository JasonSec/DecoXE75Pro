package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;

public final class w<T> extends a<T, T> {

    static final class a<T> implements t<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89084a;

        /* renamed from: b  reason: collision with root package name */
        b f89085b;

        a(t<? super T> tVar) {
            this.f89084a = tVar;
        }

        public void dispose() {
            this.f89085b.dispose();
            this.f89085b = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89085b.isDisposed();
        }

        public void onComplete() {
            this.f89085b = DisposableHelper.DISPOSED;
            this.f89084a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89085b = DisposableHelper.DISPOSED;
            this.f89084a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89085b, bVar)) {
                this.f89085b = bVar;
                this.f89084a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f89085b = DisposableHelper.DISPOSED;
            this.f89084a.onComplete();
        }
    }

    public w(io.reactivex.w<T> wVar) {
        super(wVar);
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88987a.a(new a(tVar));
    }
}
