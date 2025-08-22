package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.c;
import io.reactivex.q;
import io.reactivex.t;

public final class k<T> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    final Throwable f89048a;

    public k(Throwable th2) {
        this.f89048a = th2;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        tVar.onSubscribe(c.a());
        tVar.onError(this.f89048a);
    }
}
