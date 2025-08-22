package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.i0;
import io.reactivex.l0;
import io.reactivex.o0;
import ol.g;

public final class i<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90098a;

    /* renamed from: b  reason: collision with root package name */
    final g<? super Throwable> f90099b;

    final class a implements l0<T> {

        /* renamed from: a  reason: collision with root package name */
        private final l0<? super T> f90100a;

        a(l0<? super T> l0Var) {
            this.f90100a = l0Var;
        }

        public void onError(Throwable th2) {
            try {
                i.this.f90099b.accept(th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f90100a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            this.f90100a.onSubscribe(bVar);
        }

        public void onSuccess(T t10) {
            this.f90100a.onSuccess(t10);
        }
    }

    public i(o0<T> o0Var, g<? super Throwable> gVar) {
        this.f90098a = o0Var;
        this.f90099b = gVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90098a.a(new a(l0Var));
    }
}
