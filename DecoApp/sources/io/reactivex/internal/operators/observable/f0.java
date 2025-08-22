package io.reactivex.internal.operators.observable;

import io.reactivex.g0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.z;
import pl.m;

public final class f0 extends z<Object> implements m<Object> {

    /* renamed from: a  reason: collision with root package name */
    public static final z<Object> f89579a = new f0();

    private f0() {
    }

    public Object call() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super Object> g0Var) {
        EmptyDisposable.complete((g0<?>) g0Var);
    }
}
