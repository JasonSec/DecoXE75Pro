package io.reactivex.internal.operators.maybe;

import io.reactivex.annotations.Experimental;
import io.reactivex.i0;
import io.reactivex.internal.operators.mixed.a;
import io.reactivex.l0;
import io.reactivex.q;
import io.reactivex.y;

@Experimental
public final class d0<T> extends i0<y<T>> {

    /* renamed from: a  reason: collision with root package name */
    final q<T> f89008a;

    public d0(q<T> qVar) {
        this.f89008a = qVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super y<T>> l0Var) {
        this.f89008a.a(new a(l0Var));
    }
}
