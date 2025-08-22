package io.reactivex.internal.operators.single;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.i0;
import io.reactivex.l0;
import io.reactivex.o0;
import ol.b;

public final class j<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90102a;

    /* renamed from: b  reason: collision with root package name */
    final b<? super T, ? super Throwable> f90103b;

    final class a implements l0<T> {

        /* renamed from: a  reason: collision with root package name */
        private final l0<? super T> f90104a;

        a(l0<? super T> l0Var) {
            this.f90104a = l0Var;
        }

        public void onError(Throwable th2) {
            try {
                j.this.f90103b.accept(null, th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f90104a.onError(th2);
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f90104a.onSubscribe(bVar);
        }

        public void onSuccess(T t10) {
            try {
                j.this.f90103b.accept(t10, null);
                this.f90104a.onSuccess(t10);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f90104a.onError(th2);
            }
        }
    }

    public j(o0<T> o0Var, b<? super T, ? super Throwable> bVar) {
        this.f90102a = o0Var;
        this.f90103b = bVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90102a.a(new a(l0Var));
    }
}
