package io.reactivex.internal.operators.observable;

import io.reactivex.g0;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import io.reactivex.z;
import pl.m;

public final class t0<T> extends z<T> implements m<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f89782a;

    public t0(T t10) {
        this.f89782a = t10;
    }

    public T call() {
        return this.f89782a;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        ObservableScalarXMap.ScalarDisposable scalarDisposable = new ObservableScalarXMap.ScalarDisposable(g0Var, this.f89782a);
        g0Var.onSubscribe(scalarDisposable);
        scalarDisposable.run();
    }
}
