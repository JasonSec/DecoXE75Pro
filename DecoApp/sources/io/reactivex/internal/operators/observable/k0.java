package io.reactivex.internal.operators.observable;

import io.reactivex.g0;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.z;
import java.util.concurrent.Callable;

public final class k0<T> extends z<T> implements Callable<T> {

    /* renamed from: a  reason: collision with root package name */
    final Callable<? extends T> f89635a;

    public k0(Callable<? extends T> callable) {
        this.f89635a = callable;
    }

    public T call() throws Exception {
        return a.g(this.f89635a.call(), "The callable returned a null value");
    }

    public void subscribeActual(g0<? super T> g0Var) {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(g0Var);
        g0Var.onSubscribe(deferredScalarDisposable);
        if (!deferredScalarDisposable.isDisposed()) {
            try {
                deferredScalarDisposable.complete(a.g(this.f89635a.call(), "Callable returned null"));
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                if (!deferredScalarDisposable.isDisposed()) {
                    g0Var.onError(th2);
                } else {
                    io.reactivex.plugins.a.Y(th2);
                }
            }
        }
    }
}
