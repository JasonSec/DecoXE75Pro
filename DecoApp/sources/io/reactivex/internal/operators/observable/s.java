package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.a;
import io.reactivex.z;
import java.util.concurrent.Callable;

public final class s<T> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final Callable<? extends e0<? extends T>> f89758a;

    public s(Callable<? extends e0<? extends T>> callable) {
        this.f89758a = callable;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        try {
            ((e0) a.g(this.f89758a.call(), "null ObservableSource supplied")).subscribe(g0Var);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (g0<?>) g0Var);
        }
    }
}
