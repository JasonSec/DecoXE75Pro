package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.disposables.c;
import io.reactivex.exceptions.a;
import io.reactivex.q;
import java.util.concurrent.Callable;

public final class t<T> extends q<T> implements Callable<T> {

    /* renamed from: a  reason: collision with root package name */
    final Runnable f89078a;

    public t(Runnable runnable) {
        this.f89078a = runnable;
    }

    public T call() throws Exception {
        this.f89078a.run();
        return null;
    }

    /* access modifiers changed from: protected */
    public void s1(io.reactivex.t<? super T> tVar) {
        b b10 = c.b();
        tVar.onSubscribe(b10);
        if (!b10.isDisposed()) {
            try {
                this.f89078a.run();
                if (!b10.isDisposed()) {
                    tVar.onComplete();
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
