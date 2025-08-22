package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.disposables.c;
import java.util.concurrent.Callable;

public final class j extends a {

    /* renamed from: a  reason: collision with root package name */
    final Callable<?> f88127a;

    public j(Callable<?> callable) {
        this.f88127a = callable;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        b b10 = c.b();
        dVar.onSubscribe(b10);
        try {
            this.f88127a.call();
            if (!b10.isDisposed()) {
                dVar.onComplete();
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            if (!b10.isDisposed()) {
                dVar.onError(th2);
            } else {
                io.reactivex.plugins.a.Y(th2);
            }
        }
    }
}
