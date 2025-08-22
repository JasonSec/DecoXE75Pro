package io.reactivex.internal.operators.observable;

import io.reactivex.d0;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.functions.a;

public final class w0<R, T> extends a<T, R> {

    /* renamed from: b  reason: collision with root package name */
    final d0<? extends R, ? super T> f89823b;

    public w0(e0<T> e0Var, d0<? extends R, ? super T> d0Var) {
        super(e0Var);
        this.f89823b = d0Var;
    }

    public void subscribeActual(g0<? super R> g0Var) {
        try {
            g0<? super Object> a10 = this.f89823b.a(g0Var);
            this.f89489a.subscribe((g0) a.g(a10, "Operator " + this.f89823b + " returned a null Observer"));
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            io.reactivex.plugins.a.Y(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }
}
