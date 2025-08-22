package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.l0;
import io.reactivex.o0;
import ol.o;

public final class v<T, R> extends i0<R> {

    /* renamed from: a  reason: collision with root package name */
    final o0<? extends T> f90141a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends R> f90142b;

    static final class a<T, R> implements l0<T> {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super R> f90143a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super T, ? extends R> f90144b;

        a(l0<? super R> l0Var, o<? super T, ? extends R> oVar) {
            this.f90143a = l0Var;
            this.f90144b = oVar;
        }

        public void onError(Throwable th2) {
            this.f90143a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            this.f90143a.onSubscribe(bVar);
        }

        public void onSuccess(T t10) {
            try {
                this.f90143a.onSuccess(io.reactivex.internal.functions.a.g(this.f90144b.apply(t10), "The mapper function returned a null value."));
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                onError(th2);
            }
        }
    }

    public v(o0<? extends T> o0Var, o<? super T, ? extends R> oVar) {
        this.f90141a = o0Var;
        this.f90142b = oVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super R> l0Var) {
        this.f90141a.a(new a(l0Var, this.f90142b));
    }
}
