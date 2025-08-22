package io.reactivex.internal.operators.single;

import io.reactivex.i0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.a;
import io.reactivex.l0;
import java.util.concurrent.Callable;

public final class o<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final Callable<? extends Throwable> f90126a;

    public o(Callable<? extends Throwable> callable) {
        this.f90126a = callable;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        try {
            th = (Throwable) a.g(this.f90126a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            io.reactivex.exceptions.a.b(th);
        }
        EmptyDisposable.error(th, (l0<?>) l0Var);
    }
}
