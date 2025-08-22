package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import java.util.NoSuchElementException;

public final class v0<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89811a;

    /* renamed from: b  reason: collision with root package name */
    final T f89812b;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super T> f89813a;

        /* renamed from: b  reason: collision with root package name */
        final T f89814b;

        /* renamed from: c  reason: collision with root package name */
        b f89815c;

        /* renamed from: d  reason: collision with root package name */
        T f89816d;

        a(l0<? super T> l0Var, T t10) {
            this.f89813a = l0Var;
            this.f89814b = t10;
        }

        public void dispose() {
            this.f89815c.dispose();
            this.f89815c = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89815c == DisposableHelper.DISPOSED;
        }

        public void onComplete() {
            this.f89815c = DisposableHelper.DISPOSED;
            T t10 = this.f89816d;
            if (t10 != null) {
                this.f89816d = null;
            } else {
                t10 = this.f89814b;
                if (t10 == null) {
                    this.f89813a.onError(new NoSuchElementException());
                    return;
                }
            }
            this.f89813a.onSuccess(t10);
        }

        public void onError(Throwable th2) {
            this.f89815c = DisposableHelper.DISPOSED;
            this.f89816d = null;
            this.f89813a.onError(th2);
        }

        public void onNext(T t10) {
            this.f89816d = t10;
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89815c, bVar)) {
                this.f89815c = bVar;
                this.f89813a.onSubscribe(this);
            }
        }
    }

    public v0(e0<T> e0Var, T t10) {
        this.f89811a = e0Var;
        this.f89812b = t10;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f89811a.subscribe(new a(l0Var, this.f89812b));
    }
}
