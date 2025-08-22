package io.reactivex.internal.operators.single;

import io.reactivex.disposables.c;
import io.reactivex.i0;
import io.reactivex.l0;

public final class t<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final T f90138a;

    public t(T t10) {
        this.f90138a = t10;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        l0Var.onSubscribe(c.a());
        l0Var.onSuccess(this.f90138a);
    }
}
