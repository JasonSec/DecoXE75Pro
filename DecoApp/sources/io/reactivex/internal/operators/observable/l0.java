package io.reactivex.internal.operators.observable;

import io.reactivex.g0;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.z;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class l0<T> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final Future<? extends T> f89644a;

    /* renamed from: b  reason: collision with root package name */
    final long f89645b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f89646c;

    public l0(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        this.f89644a = future;
        this.f89645b = j10;
        this.f89646c = timeUnit;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(g0Var);
        g0Var.onSubscribe(deferredScalarDisposable);
        if (!deferredScalarDisposable.isDisposed()) {
            try {
                TimeUnit timeUnit = this.f89646c;
                deferredScalarDisposable.complete(a.g(timeUnit != null ? this.f89644a.get(this.f89645b, timeUnit) : this.f89644a.get(), "Future returned null"));
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                if (!deferredScalarDisposable.isDisposed()) {
                    g0Var.onError(th2);
                }
            }
        }
    }
}
