package io.reactivex.internal.operators.maybe;

import io.reactivex.q;
import io.reactivex.w;
import pl.f;

abstract class a<T, R> extends q<R> implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    protected final w<T> f88987a;

    a(w<T> wVar) {
        this.f88987a = wVar;
    }

    public final w<T> source() {
        return this.f88987a;
    }
}
