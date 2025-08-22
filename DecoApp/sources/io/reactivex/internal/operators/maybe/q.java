package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.disposables.c;
import io.reactivex.exceptions.a;
import io.reactivex.t;
import java.util.concurrent.Callable;

public final class q<T> extends io.reactivex.q<T> implements Callable<T> {

    /* renamed from: a  reason: collision with root package name */
    final Callable<? extends T> f89071a;

    public q(Callable<? extends T> callable) {
        this.f89071a = callable;
    }

    public T call() throws Exception {
        return this.f89071a.call();
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        b b10 = c.b();
        tVar.onSubscribe(b10);
        if (!b10.isDisposed()) {
            try {
                Object call = this.f89071a.call();
                if (b10.isDisposed()) {
                    return;
                }
                if (call == null) {
                    tVar.onComplete();
                } else {
                    tVar.onSuccess(call);
                }
            } catch (Throwable th2) {
                a.b(th2);
                if (!b10.isDisposed()) {
                    tVar.onError(th2);
                } else {
                    io.reactivex.plugins.a.Y(th2);
                }
            }
        }
    }
}
