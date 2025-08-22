package io.reactivex.internal.operators.single;

import io.reactivex.i0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.a;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.Callable;

public final class c<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final Callable<? extends o0<? extends T>> f90067a;

    public c(Callable<? extends o0<? extends T>> callable) {
        this.f90067a = callable;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        try {
            ((o0) a.g(this.f90067a.call(), "The singleSupplier returned a null SingleSource")).a(l0Var);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (l0<?>) l0Var);
        }
    }
}
