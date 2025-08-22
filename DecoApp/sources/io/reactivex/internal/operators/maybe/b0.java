package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.a;
import io.reactivex.t;
import io.reactivex.v;
import io.reactivex.w;

public final class b0<T, R> extends a<T, R> {

    /* renamed from: b  reason: collision with root package name */
    final v<? extends R, ? super T> f88995b;

    public b0(w<T> wVar, v<? extends R, ? super T> vVar) {
        super(wVar);
        this.f88995b = vVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super R> tVar) {
        try {
            this.f88987a.a((t) a.g(this.f88995b.a(tVar), "The operator returned a null MaybeObserver"));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (t<?>) tVar);
        }
    }
}
