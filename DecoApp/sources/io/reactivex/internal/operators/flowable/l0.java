package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.ScalarSubscription;
import io.reactivex.j;
import org.reactivestreams.p;
import pl.m;

public final class l0<T> extends j<T> implements m<T> {

    /* renamed from: b  reason: collision with root package name */
    private final T f88756b;

    public l0(T t10) {
        this.f88756b = t10;
    }

    public T call() {
        return this.f88756b;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        pVar.onSubscribe(new ScalarSubscription(pVar, this.f88756b));
    }
}
