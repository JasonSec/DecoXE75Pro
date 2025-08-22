package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.c;
import io.reactivex.q;
import io.reactivex.t;
import pl.m;

public final class a0<T> extends q<T> implements m<T> {

    /* renamed from: a  reason: collision with root package name */
    final T f88988a;

    public a0(T t10) {
        this.f88988a = t10;
    }

    public T call() {
        return this.f88988a;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        tVar.onSubscribe(c.a());
        tVar.onSuccess(this.f88988a);
    }
}
