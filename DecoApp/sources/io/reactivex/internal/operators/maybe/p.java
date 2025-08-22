package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.disposables.c;
import io.reactivex.q;
import io.reactivex.t;
import java.util.concurrent.Callable;
import ol.a;

public final class p<T> extends q<T> implements Callable<T> {

    /* renamed from: a  reason: collision with root package name */
    final a f89070a;

    public p(a aVar) {
        this.f89070a = aVar;
    }

    public T call() throws Exception {
        this.f89070a.run();
        return null;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        b b10 = c.b();
        tVar.onSubscribe(b10);
        if (!b10.isDisposed()) {
            try {
                this.f89070a.run();
                if (!b10.isDisposed()) {
                    tVar.onComplete();
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                if (!b10.isDisposed()) {
                    tVar.onError(th2);
                } else {
                    io.reactivex.plugins.a.Y(th2);
                }
            }
        }
    }
}
