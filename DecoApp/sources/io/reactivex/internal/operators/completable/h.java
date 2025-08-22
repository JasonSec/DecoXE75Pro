package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

public final class h extends a {

    /* renamed from: a  reason: collision with root package name */
    final Callable<? extends Throwable> f88125a;

    public h(Callable<? extends Throwable> callable) {
        this.f88125a = callable;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        try {
            th = (Throwable) io.reactivex.internal.functions.a.g(this.f88125a.call(), "The error returned is null");
        } catch (Throwable th2) {
            th = th2;
            io.reactivex.exceptions.a.b(th);
        }
        EmptyDisposable.error(th, dVar);
    }
}
