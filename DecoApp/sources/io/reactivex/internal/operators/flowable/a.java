package io.reactivex.internal.operators.flowable;

import io.reactivex.j;
import org.reactivestreams.o;
import pl.h;

abstract class a<T, R> extends j<R> implements h<T> {

    /* renamed from: b  reason: collision with root package name */
    protected final j<T> f88548b;

    a(j<T> jVar) {
        this.f88548b = (j) io.reactivex.internal.functions.a.g(jVar, "source is null");
    }

    public final o<T> source() {
        return this.f88548b;
    }
}
