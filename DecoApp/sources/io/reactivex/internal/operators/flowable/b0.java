package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.functions.a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.j;
import java.util.concurrent.Callable;
import org.reactivestreams.p;

public final class b0<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final Callable<? extends Throwable> f88561b;

    public b0(Callable<? extends Throwable> callable) {
        this.f88561b = callable;
    }

    public void l6(p<? super T> pVar) {
        try {
            th = (Throwable) a.g(this.f88561b.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            io.reactivex.exceptions.a.b(th);
        }
        EmptySubscription.error(th, pVar);
    }
}
