package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.operators.observable.f1;
import io.reactivex.l0;
import java.util.concurrent.Callable;
import ol.c;

public final class g1<T, R> extends i0<R> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89593a;

    /* renamed from: b  reason: collision with root package name */
    final Callable<R> f89594b;

    /* renamed from: c  reason: collision with root package name */
    final c<R, ? super T, R> f89595c;

    public g1(e0<T> e0Var, Callable<R> callable, c<R, ? super T, R> cVar) {
        this.f89593a = e0Var;
        this.f89594b = callable;
        this.f89595c = cVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super R> l0Var) {
        try {
            this.f89593a.subscribe(new f1.a(l0Var, this.f89595c, a.g(this.f89594b.call(), "The seedSupplier returned a null value")));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (l0<?>) l0Var);
        }
    }
}
