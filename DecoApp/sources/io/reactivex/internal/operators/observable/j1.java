package io.reactivex.internal.operators.observable;

import io.reactivex.g0;
import io.reactivex.observers.l;
import io.reactivex.z;

public final class j1<T> extends a<T, T> {
    public j1(z<T> zVar) {
        super(zVar);
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new l(g0Var));
    }
}
