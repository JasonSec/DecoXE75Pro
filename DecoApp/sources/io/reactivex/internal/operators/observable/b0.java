package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.z;
import ol.a;
import ol.g;

public final class b0<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    private final g<? super b> f89506b;

    /* renamed from: c  reason: collision with root package name */
    private final a f89507c;

    public b0(z<T> zVar, g<? super b> gVar, a aVar) {
        super(zVar);
        this.f89506b = gVar;
        this.f89507c = aVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new io.reactivex.internal.observers.g(g0Var, this.f89506b, this.f89507c));
    }
}
