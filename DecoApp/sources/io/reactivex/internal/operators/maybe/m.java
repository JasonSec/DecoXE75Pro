package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;
import io.reactivex.w;
import ol.r;

public final class m<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final r<? super T> f89053b;

    static final class a<T> implements t<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89054a;

        /* renamed from: b  reason: collision with root package name */
        final r<? super T> f89055b;

        /* renamed from: c  reason: collision with root package name */
        b f89056c;

        a(t<? super T> tVar, r<? super T> rVar) {
            this.f89054a = tVar;
            this.f89055b = rVar;
        }

        public void dispose() {
            b bVar = this.f89056c;
            this.f89056c = DisposableHelper.DISPOSED;
            bVar.dispose();
        }

        public boolean isDisposed() {
            return this.f89056c.isDisposed();
        }

        public void onComplete() {
            this.f89054a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89054a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89056c, bVar)) {
                this.f89056c = bVar;
                this.f89054a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            try {
                if (this.f89055b.test(t10)) {
                    this.f89054a.onSuccess(t10);
                } else {
                    this.f89054a.onComplete();
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f89054a.onError(th2);
            }
        }
    }

    public m(w<T> wVar, r<? super T> rVar) {
        super(wVar);
        this.f89053b = rVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88987a.a(new a(tVar, this.f89053b));
    }
}
