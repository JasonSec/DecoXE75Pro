package io.reactivex.internal.operators.observable;

import io.reactivex.g0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.z;

public final class a1 extends z<Object> {

    /* renamed from: a  reason: collision with root package name */
    public static final z<Object> f89501a = new a1();

    private a1() {
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super Object> g0Var) {
        g0Var.onSubscribe(EmptyDisposable.NEVER);
    }
}
