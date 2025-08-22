package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.c;
import io.reactivex.internal.functions.a;
import io.reactivex.q;
import io.reactivex.t;
import java.util.concurrent.Callable;

public final class l<T> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    final Callable<? extends Throwable> f89052a;

    public l(Callable<? extends Throwable> callable) {
        this.f89052a = callable;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        tVar.onSubscribe(c.a());
        try {
            th = (Throwable) a.g(this.f89052a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            io.reactivex.exceptions.a.b(th);
        }
        tVar.onError(th);
    }
}
