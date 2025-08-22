package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;
import io.reactivex.w;

public final class f<T> extends a<T, T> {

    static final class a<T> implements t<T>, b {

        /* renamed from: a  reason: collision with root package name */
        t<? super T> f89011a;

        /* renamed from: b  reason: collision with root package name */
        b f89012b;

        a(t<? super T> tVar) {
            this.f89011a = tVar;
        }

        public void dispose() {
            this.f89011a = null;
            this.f89012b.dispose();
            this.f89012b = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89012b.isDisposed();
        }

        public void onComplete() {
            this.f89012b = DisposableHelper.DISPOSED;
            t<? super T> tVar = this.f89011a;
            if (tVar != null) {
                this.f89011a = null;
                tVar.onComplete();
            }
        }

        public void onError(Throwable th2) {
            this.f89012b = DisposableHelper.DISPOSED;
            t<? super T> tVar = this.f89011a;
            if (tVar != null) {
                this.f89011a = null;
                tVar.onError(th2);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89012b, bVar)) {
                this.f89012b = bVar;
                this.f89011a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f89012b = DisposableHelper.DISPOSED;
            t<? super T> tVar = this.f89011a;
            if (tVar != null) {
                this.f89011a = null;
                tVar.onSuccess(t10);
            }
        }
    }

    public f(w<T> wVar) {
        super(wVar);
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88987a.a(new a(tVar));
    }
}
