package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.disposables.c;
import io.reactivex.i0;
import io.reactivex.internal.functions.a;
import io.reactivex.l0;
import java.util.concurrent.Callable;

public final class p<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final Callable<? extends T> f90127a;

    public p(Callable<? extends T> callable) {
        this.f90127a = callable;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        b b10 = c.b();
        l0Var.onSubscribe(b10);
        if (!b10.isDisposed()) {
            try {
                Object g10 = a.g(this.f90127a.call(), "The callable returned a null value");
                if (!b10.isDisposed()) {
                    l0Var.onSuccess(g10);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                if (!b10.isDisposed()) {
                    l0Var.onError(th2);
                } else {
                    io.reactivex.plugins.a.Y(th2);
                }
            }
        }
    }
}
