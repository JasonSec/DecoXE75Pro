package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.z;
import pl.g;

abstract class a<T, U> extends z<U> implements g<T> {

    /* renamed from: a  reason: collision with root package name */
    protected final e0<T> f89489a;

    a(e0<T> e0Var) {
        this.f89489a = e0Var;
    }

    public final e0<T> source() {
        return this.f89489a;
    }
}
