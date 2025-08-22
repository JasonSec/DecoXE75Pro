package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.a;
import io.reactivex.z;
import java.util.concurrent.Callable;

public final class g0<T> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final Callable<? extends Throwable> f89592a;

    public g0(Callable<? extends Throwable> callable) {
        this.f89592a = callable;
    }

    public void subscribeActual(io.reactivex.g0<? super T> g0Var) {
        try {
            th = (Throwable) a.g(this.f89592a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            io.reactivex.exceptions.a.b(th);
        }
        EmptyDisposable.error(th, (io.reactivex.g0<?>) g0Var);
    }
}
