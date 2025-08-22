package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.functions.a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.j;
import java.util.concurrent.Callable;
import org.reactivestreams.p;

public final class e0<T> extends j<T> implements Callable<T> {

    /* renamed from: b  reason: collision with root package name */
    final Callable<? extends T> f88605b;

    public e0(Callable<? extends T> callable) {
        this.f88605b = callable;
    }

    public T call() throws Exception {
        return a.g(this.f88605b.call(), "The callable returned a null value");
    }

    public void l6(p<? super T> pVar) {
        DeferredScalarSubscription deferredScalarSubscription = new DeferredScalarSubscription(pVar);
        pVar.onSubscribe(deferredScalarSubscription);
        try {
            deferredScalarSubscription.complete(a.g(this.f88605b.call(), "The callable returned a null value"));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            if (deferredScalarSubscription.isCancelled()) {
                io.reactivex.plugins.a.Y(th2);
            } else {
                pVar.onError(th2);
            }
        }
    }
}
