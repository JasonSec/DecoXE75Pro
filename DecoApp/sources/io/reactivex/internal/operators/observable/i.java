package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.observables.a;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicInteger;
import ol.g;

public final class i<T> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final a<? extends T> f89610a;

    /* renamed from: b  reason: collision with root package name */
    final int f89611b;

    /* renamed from: c  reason: collision with root package name */
    final g<? super b> f89612c;

    /* renamed from: d  reason: collision with root package name */
    final AtomicInteger f89613d = new AtomicInteger();

    public i(a<? extends T> aVar, int i10, g<? super b> gVar) {
        this.f89610a = aVar;
        this.f89611b = i10;
        this.f89612c = gVar;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89610a.subscribe(g0Var);
        if (this.f89613d.incrementAndGet() == this.f89611b) {
            this.f89610a.j(this.f89612c);
        }
    }
}
