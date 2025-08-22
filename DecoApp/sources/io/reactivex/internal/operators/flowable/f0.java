package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.j;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.p;

public final class f0<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final Future<? extends T> f88614b;

    /* renamed from: c  reason: collision with root package name */
    final long f88615c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f88616d;

    public f0(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        this.f88614b = future;
        this.f88615c = j10;
        this.f88616d = timeUnit;
    }

    public void l6(p<? super T> pVar) {
        DeferredScalarSubscription deferredScalarSubscription = new DeferredScalarSubscription(pVar);
        pVar.onSubscribe(deferredScalarSubscription);
        try {
            TimeUnit timeUnit = this.f88616d;
            Object obj = timeUnit != null ? this.f88614b.get(this.f88615c, timeUnit) : this.f88614b.get();
            if (obj == null) {
                pVar.onError(new NullPointerException("The future returned null"));
            } else {
                deferredScalarSubscription.complete(obj);
            }
        } catch (Throwable th2) {
            a.b(th2);
            if (!deferredScalarSubscription.isCancelled()) {
                pVar.onError(th2);
            }
        }
    }
}
