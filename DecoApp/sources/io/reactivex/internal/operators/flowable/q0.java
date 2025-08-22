package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.operators.flowable.p0;
import io.reactivex.j;
import org.reactivestreams.o;
import org.reactivestreams.p;

public final class q0<T, U> extends j<U> {

    /* renamed from: b  reason: collision with root package name */
    final o<T> f88807b;

    /* renamed from: c  reason: collision with root package name */
    final ol.o<? super T, ? extends U> f88808c;

    public q0(o<T> oVar, ol.o<? super T, ? extends U> oVar2) {
        this.f88807b = oVar;
        this.f88808c = oVar2;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super U> pVar) {
        this.f88807b.subscribe(new p0.b(pVar, this.f88808c));
    }
}
