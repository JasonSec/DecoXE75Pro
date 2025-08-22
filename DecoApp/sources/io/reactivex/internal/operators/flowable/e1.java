package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.operators.flowable.FlowableTake;
import io.reactivex.j;
import org.reactivestreams.o;
import org.reactivestreams.p;

public final class e1<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final o<T> f88606b;

    /* renamed from: c  reason: collision with root package name */
    final long f88607c;

    public e1(o<T> oVar, long j10) {
        this.f88606b = oVar;
        this.f88607c = j10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88606b.subscribe(new FlowableTake.TakeSubscriber(pVar, this.f88607c));
    }
}
