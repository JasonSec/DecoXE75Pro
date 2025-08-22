package io.reactivex.internal.operators.mixed;

import io.reactivex.annotations.Experimental;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.t;
import io.reactivex.y;

@Experimental
public final class a<T> implements l0<T>, t<T>, d, b {

    /* renamed from: a  reason: collision with root package name */
    final l0<? super y<T>> f89178a;

    /* renamed from: b  reason: collision with root package name */
    b f89179b;

    public a(l0<? super y<T>> l0Var) {
        this.f89178a = l0Var;
    }

    public void dispose() {
        this.f89179b.dispose();
    }

    public boolean isDisposed() {
        return this.f89179b.isDisposed();
    }

    public void onComplete() {
        this.f89178a.onSuccess(y.a());
    }

    public void onError(Throwable th2) {
        this.f89178a.onSuccess(y.b(th2));
    }

    public void onSubscribe(b bVar) {
        if (DisposableHelper.validate(this.f89179b, bVar)) {
            this.f89179b = bVar;
            this.f89178a.onSubscribe(this);
        }
    }

    public void onSuccess(T t10) {
        this.f89178a.onSuccess(y.c(t10));
    }
}
