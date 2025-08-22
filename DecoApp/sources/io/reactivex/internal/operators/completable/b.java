package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.g;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

public final class b extends a {

    /* renamed from: a  reason: collision with root package name */
    final Callable<? extends g> f88109a;

    public b(Callable<? extends g> callable) {
        this.f88109a = callable;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        try {
            ((g) io.reactivex.internal.functions.a.g(this.f88109a.call(), "The completableSupplier returned a null CompletableSource")).e(dVar);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, dVar);
        }
    }
}
