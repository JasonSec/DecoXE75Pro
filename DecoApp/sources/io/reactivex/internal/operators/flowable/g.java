package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.flowables.a;
import io.reactivex.j;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.p;

public final class g<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final a<? extends T> f88622b;

    /* renamed from: c  reason: collision with root package name */
    final int f88623c;

    /* renamed from: d  reason: collision with root package name */
    final ol.g<? super b> f88624d;

    /* renamed from: e  reason: collision with root package name */
    final AtomicInteger f88625e = new AtomicInteger();

    public g(a<? extends T> aVar, int i10, ol.g<? super b> gVar) {
        this.f88622b = aVar;
        this.f88623c = i10;
        this.f88624d = gVar;
    }

    public void l6(p<? super T> pVar) {
        this.f88622b.subscribe(pVar);
        if (this.f88625e.incrementAndGet() == this.f88623c) {
            this.f88622b.R8(this.f88624d);
        }
    }
}
