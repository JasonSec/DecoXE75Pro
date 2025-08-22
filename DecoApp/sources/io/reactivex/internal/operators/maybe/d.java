package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.t;
import io.reactivex.w;
import pl.f;

public final class d<T> extends i0<Long> implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    final w<T> f89005a;

    static final class a implements t<Object>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super Long> f89006a;

        /* renamed from: b  reason: collision with root package name */
        b f89007b;

        a(l0<? super Long> l0Var) {
            this.f89006a = l0Var;
        }

        public void dispose() {
            this.f89007b.dispose();
            this.f89007b = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89007b.isDisposed();
        }

        public void onComplete() {
            this.f89007b = DisposableHelper.DISPOSED;
            this.f89006a.onSuccess(0L);
        }

        public void onError(Throwable th2) {
            this.f89007b = DisposableHelper.DISPOSED;
            this.f89006a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89007b, bVar)) {
                this.f89007b = bVar;
                this.f89006a.onSubscribe(this);
            }
        }

        public void onSuccess(Object obj) {
            this.f89007b = DisposableHelper.DISPOSED;
            this.f89006a.onSuccess(1L);
        }
    }

    public d(w<T> wVar) {
        this.f89005a = wVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super Long> l0Var) {
        this.f89005a.a(new a(l0Var));
    }

    public w<T> source() {
        return this.f89005a;
    }
}
