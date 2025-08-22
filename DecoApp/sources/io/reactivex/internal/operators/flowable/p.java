package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.functions.a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.j;
import java.util.concurrent.Callable;
import org.reactivestreams.o;

public final class p<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final Callable<? extends o<? extends T>> f88788b;

    public p(Callable<? extends o<? extends T>> callable) {
        this.f88788b = callable;
    }

    public void l6(org.reactivestreams.p<? super T> pVar) {
        try {
            ((o) a.g(this.f88788b.call(), "The publisher supplied is null")).subscribe(pVar);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptySubscription.error(th2, pVar);
        }
    }
}
