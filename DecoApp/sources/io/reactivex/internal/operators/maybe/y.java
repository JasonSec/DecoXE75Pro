package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;
import io.reactivex.w;

public final class y<T> extends a<T, Boolean> {

    static final class a<T> implements t<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super Boolean> f89089a;

        /* renamed from: b  reason: collision with root package name */
        b f89090b;

        a(t<? super Boolean> tVar) {
            this.f89089a = tVar;
        }

        public void dispose() {
            this.f89090b.dispose();
        }

        public boolean isDisposed() {
            return this.f89090b.isDisposed();
        }

        public void onComplete() {
            this.f89089a.onSuccess(Boolean.TRUE);
        }

        public void onError(Throwable th2) {
            this.f89089a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89090b, bVar)) {
                this.f89090b = bVar;
                this.f89089a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f89089a.onSuccess(Boolean.FALSE);
        }
    }

    public y(w<T> wVar) {
        super(wVar);
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super Boolean> tVar) {
        this.f88987a.a(new a(tVar));
    }
}
