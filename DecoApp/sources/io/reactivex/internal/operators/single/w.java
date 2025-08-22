package io.reactivex.internal.operators.single;

import io.reactivex.annotations.Experimental;
import io.reactivex.i0;
import io.reactivex.internal.operators.mixed.a;
import io.reactivex.l0;
import io.reactivex.y;

@Experimental
public final class w<T> extends i0<y<T>> {

    /* renamed from: a  reason: collision with root package name */
    final i0<T> f90145a;

    public w(i0<T> i0Var) {
        this.f90145a = i0Var;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super y<T>> l0Var) {
        this.f90145a.a(new a(l0Var));
    }
}
