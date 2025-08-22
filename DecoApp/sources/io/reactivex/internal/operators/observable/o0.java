package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.z;

public final class o0<T> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89706a;

    public o0(e0<T> e0Var) {
        this.f89706a = e0Var;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f89706a.subscribe(g0Var);
    }
}
