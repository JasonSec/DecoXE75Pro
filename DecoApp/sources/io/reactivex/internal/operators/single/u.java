package io.reactivex.internal.operators.single;

import io.reactivex.i0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.a;
import io.reactivex.l0;
import io.reactivex.n0;
import io.reactivex.o0;

public final class u<T, R> extends i0<R> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90139a;

    /* renamed from: b  reason: collision with root package name */
    final n0<? extends R, ? super T> f90140b;

    public u(o0<T> o0Var, n0<? extends R, ? super T> n0Var) {
        this.f90139a = o0Var;
        this.f90140b = n0Var;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super R> l0Var) {
        try {
            this.f90139a.a((l0) a.g(this.f90140b.a(l0Var), "The onLift returned a null SingleObserver"));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (l0<?>) l0Var);
        }
    }
}
