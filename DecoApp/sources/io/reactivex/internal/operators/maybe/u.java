package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;
import io.reactivex.q;
import io.reactivex.t;
import pl.i;

public final class u<T> extends q<T> implements i<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f89079a;

    static final class a<T> implements l0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89080a;

        /* renamed from: b  reason: collision with root package name */
        b f89081b;

        a(t<? super T> tVar) {
            this.f89080a = tVar;
        }

        public void dispose() {
            this.f89081b.dispose();
            this.f89081b = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89081b.isDisposed();
        }

        public void onError(Throwable th2) {
            this.f89081b = DisposableHelper.DISPOSED;
            this.f89080a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89081b, bVar)) {
                this.f89081b = bVar;
                this.f89080a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f89081b = DisposableHelper.DISPOSED;
            this.f89080a.onSuccess(t10);
        }
    }

    public u(o0<T> o0Var) {
        this.f89079a = o0Var;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f89079a.a(new a(tVar));
    }

    public o0<T> source() {
        return this.f89079a;
    }
}
