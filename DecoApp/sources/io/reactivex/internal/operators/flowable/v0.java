package io.reactivex.internal.operators.flowable;

import io.reactivex.i0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.operators.flowable.u0;
import io.reactivex.l0;
import java.util.concurrent.Callable;
import ol.c;
import org.reactivestreams.o;

public final class v0<T, R> extends i0<R> {

    /* renamed from: a  reason: collision with root package name */
    final o<T> f88848a;

    /* renamed from: b  reason: collision with root package name */
    final Callable<R> f88849b;

    /* renamed from: c  reason: collision with root package name */
    final c<R, ? super T, R> f88850c;

    public v0(o<T> oVar, Callable<R> callable, c<R, ? super T, R> cVar) {
        this.f88848a = oVar;
        this.f88849b = callable;
        this.f88850c = cVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super R> l0Var) {
        try {
            this.f88848a.subscribe(new u0.a(l0Var, this.f88850c, a.g(this.f88849b.call(), "The seedSupplier returned a null value")));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (l0<?>) l0Var);
        }
    }
}
