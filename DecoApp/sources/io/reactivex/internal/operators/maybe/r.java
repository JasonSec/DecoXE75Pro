package io.reactivex.internal.operators.maybe;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.q;
import io.reactivex.t;
import pl.e;

public final class r<T> extends q<T> implements e {

    /* renamed from: a  reason: collision with root package name */
    final g f89072a;

    static final class a<T> implements d, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89073a;

        /* renamed from: b  reason: collision with root package name */
        b f89074b;

        a(t<? super T> tVar) {
            this.f89073a = tVar;
        }

        public void dispose() {
            this.f89074b.dispose();
            this.f89074b = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89074b.isDisposed();
        }

        public void onComplete() {
            this.f89074b = DisposableHelper.DISPOSED;
            this.f89073a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89074b = DisposableHelper.DISPOSED;
            this.f89073a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89074b, bVar)) {
                this.f89074b = bVar;
                this.f89073a.onSubscribe(this);
            }
        }
    }

    public r(g gVar) {
        this.f89072a = gVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f89072a.e(new a(tVar));
    }

    public g source() {
        return this.f89072a;
    }
}
