package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;
import io.reactivex.w;

public final class v<T> extends a<T, T> {

    static final class a<T> implements t<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89082a;

        /* renamed from: b  reason: collision with root package name */
        b f89083b;

        a(t<? super T> tVar) {
            this.f89082a = tVar;
        }

        public void dispose() {
            this.f89083b.dispose();
            this.f89083b = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89083b.isDisposed();
        }

        public void onComplete() {
            this.f89082a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89082a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89083b, bVar)) {
                this.f89083b = bVar;
                this.f89082a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f89082a.onSuccess(t10);
        }
    }

    public v(w<T> wVar) {
        super(wVar);
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88987a.a(new a(tVar));
    }
}
