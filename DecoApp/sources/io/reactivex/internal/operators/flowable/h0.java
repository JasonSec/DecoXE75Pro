package io.reactivex.internal.operators.flowable;

import io.reactivex.j;
import org.reactivestreams.o;
import org.reactivestreams.p;

public final class h0<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final o<? extends T> f88634b;

    public h0(o<? extends T> oVar) {
        this.f88634b = oVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88634b.subscribe(pVar);
    }
}
