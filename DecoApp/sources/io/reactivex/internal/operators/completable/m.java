package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.disposables.c;

public final class m extends a {

    /* renamed from: a  reason: collision with root package name */
    final Runnable f88133a;

    public m(Runnable runnable) {
        this.f88133a = runnable;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        b b10 = c.b();
        dVar.onSubscribe(b10);
        try {
            this.f88133a.run();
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
