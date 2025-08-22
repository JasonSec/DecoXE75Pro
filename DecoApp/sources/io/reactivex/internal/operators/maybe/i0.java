package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.t;
import io.reactivex.w;
import java.util.NoSuchElementException;
import pl.f;

public final class i0<T> extends io.reactivex.i0<T> implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    final w<T> f89042a;

    /* renamed from: b  reason: collision with root package name */
    final T f89043b;

    static final class a<T> implements t<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super T> f89044a;

        /* renamed from: b  reason: collision with root package name */
        final T f89045b;

        /* renamed from: c  reason: collision with root package name */
        b f89046c;

        a(l0<? super T> l0Var, T t10) {
            this.f89044a = l0Var;
            this.f89045b = t10;
        }

        public void dispose() {
            this.f89046c.dispose();
            this.f89046c = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89046c.isDisposed();
        }

        public void onComplete() {
            this.f89046c = DisposableHelper.DISPOSED;
            T t10 = this.f89045b;
            if (t10 != null) {
                this.f89044a.onSuccess(t10);
            } else {
                this.f89044a.onError(new NoSuchElementException("The MaybeSource is empty"));
            }
        }

        public void onError(Throwable th2) {
            this.f89046c = DisposableHelper.DISPOSED;
            this.f89044a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89046c, bVar)) {
                this.f89046c = bVar;
                this.f89044a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f89046c = DisposableHelper.DISPOSED;
            this.f89044a.onSuccess(t10);
        }
    }

    public i0(w<T> wVar, T t10) {
        this.f89042a = wVar;
        this.f89043b = t10;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f89042a.a(new a(l0Var, this.f89043b));
    }

    public w<T> source() {
        return this.f89042a;
    }
}
